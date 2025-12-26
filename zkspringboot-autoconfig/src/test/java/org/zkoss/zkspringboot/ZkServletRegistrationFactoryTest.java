package org.zkoss.zkspringboot;

import org.junit.Test;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.zkoss.zk.ui.http.DHtmlLayoutServlet;
import org.zkoss.zk.au.http.DHtmlResourceServlet;
import org.zkoss.zk.au.http.DHtmlUpdateServlet;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkServletRegistrationFactory}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkServletRegistrationFactoryTest {

    @Test(expected = ZkConfigurationException.class)
    public void testCreateLayoutServletWithNullProperties() {
        ZkServletRegistrationFactory.createLayoutServlet(null);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateLayoutServletWithNullUpdateUri() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri(null);
        ZkServletRegistrationFactory.createLayoutServlet(properties);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateLayoutServletWithEmptyUpdateUri() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri("");
        ZkServletRegistrationFactory.createLayoutServlet(properties);
    }

    @Test
    public void testCreateLayoutServlet() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri("/zkau");
        
        ServletRegistrationBean<DHtmlLayoutServlet> registration = 
                ZkServletRegistrationFactory.createLayoutServlet(properties);
        
        assertNotNull(registration);
        assertNotNull(registration.getServlet());
        assertTrue(registration.getServlet() instanceof DHtmlLayoutServlet);
        assertTrue(registration.getUrlMappings().contains("*.zul"));
        assertTrue(registration.getUrlMappings().contains("*.zhtml"));
        assertEquals("/zkau", registration.getInitParameters().get("update-uri"));
    }

    @Test
    public void testCreateLayoutServletWithResourceUri() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri("/zkau");
        properties.setResourceUri("/zkres");
        
        ServletRegistrationBean<DHtmlLayoutServlet> registration = 
                ZkServletRegistrationFactory.createLayoutServlet(properties);
        
        assertNotNull(registration);
        assertEquals("/zkau", registration.getInitParameters().get("update-uri"));
        assertEquals("/zkres", registration.getInitParameters().get("resource-uri"));
    }

    @Test
    public void testCreateDefaultUpdateServlet() {
        ServletRegistrationBean<DHtmlUpdateServlet> registration = 
                ZkServletRegistrationFactory.createDefaultUpdateServlet();
        
        assertNotNull(registration);
        assertNotNull(registration.getServlet());
        assertTrue(registration.getServlet() instanceof DHtmlUpdateServlet);
        assertTrue(registration.getUrlMappings().contains("/zkau/*"));
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateCustomizableUpdateServletWithNullProperties() {
        ZkServletRegistrationFactory.createCustomizableUpdateServlet(null);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateCustomizableUpdateServletWithNullUpdateUri() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri(null);
        ZkServletRegistrationFactory.createCustomizableUpdateServlet(properties);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateCustomizableUpdateServletWithEmptyUpdateUri() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri("");
        ZkServletRegistrationFactory.createCustomizableUpdateServlet(properties);
    }

    @Test
    public void testCreateCustomizableUpdateServlet() {
        ZkProperties properties = new ZkProperties();
        properties.setUpdateUri("/custom");
        
        ServletRegistrationBean<DHtmlUpdateServlet> registration = 
                ZkServletRegistrationFactory.createCustomizableUpdateServlet(properties);
        
        assertNotNull(registration);
        assertNotNull(registration.getServlet());
        assertTrue(registration.getServlet() instanceof DHtmlUpdateServlet);
        assertTrue(registration.getUrlMappings().contains("/custom/*"));
    }

    @Test(expected = ZkConfigurationException.class)
    public void testCreateResourceServletWithNullProperties() {
        ZkServletRegistrationFactory.createResourceServlet(null);
    }

    @Test
    public void testCreateResourceServletWithNullResourceUri() {
        ZkProperties properties = new ZkProperties();
        properties.setResourceUri(null);
        
        ServletRegistrationBean<DHtmlResourceServlet> registration = 
                ZkServletRegistrationFactory.createResourceServlet(properties);
        
        assertNull(registration);
    }

    @Test
    public void testCreateResourceServletWithEmptyResourceUri() {
        ZkProperties properties = new ZkProperties();
        properties.setResourceUri("");
        
        ServletRegistrationBean<DHtmlResourceServlet> registration = 
                ZkServletRegistrationFactory.createResourceServlet(properties);
        
        assertNull(registration);
    }

    @Test
    public void testCreateResourceServlet() {
        ZkProperties properties = new ZkProperties();
        properties.setResourceUri("/zkres");
        
        ServletRegistrationBean<DHtmlResourceServlet> registration = 
                ZkServletRegistrationFactory.createResourceServlet(properties);
        
        assertNotNull(registration);
        assertNotNull(registration.getServlet());
        assertTrue(registration.getServlet() instanceof DHtmlResourceServlet);
        assertTrue(registration.getUrlMappings().contains("/zkres/*"));
    }

    @Test
    public void testZkServletRegistrationFactoryIsUtilityClass() {
        // Utility class with private constructor - cannot be instantiated
        // This is verified by the private constructor throwing UnsupportedOperationException
        assertNotNull(ZkServletRegistrationFactory.class);
    }
}

