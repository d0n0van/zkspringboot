package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkWebMvcConfiguration}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkWebMvcConfigurationTest {

    @Test(expected = ZkConfigurationException.class)
    public void testConstructorWithNullProperties() {
        new ZkWebMvcConfiguration(null);
    }

    @Test
    public void testConstructorWithValidProperties() {
        ZkProperties properties = new ZkProperties();
        ZkWebMvcConfiguration configuration = new ZkWebMvcConfiguration(properties);
        assertNotNull(configuration);
    }
}

