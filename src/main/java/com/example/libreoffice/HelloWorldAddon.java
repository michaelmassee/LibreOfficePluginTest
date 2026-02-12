package com.example.libreoffice;

import com.sun.star.lang.XServiceInfo;
import com.sun.star.lang.XInitialization;
import com.sun.star.uno.XComponentContext;
import com.sun.star.lib.uno.helper.WeakBase;
import com.sun.star.frame.XDispatchProvider;
import com.sun.star.frame.XDispatch;
import com.sun.star.frame.XFrame;
import com.sun.star.frame.XStatusListener;
import com.sun.star.frame.XDesktop;
import com.sun.star.frame.DispatchDescriptor;
import com.sun.star.frame.FeatureStateEvent;
import com.sun.star.beans.PropertyValue;
import com.sun.star.util.URL;
import com.sun.star.awt.XMessageBox;
import com.sun.star.awt.XMessageBoxFactory;
import com.sun.star.awt.XWindowPeer;
import com.sun.star.awt.MessageBoxButtons;
import com.sun.star.awt.MessageBoxType;
import com.sun.star.uno.UnoRuntime;

import java.util.Optional;

/**
 * Modern LibreOffice Add-On Implementation.
 * <p>
 * This addon demonstrates a Hello World message box in LibreOffice Writer.
 * Implements the ProtocolHandler pattern for menu integration.
 * </p>
 * 
 * @author Your Name
 * @version 1.0.0
 * @since Java 25
 */
public final class HelloWorldAddon extends WeakBase 
    implements XServiceInfo, XDispatchProvider, XDispatch, XInitialization {
    
    private static final AddonConfig CONFIG = AddonConfig.DEFAULT;
    
    private final XComponentContext context;
    private XFrame frame;
    
    public HelloWorldAddon(XComponentContext context) {
        this.context = context;
        UnoLogger.info("HelloWorldAddon initialized");
    }
    
    // XInitialization implementation
    @Override
    public void initialize(Object[] args) {
        if (args.length > 0 && args[0] instanceof com.sun.star.frame.XFrame xFrame) {
            this.frame = xFrame;
            UnoLogger.debug("Frame initialized");
        }
    }
    
    // XDispatchProvider implementation
    @Override
    public XDispatch queryDispatch(URL url, String targetFrameName, int searchFlags) {
        if (CONFIG.matchesProtocol(url.Complete)) {
            UnoLogger.debug("Dispatching URL: " + url.Complete);
            return this;
        }
        return null;
    }
    
    @Override
    public XDispatch[] queryDispatches(DispatchDescriptor[] requests) {
        return switch (requests.length) {
            case 0 -> new XDispatch[0];
            default -> {
                var dispatches = new XDispatch[requests.length];
                for (int i = 0; i < requests.length; i++) {
                    dispatches[i] = queryDispatch(
                        requests[i].FeatureURL, 
                        requests[i].FrameName, 
                        requests[i].SearchFlags
                    );
                }
                yield dispatches;
            }
        };
    }
    
    // XDispatch implementation
    @Override
    public void dispatch(URL url, PropertyValue[] args) {
        try {
            if (CONFIG.isShowHelloAction(url.Complete)) {
                UnoLogger.info("Executing showHelloWorld action");
                showMessageBox();
            }
        } catch (Exception e) {
            UnoLogger.error("Error in dispatch", e);
        }
    }
    
    @Override
    public void addStatusListener(XStatusListener listener, URL url) {
        try {
            var event = new FeatureStateEvent();
            event.FeatureURL = url;
            event.IsEnabled = true;
            event.Requery = false;
            event.State = Boolean.TRUE;
            listener.statusChanged(event);
        } catch (Exception e) {
            UnoLogger.error("Error in addStatusListener", e);
        }
    }
    
    @Override
    public void removeStatusListener(XStatusListener listener, URL url) {
        // Not needed for this implementation
    }
    
    /**
     * Displays a Hello World message box using modern Java patterns.
     */
    private void showMessageBox() {
        try {
            var windowPeer = getWindowPeer();
            var messageBox = createMessageBox(windowPeer);
            messageBox.execute();
            UnoLogger.info("Message box displayed successfully");
        } catch (Exception e) {
            UnoLogger.error("Failed to show message box", e);
        }
    }
    
    /**
     * Gets the window peer, trying frame first then desktop fallback.
     */
    private Optional<XWindowPeer> getWindowPeer() {
        try {
            // Try frame first
            if (frame != null) {
                var peer = UnoRuntime.queryInterface(XWindowPeer.class, frame.getContainerWindow());
                if (peer != null) return Optional.of(peer);
            }
            
            // Fallback to desktop
            var desktop = context.getServiceManager()
                .createInstanceWithContext("com.sun.star.frame.Desktop", context);
            var xDesktop = UnoRuntime.queryInterface(XDesktop.class, desktop);
            var currentFrame = xDesktop.getCurrentFrame();
            
            if (currentFrame != null) {
                var peer = UnoRuntime.queryInterface(XWindowPeer.class, currentFrame.getContainerWindow());
                return Optional.ofNullable(peer);
            }
        } catch (Exception e) {
            UnoLogger.warning("Failed to get window peer: " + e.getMessage());
        }
        return Optional.empty();
    }
    
    /**
     * Creates and configures the message box.
     */
    private XMessageBox createMessageBox(Optional<XWindowPeer> windowPeer) throws Exception {
        var toolkit = context.getServiceManager()
            .createInstanceWithContext("com.sun.star.awt.Toolkit", context);
        var messageBoxFactory = UnoRuntime.queryInterface(XMessageBoxFactory.class, toolkit);
        
        var message = """
                Hello from LibreOffice Java Plugin!
                
                Dies ist ein Beispiel-Plugin für LibreOffice.
                Entwickelt mit Java 25 und Gradle.
                
                Features:
                • Modern Java 25 Syntax
                • Text Blocks
                • Records
                • Pattern Matching
                """;
        
        return messageBoxFactory.createMessageBox(
            windowPeer.orElse(null),
            MessageBoxType.INFOBOX,
            MessageBoxButtons.BUTTONS_OK,
            "Hello World",
            message
        );
    }
    
    // XServiceInfo implementation
    @Override
    public String getImplementationName() {
        return CONFIG.implementationName();
    }
    
    @Override
    public boolean supportsService(String serviceName) {
        return CONFIG.supportsService(serviceName);
    }
    
    @Override
    public String[] getSupportedServiceNames() {
        return CONFIG.serviceNames();
    }
    
    // UNO Registration methods
    public static com.sun.star.lang.XSingleComponentFactory __getComponentFactory(String implName) {
        if (implName.equals(AddonConfig.DEFAULT.implementationName())) {
            UnoLogger.info("Creating component factory for: " + implName);
            return com.sun.star.lib.uno.helper.Factory.createComponentFactory(
                HelloWorldAddon.class, 
                AddonConfig.DEFAULT.serviceNames()
            );
        }
        return null;
    }
    
    public static boolean __writeRegistryServiceInfo(com.sun.star.registry.XRegistryKey regKey) {
        return com.sun.star.lib.uno.helper.Factory.writeRegistryServiceInfo(
            AddonConfig.DEFAULT.implementationName(), 
            AddonConfig.DEFAULT.serviceNames(), 
            regKey
        );
    }
}
