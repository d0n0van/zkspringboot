package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkConfigurationException}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkConfigurationExceptionTest {

    @Test
    public void testExceptionWithMessage() {
        String message = "Test configuration error";
        ZkConfigurationException exception = new ZkConfigurationException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    public void testExceptionWithMessageAndCause() {
        String message = "Test configuration error";
        Throwable cause = new IllegalArgumentException("Root cause");
        ZkConfigurationException exception = new ZkConfigurationException(message, cause);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    public void testExceptionWithCause() {
        Throwable cause = new IllegalArgumentException("Root cause");
        ZkConfigurationException exception = new ZkConfigurationException(cause);
        
        assertNotNull(exception);
        assertEquals(cause, exception.getCause());
    }
}

