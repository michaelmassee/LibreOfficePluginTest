package com.example.libreoffice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UnoLogger Tests")
class UnoLoggerTest {
    
    @Test
    @DisplayName("Should log info messages without errors")
    void testInfoLogging() {
        // Just verify that logging doesn't throw exceptions
        assertDoesNotThrow(() -> UnoLogger.info("Test message"));
    }
    
    @Test
    @DisplayName("Should log warning messages without errors")
    void testWarningLogging() {
        assertDoesNotThrow(() -> UnoLogger.warning("Warning message"));
    }
    
    @Test
    @DisplayName("Should log errors with exceptions without errors")
    void testErrorLogging() {
        var exception = new RuntimeException("Test exception");
        assertDoesNotThrow(() -> UnoLogger.error("Error occurred", exception));
    }
    
    @Test
    @DisplayName("Should log debug messages without errors")
    void testDebugLogging() {
        assertDoesNotThrow(() -> UnoLogger.debug("Debug message"));
    }
}
