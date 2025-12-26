package org.zkoss.zkspringboot;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link ZkInitializationException}.
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkInitializationExceptionTest {

    @Test
    public void testExceptionWithMessage() {
        String message = "Test initialization error";
        ZkInitializationException exception = new ZkInitializationException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    public void testExceptionWithMessageAndCause() {
        String message = "Test initialization error";
        Throwable cause = new IllegalStateException("Root cause");
        ZkInitializationException exception = new ZkInitializationException(message, cause);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    public void testExceptionWithCause() {
        Throwable cause = new IllegalStateException("Root cause");
        ZkInitializationException exception = new ZkInitializationException(cause);
        
        assertNotNull(exception);
        assertEquals(cause, exception.getCause());
    }
}

