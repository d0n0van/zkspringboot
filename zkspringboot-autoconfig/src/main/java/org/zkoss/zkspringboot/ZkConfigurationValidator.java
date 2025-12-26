package org.zkoss.zkspringboot;

import java.util.Objects;

/**
 * Utility class for validating ZK Spring Boot configuration.
 * <p>
 * This class provides centralized validation methods to ensure configuration
 * properties are valid before they are used.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public final class ZkConfigurationValidator {

	/**
	 * Private constructor to prevent instantiation.
	 */
	private ZkConfigurationValidator() {
		throw new UnsupportedOperationException("Utility class cannot be instantiated");
	}

	/**
	 * Validates that an object is not null.
	 *
	 * @param value     the value to validate
	 * @param fieldName the name of the field (for error messages)
	 * @throws ZkConfigurationException if the value is null
	 */
	public static void requireNonNull(Object value, String fieldName) {
		if (value == null) {
			throw new ZkConfigurationException(String.format("%s cannot be null", fieldName));
		}
	}

	/**
	 * Validates that a string is not null or empty.
	 *
	 * @param value     the string to validate
	 * @param fieldName the name of the field (for error messages)
	 * @throws ZkConfigurationException if the string is null or empty
	 */
	public static void requireNonEmpty(String value, String fieldName) {
		requireNonNull(value, fieldName);
		if (value.isEmpty()) {
			throw new ZkConfigurationException(String.format("%s cannot be empty", fieldName));
		}
	}

	/**
	 * Validates that a string is not null, empty, or blank.
	 *
	 * @param value     the string to validate
	 * @param fieldName the name of the field (for error messages)
	 * @throws ZkConfigurationException if the string is null, empty, or blank
	 */
	public static void requireNonBlank(String value, String fieldName) {
		requireNonEmpty(value, fieldName);
		if (value.isBlank()) {
			throw new ZkConfigurationException(String.format("%s cannot be blank", fieldName));
		}
	}

	/**
	 * Validates that a URI path starts with a slash and doesn't contain additional slashes.
	 *
	 * @param uri       the URI to validate
	 * @param fieldName the name of the field (for error messages)
	 * @throws ZkConfigurationException if the URI is invalid
	 */
	public static void validateUriPath(String uri, String fieldName) {
		requireNonEmpty(uri, fieldName);
		if (!uri.startsWith("/")) {
			throw new ZkConfigurationException(
					String.format("%s must start with a slash: '%s'", fieldName, uri));
		}
		if (uri.length() > 1 && uri.substring(1).contains("/")) {
			throw new ZkConfigurationException(
					String.format("%s cannot contain additional slashes: '%s'", fieldName, uri));
		}
	}

	/**
	 * Validates that a packaging type is either "jar" or "war".
	 *
	 * @param packaging the packaging type to validate
	 * @throws ZkConfigurationException if the packaging type is invalid
	 */
	public static void validatePackaging(String packaging) {
		requireNonEmpty(packaging, "springbootPackaging");
		if (!ZkConstants.Packaging.JAR.equals(packaging) && !ZkConstants.Packaging.WAR.equals(packaging)) {
			throw new ZkConfigurationException(
					String.format("springbootPackaging must be '%s' or '%s', but was '%s'",
							ZkConstants.Packaging.JAR, ZkConstants.Packaging.WAR, packaging));
		}
	}
}

