package com.example.libreoffice;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.ConsoleHandler;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Modern logging utility for the LibreOffice addon.
 * Uses java.util.logging with custom formatting.
 */
public final class UnoLogger {
    
    private static final Logger LOGGER = Logger.getLogger("LibreOfficeHelloWorld");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    
    static {
        // Configure logger with custom formatter
        LOGGER.setUseParentHandlers(false);
        var handler = new ConsoleHandler();
        handler.setFormatter(new CompactFormatter());
        handler.setLevel(Level.ALL);
        LOGGER.addHandler(handler);
        LOGGER.setLevel(Level.INFO);
    }
    
    private UnoLogger() {
        throw new AssertionError("Utility class");
    }
    
    public static void info(String message) {
        LOGGER.info(message);
    }
    
    public static void warning(String message) {
        LOGGER.warning(message);
    }
    
    public static void error(String message, Throwable throwable) {
        LOGGER.log(Level.SEVERE, message, throwable);
    }
    
    public static void debug(String message) {
        LOGGER.fine(message);
    }
    
    /**
     * Compact log formatter for better readability.
     */
    private static class CompactFormatter extends Formatter {
        @Override
        public String format(LogRecord record) {
            var time = LocalDateTime.now().format(TIME_FORMAT);
            var level = record.getLevel().getName();
            var message = formatMessage(record);
            var result = new StringBuilder()
                .append(time)
                .append(" [")
                .append(level)
                .append("] ")
                .append(message)
                .append("\n");
            
            if (record.getThrown() != null) {
                var thrown = record.getThrown();
                result.append("  → ").append(thrown.getClass().getSimpleName())
                      .append(": ").append(thrown.getMessage()).append("\n");
                for (var element : thrown.getStackTrace()) {
                    if (element.getClassName().startsWith("com.example.libreoffice")) {
                        result.append("    at ").append(element).append("\n");
                    }
                }
            }
            
            return result.toString();
        }
    }
}
