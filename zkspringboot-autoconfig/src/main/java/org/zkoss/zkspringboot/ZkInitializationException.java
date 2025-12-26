package org.zkoss.zkspringboot;

/**
 * Exception thrown when there is an initialization error in ZK Spring Boot integration.
 * <p>
 * This exception is used to indicate problems during application context initialization,
 * servlet registration, or other startup processes.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public class ZkInitializationException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new {@code ZkInitializationException} with the specified detail message.
	 *
	 * @param message the detail message
	 */
	public ZkInitializationException(String message) {
		super(message);
	}

	/**
	 * Constructs a new {@code ZkInitializationException} with the specified detail message and cause.
	 *
	 * @param message the detail message
	 * @param cause   the cause (which is saved for later retrieval by the {@link #getCause()} method)
	 */
	public ZkInitializationException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Constructs a new {@code ZkInitializationException} with the specified cause.
	 *
	 * @param cause the cause (which is saved for later retrieval by the {@link #getCause()} method)
	 */
	public ZkInitializationException(Throwable cause) {
		super(cause);
	}
}

