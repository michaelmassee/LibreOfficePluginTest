package com.example.libreoffice;

/**
 * Configuration constants for the LibreOffice Addon.
 * Using Java record for immutable configuration.
 */
public record AddonConfig(
    String implementationName,
    String[] serviceNames,
    String protocolPrefix,
    String actionShowHello
) {
    
    public static final AddonConfig DEFAULT = new AddonConfig(
        "com.example.libreoffice.HelloWorldAddon",
        new String[]{"com.sun.star.frame.ProtocolHandler"},
        "service:com.example.libreoffice.HelloWorldAddon",
        "showHelloWorld"
    );
    
    /**
     * Checks if the given service is supported by this addon.
     */
    public boolean supportsService(String serviceName) {
        if (serviceName == null) return false;
        for (String name : serviceNames) {
            if (name.equals(serviceName)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the URL belongs to this addon's protocol.
     */
    public boolean matchesProtocol(String urlComplete) {
        return urlComplete != null && urlComplete.startsWith(protocolPrefix);
    }
    
    /**
     * Checks if the URL requests the show hello action.
     */
    public boolean isShowHelloAction(String urlComplete) {
        return urlComplete != null && urlComplete.contains(actionShowHello);
    }
}
