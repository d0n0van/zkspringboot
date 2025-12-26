package org.zkoss.zkspringboot.zats;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.util.ClassUtils;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.WebApplicationContext;
import org.zkoss.zkspringboot.ZkConstants;
import org.zkoss.zkspringboot.ZkInitializationException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;

/**
 * ContextLoaderListener implementation for loading Spring Boot application context using ZATS' embedded Jetty.
 * <p>
 * This listener is used in ZATS testing scenarios to initialize a Spring Boot application context
 * within ZATS' embedded Jetty server. It reads the configuration class name from the servlet context
 * init parameter {@code contextConfigLocation} and creates the Spring Boot application context accordingly.
 * </p>
 * <p>
 * <strong>Note:</strong> This is primarily intended for testing scenarios with ZATS.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Slf4j
public class ZatsSpringBootContextLoaderListener extends ContextLoaderListener {

	/**
	 * Servlet context init parameter name for the Spring Boot configuration class.
	 */
	public static final String CONTEXT_CONFIG_LOCATION = ZkConstants.Attributes.CONTEXT_CONFIG_LOCATION;

	/**
	 * Initializes the Spring Boot application context when the servlet context is initialized.
	 * <p>
	 * Reads the configuration class name from the servlet context init parameter and creates
	 * the Spring Boot application context using ZatsSpringBootServletInitializer.
	 * </p>
	 *
	 * @param sce the servlet context event
	 * @throws ZkInitializationException if initialization fails
	 */
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		try {
			final String contextConfigLocation = sce.getServletContext().getInitParameter(CONTEXT_CONFIG_LOCATION);
			if (contextConfigLocation == null || contextConfigLocation.isEmpty()) {
				log.warn("contextConfigLocation init parameter is not set. Spring Boot context will not be initialized.");
				return;
			}

			log.debug("Initializing Spring Boot context with configuration class: {}", contextConfigLocation);
			new ZatsSpringBootServletInitializer(contextConfigLocation).onStartup(sce.getServletContext());
			log.info("Spring Boot context initialized successfully for ZATS testing");
		} catch (Exception e) {
			log.error("Failed to initialize Spring Boot context for ZATS", e);
			if (e instanceof ZkInitializationException) {
				throw e;
			}
			throw new ZkInitializationException("Failed to initialize Spring Boot context for ZATS", e);
		}
	}

	/**
	 * SpringBootServletInitializer implementation for ZATS testing scenarios.
	 * <p>
	 * This class extends SpringBootServletInitializer to create a Spring Boot application context
	 * within ZATS' embedded Jetty server. It is designed to be instantiated explicitly with a
	 * configuration class name, rather than being auto-detected by Spring's classpath scanning.
	 * </p>
	 */
	@Slf4j
	public static class ZatsSpringBootServletInitializer extends SpringBootServletInitializer {
		private final String contextConfigLocation;

		/**
		 * Default constructor for auto-detection by Spring/Tomcat classpath scanning.
		 * <p>
		 * This constructor leaves contextConfigLocation as null, preventing initialization
		 * when the class is auto-detected. Initialization should only occur when explicitly
		 * created with a configuration class name.
		 * </p>
		 */
		public ZatsSpringBootServletInitializer() {
			this.contextConfigLocation = null;
		}

		/**
		 * Constructor for explicit initialization with a configuration class name.
		 * <p>
		 * This constructor is used when the class is explicitly created for ZATS testing
		 * scenarios with a specific configuration class.
		 * </p>
		 *
		 * @param contextConfigLocation the fully qualified name of the Spring Boot configuration class
		 * @throws ZkInitializationException if contextConfigLocation is null or empty
		 */
		public ZatsSpringBootServletInitializer(String contextConfigLocation) {
			if (contextConfigLocation == null || contextConfigLocation.isEmpty()) {
				throw new ZkInitializationException("contextConfigLocation cannot be null or empty");
			}
			this.contextConfigLocation = contextConfigLocation;
		}

		/**
		 * Initializes the Spring Boot application context on servlet context startup.
		 * <p>
		 * Only initializes when created explicitly with a contextConfigLocation (not when
		 * auto-detected by classpath scanning).
		 * </p>
		 *
		 * @param servletContext the servlet context
		 * @throws ZkInitializationException if context initialization fails
		 */
		@Override
		public void onStartup(ServletContext servletContext) {
			if (contextConfigLocation == null) {
				log.debug("ZatsSpringBootServletInitializer not initialized - contextConfigLocation is null");
				return;
			}

			try {
				log.debug("Creating root application context for ZATS with configuration: " + contextConfigLocation);
				// createRootApplicationContext is synchronous and handles context creation, refresh, and registration
				WebApplicationContext applicationContext = createRootApplicationContext(servletContext);

				// Verify context was created and is active
				if (applicationContext instanceof ConfigurableApplicationContext configurableContext) {
					if (!configurableContext.isActive()) {
						throw new ZkInitializationException(
								"Application context was not properly initialized - context is not active");
					}
					log.debug("Application context is active and ready");
				} else {
					log.warn("Application context is not a ConfigurableApplicationContext - cannot verify active state");
				}
			} catch (ZkInitializationException e) {
				log.error("Failed to initialize application context for ZATS", e);
				throw e;
			} catch (Exception e) {
				log.error("Unexpected error during application context initialization for ZATS", e);
				throw new ZkInitializationException("Failed to initialize application context for ZATS", e);
			}
		}

		/**
		 * Configures the SpringApplicationBuilder with the specified configuration class.
		 *
		 * @param builder the Spring application builder
		 * @return the configured builder
		 * @throws ZkInitializationException if the configuration class cannot be found or loaded
		 */
		@Override
		protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
			try {
				// For Spring Boot JARs (BOOT-INF structure), we need to use Spring's classloader resolution
				// This is necessary for Spring Boot JARs where classes are in BOOT-INF/classes/
				log.debug("Configuring SpringApplicationBuilder with configuration class: " + contextConfigLocation);
				
				// Try to load the class using Spring's ClassUtils which handles multiple classloaders
				Class<?> configClass = null;
				ClassNotFoundException lastException = null;
				
				// Try 1: Use Spring's ClassUtils which tries multiple classloaders
				// This handles Spring Boot JARs and nested JARs
				try {
					configClass = ClassUtils.forName(contextConfigLocation, null);
				} catch (ClassNotFoundException e) {
					lastException = e;
				}
				
				// Try 2: If ClassUtils fails, try the parent classloader (AppClassLoader)
				// which should have access to all Maven dependencies
				if (configClass == null) {
					try {
						ClassLoader parentClassLoader = getClass().getClassLoader();
						configClass = Class.forName(contextConfigLocation, true, parentClassLoader);
					} catch (ClassNotFoundException e) {
						lastException = e;
					}
				}
				
				// Try 3: Try the thread context classloader (WebAppClassLoader in ZATS)
				if (configClass == null) {
					try {
						ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
						if (contextClassLoader != null) {
							configClass = Class.forName(contextConfigLocation, true, contextClassLoader);
						}
					} catch (ClassNotFoundException e) {
						lastException = e;
					}
				}
				
				if (configClass == null) {
					String message = String.format("Configuration class '%s' not found in any classloader. " +
							"Make sure the module containing this class is included as a dependency.", contextConfigLocation);
					log.error(message, lastException);
					throw new ZkInitializationException(message, lastException);
				}
				
				log.debug("Loading configuration class: " + configClass.getName() + " from classloader: " + configClass.getClassLoader());
				return builder.sources(configClass);
			} catch (ZkInitializationException e) {
				throw e;
			} catch (Exception e) {
				String message = String.format("Failed to configure SpringApplicationBuilder with configuration class '%s'. " +
						"Make sure the module containing this class is included as a dependency.", contextConfigLocation);
				log.error(message, e);
				throw new ZkInitializationException(message, e);
			}
		}
	}
}
