package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkAutoConfiguration}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkAutoConfigurationTest {

    @Test(expected = ZkConfigurationException.class)
    public void testConstructorWithNullProperties() {
        new ZkAutoConfiguration(null);
    }

    @Test
    public void testConstructorWithValidProperties() {
        ZkProperties properties = new ZkProperties();
        ZkAutoConfiguration configuration = new ZkAutoConfiguration(properties);
        assertNotNull(configuration);
    }
}

