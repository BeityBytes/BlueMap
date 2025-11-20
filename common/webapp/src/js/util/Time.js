export const formatDayTime = (dayTime, includeSeconds = false) => {
  if (typeof dayTime !== "number" || Number.isNaN(dayTime)) return null;

  const ticks = ((Math.floor(dayTime) % 24000) + 24000) % 24000;

  const hours = Math.floor((ticks / 1000 + 6) % 24);
  const minutes = Math.floor((ticks % 1000) * 0.06);
  const seconds = Math.floor(((ticks % 1000) * 0.06 - minutes) * 60);

  const pad = value => value.toString().padStart(2, "0");
  return includeSeconds ? `${pad(hours)}:${pad(minutes)}:${pad(seconds)}` : `${pad(hours)}:${pad(minutes)}`;
};

export const calculateSunlightStrength = (dayTime) => {
  if (typeof dayTime !== "number" || Number.isNaN(dayTime)) return null;

  const normalizedTicks = ((dayTime + 6000) % 24000) / 24000;
  const angle = normalizedTicks * Math.PI * 2;
  const daylight = Math.pow((-Math.cos(angle) + 1) / 2, 2);

  return Math.max(0, Math.min(daylight, 1));
};
