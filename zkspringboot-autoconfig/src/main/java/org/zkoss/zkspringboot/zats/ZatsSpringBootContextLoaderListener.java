package org.zkoss.zkspringboot.zats;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.WebApplicationContext;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;

//import org.springframework.boot.web.support.SpringBootServletInitializer; /*Spring boot 1.5.x*/

/**
 * experimental ContextLoaderListener to load a spring boot application context using ZATS' embedded jetty
 */
public class ZatsSpringBootContextLoaderListener extends ContextLoaderListener {

	public static final String CONTEXT_CONFIG_LOCATION = "contextConfigLocation";

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		final String contextConfigLocation = sce.getServletContext().getInitParameter(CONTEXT_CONFIG_LOCATION);
		if (contextConfigLocation != null) {
			new ZatsSpringBootServletInitializer(contextConfigLocation).onStartup(sce.getServletContext());
		}
	}

	public static class ZatsSpringBootServletInitializer extends SpringBootServletInitializer {
		private String contextConfigLocation = null;

		public ZatsSpringBootServletInitializer() {
			// NOOP: auto created by spring/tomcats classpath scanning don't initialize!!
			// contextConfigLocation remains null -> no init
		}

		public ZatsSpringBootServletInitializer(String contextConfigLocation) {
			// explicitly created with contextConfigLocation -> for intentional ZATS testing
			this.contextConfigLocation = contextConfigLocation;
		}

		@Override
		public void onStartup(ServletContext servletContext) {
			//only initialize when created from ZatsSpringBootContextLoaderListener.contextInitialized
			if (contextConfigLocation != null) {
				// createRootApplicationContext is synchronous and handles context creation, refresh, and registration
				// Just ensure it completes before returning
				WebApplicationContext applicationContext = createRootApplicationContext(servletContext);
				// Verify context was created and is active
				if (applicationContext instanceof ConfigurableApplicationContext configurableContext) {
					// Ensure context is active - createRootApplicationContext should have already done this
					if (!configurableContext.isActive()) {
						throw new IllegalStateException("Application context was not properly initialized");
					}
				}
			}
		}

		@Override
		protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
			try {
				Class<?> configClass = Class.forName(contextConfigLocation);
				return builder.sources(configClass);
			} catch (ClassNotFoundException e) {
				throw new IllegalArgumentException("couldn't initialize contextConfigLocation");
			}
		}
	}
}
