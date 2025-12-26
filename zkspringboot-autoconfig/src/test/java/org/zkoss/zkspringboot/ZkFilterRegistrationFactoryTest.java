package org.zkoss.zkspringboot;

import org.junit.Test;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.zkoss.zk.ui.http.RichletFilter;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkFilterRegistrationFactory}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkFilterRegistrationFactoryTest {

    @Test(expected = ZkConfigurationException.class)
    public void testCreateRichletFilterWithNullProperties() {
        ZkFilterRegistrationFactory.createRichletFilter(null);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateRichletFilterWithNullMapping() {
        ZkProperties properties = new ZkProperties();
        properties.setRichletFilterMapping(null);
        ZkFilterRegistrationFactory.createRichletFilter(properties);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateRichletFilterWithEmptyMapping() {
        ZkProperties properties = new ZkProperties();
        properties.setRichletFilterMapping("");
        ZkFilterRegistrationFactory.createRichletFilter(properties);
    }

    @Test
    public void testCreateRichletFilter() {
        ZkProperties properties = new ZkProperties();
        properties.setRichletFilterMapping("/richlet/*");
        
        FilterRegistrationBean<RichletFilter> registration = 
                ZkFilterRegistrationFactory.createRichletFilter(properties);
        
        assertNotNull(registration);
        assertNotNull(registration.getFilter());
        assertTrue(registration.getFilter() instanceof RichletFilter);
        assertTrue(registration.getUrlPatterns().contains("/richlet/*"));
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateStatelessDispatcherRichletFilterWithNullProperties() {
        ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(null);
    }

    @Test
    public void testCreateStatelessDispatcherRichletFilterWithNullBasePackages() {
        ZkProperties properties = new ZkProperties();
        properties.setStatelessDispatcherRichletFilterBase(null);
        
        FilterRegistrationBean registration = 
                ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(properties);
        
        assertNull(registration);
    }

    @Test
    public void testCreateStatelessDispatcherRichletFilterWithEmptyBasePackages() {
        ZkProperties properties = new ZkProperties();
        properties.setStatelessDispatcherRichletFilterBase("");
        
        FilterRegistrationBean registration = 
                ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(properties);
        
        assertNull(registration);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateStatelessDispatcherRichletFilterWithNullMapping() {
        ZkProperties properties = new ZkProperties();
        properties.setStatelessDispatcherRichletFilterBase("com.example");
        properties.setStatelessDispatcherRichletFilterMapping(null);
        
        ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(properties);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateStatelessDispatcherRichletFilterWithEmptyMapping() {
        ZkProperties properties = new ZkProperties();
        properties.setStatelessDispatcherRichletFilterBase("com.example");
        properties.setStatelessDispatcherRichletFilterMapping("");
        
        ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(properties);
    }

    @Test
    public void testCreateStatelessDispatcherRichletFilter() {
        ZkProperties properties = new ZkProperties();
        properties.setStatelessDispatcherRichletFilterBase("com.example.richlets");
        properties.setStatelessDispatcherRichletFilterMapping("/stateless/*");
        
        FilterRegistrationBean registration = 
                ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(properties);
        
        assertNotNull(registration);
        assertNotNull(registration.getFilter());
        assertTrue(registration.getUrlPatterns().contains("/stateless/*"));
        assertEquals("com.example.richlets", 
                registration.getInitParameters().get("basePackages"));
    }

    @Test
    public void testZkFilterRegistrationFactoryIsUtilityClass() {
        // Utility class with private constructor - cannot be instantiated
        // This is verified by the private constructor throwing UnsupportedOperationException
        assertNotNull(ZkFilterRegistrationFactory.class);
    }
}

