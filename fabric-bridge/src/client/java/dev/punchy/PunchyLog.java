package dev.punchy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PunchyLog {
    private static final Logger LOGGER = LoggerFactory.getLogger("Punchy Animation");
    private PunchyLog() {}
    public static void info(String message) { LOGGER.info(message); }
    public static void warn(String message) { LOGGER.warn(message); }
}
