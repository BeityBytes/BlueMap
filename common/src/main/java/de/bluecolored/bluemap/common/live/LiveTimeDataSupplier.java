package de.bluecolored.bluemap.common.live;

import com.google.gson.stream.JsonWriter;
import de.bluecolored.bluemap.common.serverinterface.Server;
import de.bluecolored.bluemap.common.serverinterface.ServerWorld;
import de.bluecolored.bluemap.core.logger.Logger;
import de.bluecolored.bluemap.core.world.World;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.StringWriter;
import java.util.function.Supplier;

public class LiveTimeDataSupplier implements Supplier<String> {

    private final Server server;
    private final World world;

    private transient @Nullable ServerWorld serverWorld;

    public LiveTimeDataSupplier(Server server, World world) {
        this.server = server;
        this.world = world;
    }

    @Override
    public String get() {
        if (serverWorld == null)
            serverWorld = server.getServerWorld(world).orElse(null);

        try (StringWriter jsonString = new StringWriter();
             JsonWriter json = new JsonWriter(jsonString)) {

            json.beginObject();

            json.name("worldId").value(world.getId());
            json.name("worldName").value(world.getName());

            if (serverWorld != null) {
                json.name("dayTime").value(serverWorld.getDayTime());
                json.name("daylightCycle").value(serverWorld.hasDaylightCycle());
            }

            json.endObject();

            json.flush();
            return jsonString.toString();
        } catch (IOException ex) {
            Logger.global.logError("Failed to write live/time json!", ex);
            return "BlueMap - Exception handling this request";
        }
    }
}
