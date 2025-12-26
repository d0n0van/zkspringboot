package org.zkoss.zkspringboot;

/**
 * Exception thrown when there is a configuration error in ZK Spring Boot integration.
 * <p>
 * This exception is used to indicate problems with configuration properties,
 * invalid settings, or missing required configuration.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkConfigurationException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new {@code ZkConfigurationException} with the specified detail message.
	 *
	 * @param message the detail message
	 */
	public ZkConfigurationException(String message) {
		super(message);
	}

	/**
	 * Constructs a new {@code ZkConfigurationException} with the specified detail message and cause.
	 *
	 * @param message the detail message
	 * @param cause   the cause (which is saved for later retrieval by the {@link #getCause()} method)
	 */
	public ZkConfigurationException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Constructs a new {@code ZkConfigurationException} with the specified cause.
	 *
	 * @param cause the cause (which is saved for later retrieval by the {@link #getCause()} method)
	 */
	public ZkConfigurationException(Throwable cause) {
		super(cause);
	}
}

