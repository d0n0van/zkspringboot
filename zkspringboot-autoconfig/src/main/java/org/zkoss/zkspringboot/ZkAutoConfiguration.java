package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.zkoss.zk.au.http.DHtmlResourceServlet;
import org.zkoss.zk.au.http.DHtmlUpdateServlet;
import org.zkoss.zk.ui.http.DHtmlLayoutServlet;
import org.zkoss.zk.ui.http.HttpSessionListener;
import org.zkoss.zk.ui.http.RichletFilter;
import org.zkoss.zk.ui.http.WebManager;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;

/**
 * Auto-configuration class for ZK Spring Boot integration.
 * <p>
 * This class automatically configures ZK servlets, filters, and listeners based on
 * the properties defined in {@link ZkProperties}. It uses factory classes to
 * create servlet and filter registrations, reducing code duplication and improving
 * maintainability.
 * </p>
 * <p>
 * The configuration is conditional based on:
 * <ul>
 *   <li>Presence of ZATS (for testing scenarios)</li>
 *   <li>Configuration properties (for optional features)</li>
 * </ul>
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 * @see ZkProperties
 * @see ZkServletRegistrationFactory
 * @see ZkFilterRegistrationFactory
 */
@Configuration
@EnableConfigurationProperties({ ZkProperties.class })
@Slf4j
public class ZkAutoConfiguration {

	private final ZkProperties zkProperties;

	/**
	 * Constructs a new {@code ZkAutoConfiguration} with the specified properties.
	 *
	 * @param zkProperties the ZK configuration properties (must not be null)
	 * @throws ZkConfigurationException if zkProperties is null
	 */
	public ZkAutoConfiguration(ZkProperties zkProperties) {
		if (zkProperties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}
		this.zkProperties = zkProperties;
	}

	/**
	 * Creates a servlet registration bean for DHtmlLayoutServlet.
	 * <p>
	 * Even in JAR packaging, the servlet's init() method performs important initialization
	 * tasks related to download behavior. This registration ensures those tasks are executed.
	 * Related to ZK-1619.
	 * </p>
	 *
	 * @return the servlet registration bean
	 * @throws ZkConfigurationException if configuration is invalid
	 */
	@Bean
	public ServletRegistrationBean<DHtmlLayoutServlet> dHtmlLayoutServlet() {
		try {
			return ZkServletRegistrationFactory.createLayoutServlet(zkProperties);
		} catch (ZkConfigurationException e) {
			log.error("Failed to create DHtmlLayoutServlet registration", e);
			throw e;
		}
	}

