package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkProperties}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkPropertiesTest {

    @Test
    public void testDefaultValues() {
        ZkProperties properties = new ZkProperties();
        
        assertEquals("jar", properties.getSpringbootPackaging());
        assertEquals("/zkau", properties.getUpdateUri());
        assertNull(properties.getResourceUri());
        assertTrue(properties.isWebsocketsEnabled());
        assertTrue(properties.isServlet3PushEnabled());
        assertNull(properties.getHomepage());
        assertTrue(properties.isZulViewResolverEnabled());
        assertEquals("", properties.getZulViewResolverPrefix());
        assertEquals(".zul", properties.getZulViewResolverSuffix());
        assertNull(properties.getRichletFilterMapping());
        assertFalse(properties.isClientMvvmListenerEnabled());
        assertFalse(properties.isClientMvvmGloballyEnabled());
    }

    @Test
    public void testSpringbootPackaging() {
        ZkProperties properties = new ZkProperties();
        
        properties.setSpringbootPackaging("jar");
        assertEquals("jar", properties.getSpringbootPackaging());
        assertFalse(properties.isWar());
        
        properties.setSpringbootPackaging("war");
        assertEquals("war", properties.getSpringbootPackaging());
        assertTrue(properties.isWar());
    }

    @Test
    public void testUpdateUri() {
        ZkProperties properties = new ZkProperties();
        
        properties.setUpdateUri("/custom");
        assertEquals("/custom", properties.getUpdateUri());
    }

    @Test
    public void testResourceUri() {
        ZkProperties properties = new ZkProperties();
        
        assertNull(properties.getResourceUri());
        
        properties.setResourceUri("/zkres");
        assertEquals("/zkres", properties.getResourceUri());
        
        properties.setResourceUri(null);
        assertNull(properties.getResourceUri());
    }

    @Test
    public void testWebsocketsEnabled() {
        ZkProperties properties = new ZkProperties();
        
        assertTrue(properties.isWebsocketsEnabled());
        
        properties.setWebsocketsEnabled(false);
        assertFalse(properties.isWebsocketsEnabled());
        
        properties.setWebsocketsEnabled(true);
        assertTrue(properties.isWebsocketsEnabled());
    }

    @Test
    public void testServlet3PushEnabled() {
        ZkProperties properties = new ZkProperties();
        
        assertTrue(properties.isServlet3PushEnabled());
        
        properties.setServlet3PushEnabled(false);
        assertFalse(properties.isServlet3PushEnabled());
        
        properties.setServlet3PushEnabled(true);
        assertTrue(properties.isServlet3PushEnabled());
    }

    @Test
    public void testHomepage() {
        ZkProperties properties = new ZkProperties();
        
        assertNull(properties.getHomepage());
        
        properties.setHomepage("index");
        assertEquals("index", properties.getHomepage());
        
        properties.setHomepage(null);
        assertNull(properties.getHomepage());
    }

    @Test
    public void testZulViewResolverEnabled() {
        ZkProperties properties = new ZkProperties();
        
        assertTrue(properties.isZulViewResolverEnabled());
        
        properties.setZulViewResolverEnabled(false);
        assertFalse(properties.isZulViewResolverEnabled());
        
        properties.setZulViewResolverEnabled(true);
        assertTrue(properties.isZulViewResolverEnabled());
    }

    @Test
    public void testZulViewResolverPrefix() {
        ZkProperties properties = new ZkProperties();
        
        assertEquals("", properties.getZulViewResolverPrefix());
        
        properties.setZulViewResolverPrefix("/web/zul");
        assertEquals("/web/zul", properties.getZulViewResolverPrefix());
    }

    @Test
    public void testZulViewResolverSuffix() {
        ZkProperties properties = new ZkProperties();
        
        assertEquals(".zul", properties.getZulViewResolverSuffix());
        
        properties.setZulViewResolverSuffix(".zhtml");
        assertEquals(".zhtml", properties.getZulViewResolverSuffix());
    }

    @Test
    public void testRichletFilterMapping() {
        ZkProperties properties = new ZkProperties();
        
        assertNull(properties.getRichletFilterMapping());
        
        properties.setRichletFilterMapping("/richlet/*");
        assertEquals("/richlet/*", properties.getRichletFilterMapping());
        
        properties.setRichletFilterMapping(null);
        assertNull(properties.getRichletFilterMapping());
    }

    @Test
    public void testStatelessDispatcherRichletFilterMapping() {
        ZkProperties properties = new ZkProperties();
        
        assertNull(properties.getStatelessDispatcherRichletFilterMapping());
        
        properties.setStatelessDispatcherRichletFilterMapping("/stateless/*");
        assertEquals("/stateless/*", properties.getStatelessDispatcherRichletFilterMapping());
    }

    @Test
    public void testStatelessDispatcherRichletFilterBase() {
        ZkProperties properties = new ZkProperties();
        
        assertNull(properties.getStatelessDispatcherRichletFilterBase());
        
        properties.setStatelessDispatcherRichletFilterBase("com.example.richlets");
        assertEquals("com.example.richlets", properties.getStatelessDispatcherRichletFilterBase());
    }

    @Test
    public void testClientMvvmListenerEnabled() {
        ZkProperties properties = new ZkProperties();
        
        assertFalse(properties.isClientMvvmListenerEnabled());
        
        properties.setClientMvvmListenerEnabled(true);
        assertTrue(properties.isClientMvvmListenerEnabled());
        
        properties.setClientMvvmListenerEnabled(false);
        assertFalse(properties.isClientMvvmListenerEnabled());
    }

    @Test
    public void testClientMvvmGloballyEnabled() {
        ZkProperties properties = new ZkProperties();
        
        assertFalse(properties.isClientMvvmGloballyEnabled());
        
        properties.setClientMvvmGloballyEnabled(true);
        assertTrue(properties.isClientMvvmGloballyEnabled());
        
        properties.setClientMvvmGloballyEnabled(false);
        assertFalse(properties.isClientMvvmGloballyEnabled());
    }
}

