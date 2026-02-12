package com.example.libreoffice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("AddonConfig Tests")
class AddonConfigTest {
    
    private static final AddonConfig config = AddonConfig.DEFAULT;
    
    @Test
    @DisplayName("Should support ProtocolHandler service")
    void testSupportsService() {
        assertTrue(config.supportsService("com.sun.star.frame.ProtocolHandler"));
        assertFalse(config.supportsService("com.sun.star.unknown.Service"));
        assertFalse(config.supportsService(null));
    }
    
    @Test
    @DisplayName("Should match addon protocol URLs")
    void testMatchesProtocol() {
        assertTrue(config.matchesProtocol("service:com.example.libreoffice.HelloWorldAddon?showHelloWorld"));
        assertTrue(config.matchesProtocol("service:com.example.libreoffice.HelloWorldAddon"));
        assertFalse(config.matchesProtocol("service:other.addon"));
        assertFalse(config.matchesProtocol(null));
    }
    
    @Test
    @DisplayName("Should detect show hello action")
    void testIsShowHelloAction() {
        assertTrue(config.isShowHelloAction("service:com.example.libreoffice.HelloWorldAddon?showHelloWorld"));
        assertFalse(config.isShowHelloAction("service:com.example.libreoffice.HelloWorldAddon?otherAction"));
        assertFalse(config.isShowHelloAction(null));
    }
    
    @Test
    @DisplayName("Should have correct configuration values")
    void testConfigurationValues() {
        assertEquals("com.example.libreoffice.HelloWorldAddon", config.implementationName());
        assertEquals("service:com.example.libreoffice.HelloWorldAddon", config.protocolPrefix());
        assertEquals("showHelloWorld", config.actionShowHello());
        assertNotNull(config.serviceNames());
        assertEquals(1, config.serviceNames().length);
    }
}
