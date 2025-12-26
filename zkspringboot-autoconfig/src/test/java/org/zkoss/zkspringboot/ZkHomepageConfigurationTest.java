package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkHomepageConfiguration}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkHomepageConfigurationTest {

    @Test(expected = ZkConfigurationException.class)
    public void testConstructorWithNullProperties() {
        new ZkHomepageConfiguration(null);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testConstructorWithEmptyHomepage() {
        ZkProperties properties = new ZkProperties();
        properties.setHomepage("");
        new ZkHomepageConfiguration(properties);
    }

    @Test
    public void testConstructorWithValidHomepage() {
        ZkProperties properties = new ZkProperties();
        properties.setHomepage("index");
        ZkHomepageConfiguration configuration = new ZkHomepageConfiguration(properties);
        assertNotNull(configuration);
        assertEquals("index", configuration.home());
    }
}