	/**
	 * Creates a filter registration bean for RichletFilter.
	 * <p>
	 * This filter is only registered when the {@code zk.richlet-filter-mapping} property is set.
	 * The RichletFilter enables ZK Richlet functionality with the specified URL pattern.
	 * Requires additional richlet mappings configured in zk.xml.
	 * </p>
	 *
	 * @return the filter registration bean
	 * @throws ZkConfigurationException if the filter mapping is invalid
	 */
	@Bean
	@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.RICHLET_FILTER_MAPPING)
	public FilterRegistrationBean<RichletFilter> richletFilter() {
		try {
			return ZkFilterRegistrationFactory.createRichletFilter(zkProperties);
		} catch (ZkConfigurationException e) {
			log.error("Failed to create RichletFilter registration", e);
			throw e;
		}
	}

	/**
	 * Creates a servlet registration bean for DHtmlUpdateServlet with default URI.
	 * <p>
	 * This registration is used when ZATS is detected in the classpath, as ZATS doesn't
	 * support custom update URIs. The default URI "/zkau/*" is used.
	 * </p>
	 *
	 * @return the servlet registration bean
	 */
	@Bean
	@ConditionalOnClass(name = ZkConstants.ClassNames.ZATS_MIMIC)
	public ServletRegistrationBean<DHtmlUpdateServlet> defaultDHtmlUpdateServlet() {
		return ZkServletRegistrationFactory.createDefaultUpdateServlet();
	}

	/**
	 * Creates a servlet registration bean for DHtmlUpdateServlet with custom URI.
	 * <p>
	 * This registration is used when ZATS is not present, allowing custom update URI
	 * configuration via the {@code zk.update-uri} property.
	 * </p>
	 *
	 * @return the servlet registration bean
	 * @throws ZkConfigurationException if the update URI is invalid
	 */
	@Bean
	@ConditionalOnMissingClass(ZkConstants.ClassNames.ZATS_MIMIC)
	public ServletRegistrationBean<DHtmlUpdateServlet> customizableDHtmlUpdateServlet() {
		try {
			return ZkServletRegistrationFactory.createCustomizableUpdateServlet(zkProperties);
		} catch (ZkConfigurationException e) {
			log.error("Failed to create customizable DHtmlUpdateServlet registration", e);
			throw e;
		}
	}

	/**
	 * Creates an HTTP session listener for ZK WebManager initialization.
	 * <p>
	 * With ZATS, the listener needs to be configured in web.xml (custom update URI isn't
	 * supported by ZATS anyway). ZATS runs with its own embedded Jetty, so this listener
	 * is not needed in that scenario.
	 * </p>
	 * <p>
	 * For WAR packaging, a standard HttpSessionListener is returned. For JAR packaging,
	 * a custom listener is created that initializes the WebManager.
	 * </p>
	 *
	 * @return the HTTP session listener
	 * @throws ZkInitializationException if WebManager initialization fails
	 */
	@Bean
	@ConditionalOnMissingClass(ZkConstants.ClassNames.ZATS_MIMIC)
	public HttpSessionListener httpSessionListener() {
		if (zkProperties.isWar()) {
			return new HttpSessionListener();
		}

		return new HttpSessionListener() {
			private WebManager webManager;

			@Override
			public void contextInitialized(ServletContextEvent sce) {
				try {
					final ServletContext ctx = sce.getServletContext();
					if (WebManager.getWebManagerIfAny(ctx) != null) {
						throw new ZkInitializationException(
								"ZK WebManager already exists. Could not initialize via Spring Boot configuration.");
					}

					String updateUri = zkProperties.getUpdateUri();
					if (updateUri == null || updateUri.isEmpty()) {
						throw new ZkInitializationException("updateUri cannot be null or empty");
					}

					String resourceUri = zkProperties.getResourceUri();
					if (resourceUri == null || resourceUri.isEmpty()) {
						webManager = new WebManager(ctx, updateUri);
					} else {
						webManager = new WebManager(ctx, updateUri, resourceUri);
					}
					log.debug("ZK WebManager initialized successfully for JAR packaging");
				} catch (Exception e) {
					log.error("Failed to initialize ZK WebManager", e);
					if (e instanceof ZkInitializationException) {
						throw e;
					}
					throw new ZkInitializationException("Failed to initialize ZK WebManager", e);
				}
			}

			@Override
			public void contextDestroyed(ServletContextEvent sce) {
				if (webManager != null) {
					try {
						webManager.destroy();
						log.debug("ZK WebManager destroyed successfully");
					} catch (Exception e) {
						log.warn("Error destroying ZK WebManager", e);
					}
				}
			}
		};
	}

	/**
	 * Creates a servlet registration bean for DHtmlResourceServlet.
	 * <p>
	 * This servlet is only registered when the {@code zk.resource-uri} property is set.
	 * It handles ZK resource requests when a separate resource URI is configured.
	 * </p>
	 *
	 * @return the servlet registration bean, or null if resource URI is not configured
	 * @throws ZkConfigurationException if the resource URI is invalid
	 */
	@Bean
	@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.RESOURCE_URI)
	public ServletRegistrationBean<DHtmlResourceServlet> dHtmlResourceServlet() {
		try {
			return ZkServletRegistrationFactory.createResourceServlet(zkProperties);
		} catch (ZkConfigurationException e) {
			log.error("Failed to create DHtmlResourceServlet registration", e);
			throw e;
		}
	}

}
