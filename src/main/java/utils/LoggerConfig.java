package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for configuring and providing a logger instance.
 * Uses Log4j2 to manage logging across the application.
 */
public class LoggerConfig {
    /** The static logger instance used for logging throughout the application. */
    public static Logger logger = LogManager.getRootLogger();
}
