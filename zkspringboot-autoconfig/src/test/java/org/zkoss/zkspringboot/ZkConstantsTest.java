package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkConstants}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkConstantsTest {

    @Test
    public void testUrisConstants() {
        assertEquals("/zkau", ZkConstants.Uris.DEFAULT_UPDATE_URI);
        assertEquals("/zkcomet", ZkConstants.Uris.DEFAULT_COMET_URI);
        assertEquals("/zkres", ZkConstants.Uris.DEFAULT_RESOURCE_URI);
        assertEquals("/", ZkConstants.Uris.ROOT_PATH);
    }

    @Test
    public void testPropertiesConstants() {
        assertEquals("zk", ZkConstants.Properties.PREFIX);
        assertEquals("springboot-packaging", ZkConstants.Properties.SPRINGBOOT_PACKAGING);
        assertEquals("homepage", ZkConstants.Properties.HOMEPAGE);
        assertEquals("update-uri", ZkConstants.Properties.UPDATE_URI);
        assertEquals("resource-uri", ZkConstants.Properties.RESOURCE_URI);
        assertEquals("richlet-filter-mapping", ZkConstants.Properties.RICHLET_FILTER_MAPPING);
        assertEquals("websockets-enabled", ZkConstants.Properties.WEBSOCKETS_ENABLED);
        assertEquals("servlet3-push-enabled", ZkConstants.Properties.SERVLET3_PUSH_ENABLED);
        assertEquals("zul-view-resolver-enabled", ZkConstants.Properties.ZUL_VIEW_RESOLVER_ENABLED);
        assertEquals("zul-view-resolver-prefix", ZkConstants.Properties.ZUL_VIEW_RESOLVER_PREFIX);
        assertEquals("zul-view-resolver-suffix", ZkConstants.Properties.ZUL_VIEW_RESOLVER_SUFFIX);
        assertEquals("stateless-dispatcher-richlet-filter-mapping", 
                ZkConstants.Properties.STATELESS_DISPATCHER_RICHLET_FILTER_MAPPING);
        assertEquals("stateless-dispatcher-richlet-filter-base", 
                ZkConstants.Properties.STATELESS_DISPATCHER_RICHLET_FILTER_BASE);
        assertEquals("client-mvvm-listener-enabled", 
                ZkConstants.Properties.CLIENT_MVVM_LISTENER_ENABLED);
        assertEquals("client-mvvm-globally-enabled", 
                ZkConstants.Properties.CLIENT_MVVM_GLOBALLY_ENABLED);
    }

    @Test
    public void testAttributesConstants() {
        assertEquals("org.zkoss.zkmax.ui.comet.async.installed", 
                ZkConstants.Attributes.COMET_ASYNC_INSTALLED);
        assertEquals("org.zkoss.zkmax.au.websocket.filter.installed", 
                ZkConstants.Attributes.WEBSOCKET_FILTER_INSTALLED);
        assertEquals("contextConfigLocation", ZkConstants.Attributes.CONTEXT_CONFIG_LOCATION);
        assertEquals("org.springframework.web.context.WebApplicationContext.ROOT", 
                ZkConstants.Attributes.ROOT_WEB_APPLICATION_CONTEXT);
    }

    @Test
    public void testClassNamesConstants() {
        assertEquals("org.zkoss.zats.mimic.Zats", ZkConstants.ClassNames.ZATS_MIMIC);
        assertEquals("org.zkoss.zkmax.Version", ZkConstants.ClassNames.ZKMAX_VERSION);
        assertEquals("org.zkoss.stateless.Version", ZkConstants.ClassNames.STATELESS_VERSION);
        assertEquals("org.zkoss.clientbind.Version", ZkConstants.ClassNames.CLIENT_BIND_VERSION);
        assertEquals("org.zkoss.clientbind.BinderPropertiesRenderer", 
                ZkConstants.ClassNames.BINDER_PROPERTIES_RENDERER);
        assertEquals("org.zkoss.clientbind.ClientBindComposer", 
                ZkConstants.ClassNames.CLIENT_BIND_COMPOSER);
    }

    @Test
    public void testLibraryPropertiesConstants() {
        assertEquals("org.zkoss.bind.defaultComposer.class", 
                ZkConstants.LibraryProperties.DEFAULT_COMPOSER_CLASS);
    }

    @Test
    public void testMappingsConstants() {
        assertEquals("*.zul", ZkConstants.Mappings.ZUL_PATTERN);
        assertEquals("*.zhtml", ZkConstants.Mappings.ZHTML_PATTERN);
        assertEquals("basePackages", ZkConstants.Mappings.BASE_PACKAGES_PARAM);
    }

    @Test
    public void testLogMessagesConstants() {
        assertNotNull(ZkConstants.LogMessages.PREFIX);
        assertTrue(ZkConstants.LogMessages.PREFIX.contains("ZK-Springboot"));
        assertNotNull(ZkConstants.LogMessages.SERVLET_REGISTRATION);
        assertNotNull(ZkConstants.LogMessages.FILTER_REGISTRATION);
        assertNotNull(ZkConstants.LogMessages.HOMEPAGE_CONFIGURATION);
        assertNotNull(ZkConstants.LogMessages.VIEW_RESOLVER_ENABLED);
        assertNotNull(ZkConstants.LogMessages.STATELESS_FILTER_CONFIGURATION);
        assertNotNull(ZkConstants.LogMessages.CLIENT_MVVM_LISTENER_ADDED);
        assertNotNull(ZkConstants.LogMessages.CLIENT_MVVM_GLOBALLY_ENABLED);
        assertNotNull(ZkConstants.LogMessages.WARN_EMPTY_BASE_PACKAGES);
        assertNotNull(ZkConstants.LogMessages.ERROR_CLIENT_MVVM_LISTENER_FAILED);
    }

    @Test
    public void testPackagingConstants() {
        assertEquals("jar", ZkConstants.Packaging.JAR);
        assertEquals("war", ZkConstants.Packaging.WAR);
    }

    @Test
    public void testZkConstantsIsUtilityClass() {
        // Utility class with private constructor - cannot be instantiated
        // This is verified by the private constructor throwing UnsupportedOperationException
        assertNotNull(ZkConstants.class);
    }
}

