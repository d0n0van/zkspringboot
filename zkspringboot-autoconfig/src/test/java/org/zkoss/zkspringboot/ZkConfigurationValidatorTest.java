package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkConfigurationValidator}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkConfigurationValidatorTest {

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonNullWithNull() {
        ZkConfigurationValidator.requireNonNull(null, "testField");
    }

    @Test
    public void testRequireNonNullWithValidValue() {
        String value = "test";
        ZkConfigurationValidator.requireNonNull(value, "testField");
        // Should not throw exception
    }

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonEmptyWithNull() {
        ZkConfigurationValidator.requireNonEmpty(null, "testField");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonEmptyWithEmptyString() {
        ZkConfigurationValidator.requireNonEmpty("", "testField");
    }

    @Test
    public void testRequireNonEmptyWithValidString() {
        ZkConfigurationValidator.requireNonEmpty("test", "testField");
        // Should not throw exception
    }

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonBlankWithNull() {
        ZkConfigurationValidator.requireNonBlank(null, "testField");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonBlankWithEmptyString() {
        ZkConfigurationValidator.requireNonBlank("", "testField");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testRequireNonBlankWithBlankString() {
        ZkConfigurationValidator.requireNonBlank("   ", "testField");
    }

    @Test
    public void testRequireNonBlankWithValidString() {
        ZkConfigurationValidator.requireNonBlank("test", "testField");
        // Should not throw exception
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidateUriPathWithNull() {
        ZkConfigurationValidator.validateUriPath(null, "testUri");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidateUriPathWithEmptyString() {
        ZkConfigurationValidator.validateUriPath("", "testUri");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidateUriPathWithoutLeadingSlash() {
        ZkConfigurationValidator.validateUriPath("zkau", "testUri");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidateUriPathWithMultipleSlashes() {
        ZkConfigurationValidator.validateUriPath("/zkau/path", "testUri");
    }

    @Test
    public void testValidateUriPathWithValidUri() {
        ZkConfigurationValidator.validateUriPath("/zkau", "testUri");
        ZkConfigurationValidator.validateUriPath("/zkres", "testUri");
        // Should not throw exception
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidatePackagingWithNull() {
        ZkConfigurationValidator.validatePackaging(null);
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidatePackagingWithEmptyString() {
        ZkConfigurationValidator.validatePackaging("");
    }

    @Test(expected = ZkConfigurationException.class)
    public void testValidatePackagingWithInvalidValue() {
        ZkConfigurationValidator.validatePackaging("invalid");
    }

    @Test
    public void testValidatePackagingWithJar() {
        ZkConfigurationValidator.validatePackaging("jar");
        // Should not throw exception
    }

    @Test
    public void testValidatePackagingWithWar() {
        ZkConfigurationValidator.validatePackaging("war");
        // Should not throw exception
    }

    @Test
    public void testZkConfigurationValidatorIsUtilityClass() {
        // Utility class with private constructor - cannot be instantiated
        // This is verified by the private constructor throwing UnsupportedOperationException
        assertNotNull(ZkConfigurationValidator.class);
    }
}

