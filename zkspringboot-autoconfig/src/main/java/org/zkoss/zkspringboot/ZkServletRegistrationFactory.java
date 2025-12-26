package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.zkoss.zk.au.http.DHtmlResourceServlet;
import org.zkoss.zk.au.http.DHtmlUpdateServlet;
import org.zkoss.zk.ui.http.DHtmlLayoutServlet;

import java.util.Collections;
import java.util.Map;

/**
 * Factory class for creating ZK servlet registration beans.
 * <p>
 * This factory centralizes the creation logic for ZK servlets to reduce code duplication
 * and ensure consistent configuration across the application.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Slf4j
public final class ZkServletRegistrationFactory {

	/**
	 * Private constructor to prevent instantiation.
	 */
	private ZkServletRegistrationFactory() {
		throw new UnsupportedOperationException("Utility class cannot be instantiated");
	}

	/**
	 * Creates a servlet registration bean for DHtmlLayoutServlet.
	 * <p>
	 * This servlet handles ZUL and ZHTML file requests. Even in JAR packaging, the servlet's
	 * init() method performs important initialization tasks related to download behavior (ZK-1619).
	 * </p>
	 *
	 * @param properties the ZK configuration properties
	 * @return the servlet registration bean
	 * @throws ZkConfigurationException if the configuration is invalid
	 */
	public static ServletRegistrationBean<DHtmlLayoutServlet> createLayoutServlet(ZkProperties properties) {
		if (properties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		final String[] mappings = { ZkConstants.Mappings.ZUL_PATTERN, ZkConstants.Mappings.ZHTML_PATTERN };
		ServletRegistrationBean<DHtmlLayoutServlet> registration = new ServletRegistrationBean<>(
				new DHtmlLayoutServlet(), mappings);

		// Set update URI as init parameter
		String updateUri = properties.getUpdateUri();
		if (updateUri == null || updateUri.isEmpty()) {
			throw new ZkConfigurationException("updateUri cannot be null or empty");
		}
		registration.setInitParameters(Collections.singletonMap("update-uri", updateUri));

		// Set resource URI if configured
		String resourceUri = properties.getResourceUri();
		if (resourceUri != null && !resourceUri.isEmpty()) {
			registration.addInitParameter("resource-uri", resourceUri);
		}

		registration.setLoadOnStartup(0);
		log.info(ZkConstants.LogMessages.SERVLET_REGISTRATION, "DHtmlLayoutServlet", mappings);
		return registration;
	}

	/**
	 * Creates a servlet registration bean for DHtmlUpdateServlet with default URI.
	 * <p>
	 * This is used when ZATS is detected, as ZATS doesn't support custom update URIs.
	 * </p>
	 *
	 * @return the servlet registration bean with default "/zkau/*" mapping
	 */
	public static ServletRegistrationBean<DHtmlUpdateServlet> createDefaultUpdateServlet() {
		String defaultPath = ZkConstants.Uris.DEFAULT_UPDATE_URI + "/*";
		ServletRegistrationBean<DHtmlUpdateServlet> registration = new ServletRegistrationBean<>(
				new DHtmlUpdateServlet(), defaultPath);
		log.info(ZkConstants.LogMessages.SERVLET_REGISTRATION_PATH, "DHtmlUpdateServlet", defaultPath);
		return registration;
	}

	/**
	 * Creates a servlet registration bean for DHtmlUpdateServlet with custom URI.
	 * <p>
	 * This is used when ZATS is not present, allowing custom update URI configuration.
	 * </p>
	 *
	 * @param properties the ZK configuration properties
	 * @return the servlet registration bean
	 * @throws ZkConfigurationException if the update URI is invalid
	 */
	public static ServletRegistrationBean<DHtmlUpdateServlet> createCustomizableUpdateServlet(ZkProperties properties) {
		if (properties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		String updateUri = properties.getUpdateUri();
		if (updateUri == null || updateUri.isEmpty()) {
			throw new ZkConfigurationException("updateUri cannot be null or empty");
		}

		String path = updateUri + "/*";
		ServletRegistrationBean<DHtmlUpdateServlet> registration = new ServletRegistrationBean<>(
				new DHtmlUpdateServlet(), path);
		log.info(ZkConstants.LogMessages.SERVLET_REGISTRATION_PATH, "DHtmlUpdateServlet", path);
		return registration;
	}

	/**
	 * Creates a servlet registration bean for DHtmlResourceServlet.
	 * <p>
	 * This servlet handles ZK resource requests when a separate resource URI is configured.
	 * </p>
	 *
	 * @param properties the ZK configuration properties
	 * @return the servlet registration bean, or null if resource URI is not configured
	 * @throws ZkConfigurationException if the resource URI is invalid
	 */
	public static ServletRegistrationBean<DHtmlResourceServlet> createResourceServlet(ZkProperties properties) {
		if (properties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		String resourceUri = properties.getResourceUri();
		if (resourceUri == null || resourceUri.isEmpty()) {
			return null;
		}

		String path = resourceUri + "/*";
		ServletRegistrationBean<DHtmlResourceServlet> registration = new ServletRegistrationBean<>(
				new DHtmlResourceServlet(), path);
		log.info(ZkConstants.LogMessages.SERVLET_REGISTRATION_PATH, "DHtmlResourceServlet", path);
		return registration;
	}
}

