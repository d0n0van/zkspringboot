package org.zkoss.zkspringboot;

/**
 * Constants used throughout the ZK Spring Boot integration.
 * <p>
 * This class contains all magic strings, URIs, property names, and other constants
 * to improve maintainability and reduce code duplication.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
public final class ZkConstants {

	/**
	 * Private constructor to prevent instantiation.
	 */
	private ZkConstants() {
		throw new UnsupportedOperationException("Utility class cannot be instantiated");
	}

	/**
	 * Default URI paths for ZK servlets.
	 */
	public static final class Uris {
		/**
		 * Default update URI for ZK's update engine.
		 */
		public static final String DEFAULT_UPDATE_URI = "/zkau";

		/**
		 * Default comet URI for ZK Max comet servlet.
		 */
		public static final String DEFAULT_COMET_URI = "/zkcomet";

		/**
		 * Default resource URI for ZK's resource engine.
		 */
		public static final String DEFAULT_RESOURCE_URI = "/zkres";

		/**
		 * Root path mapping.
		 */
		public static final String ROOT_PATH = "/";

		private Uris() {
			// Utility class
		}
	}

	/**
	 * Configuration property names and prefixes.
	 */
	public static final class Properties {
		/**
		 * Property prefix for all ZK Spring Boot configuration properties.
		 */
		public static final String PREFIX = "zk";

		/**
		 * Property name for Spring Boot packaging type.
		 */
		public static final String SPRINGBOOT_PACKAGING = "springboot-packaging";

		/**
		 * Property name for homepage configuration.
		 */
		public static final String HOMEPAGE = "homepage";

		/**
		 * Property name for update URI.
		 */
		public static final String UPDATE_URI = "update-uri";

		/**
		 * Property name for resource URI.
		 */
		public static final String RESOURCE_URI = "resource-uri";

		/**
		 * Property name for richlet filter mapping.
		 */
		public static final String RICHLET_FILTER_MAPPING = "richlet-filter-mapping";

		/**
		 * Property name for websockets enabled flag.
		 */
		public static final String WEBSOCKETS_ENABLED = "websockets-enabled";

		/**
		 * Property name for servlet3 push enabled flag.
		 */
		public static final String SERVLET3_PUSH_ENABLED = "servlet3-push-enabled";

		/**
		 * Property name for ZUL view resolver enabled flag.
		 */
		public static final String ZUL_VIEW_RESOLVER_ENABLED = "zul-view-resolver-enabled";

		/**
		 * Property name for ZUL view resolver prefix.
		 */
		public static final String ZUL_VIEW_RESOLVER_PREFIX = "zul-view-resolver-prefix";

		/**
		 * Property name for ZUL view resolver suffix.
		 */
		public static final String ZUL_VIEW_RESOLVER_SUFFIX = "zul-view-resolver-suffix";

		/**
		 * Property name for stateless dispatcher richlet filter mapping.
		 */
		public static final String STATELESS_DISPATCHER_RICHLET_FILTER_MAPPING = "stateless-dispatcher-richlet-filter-mapping";

		/**
		 * Property name for stateless dispatcher richlet filter base packages.
		 */
		public static final String STATELESS_DISPATCHER_RICHLET_FILTER_BASE = "stateless-dispatcher-richlet-filter-base";

		/**
		 * Property name for client MVVM listener enabled flag.
		 */
		public static final String CLIENT_MVVM_LISTENER_ENABLED = "client-mvvm-listener-enabled";

		/**
		 * Property name for client MVVM globally enabled flag.
		 */
		public static final String CLIENT_MVVM_GLOBALLY_ENABLED = "client-mvvm-globally-enabled";

		private Properties() {
			// Utility class
		}
	}

	/**
	 * Servlet context attribute names.
	 */
	public static final class Attributes {
		/**
		 * Attribute indicating CometAsyncServlet is installed.
		 */
		public static final String COMET_ASYNC_INSTALLED = "org.zkoss.zkmax.ui.comet.async.installed";

		/**
		 * Attribute indicating WebSocket filter is installed.
		 */
		public static final String WEBSOCKET_FILTER_INSTALLED = "org.zkoss.zkmax.au.websocket.filter.installed";

		/**
		 * Servlet context parameter name for context configuration location.
		 */
		public static final String CONTEXT_CONFIG_LOCATION = "contextConfigLocation";

		/**
		 * Root web application context attribute name.
		 */
		public static final String ROOT_WEB_APPLICATION_CONTEXT = "org.springframework.web.context.WebApplicationContext.ROOT";

		private Attributes() {
			// Utility class
		}
	}

	/**
	 * Class names used for conditional configuration.
	 */
	public static final class ClassNames {
		/**
		 * ZATS mimic class name for conditional configuration.
		 */
		public static final String ZATS_MIMIC = "org.zkoss.zats.mimic.Zats";

		/**
		 * ZK Max version class name for conditional configuration.
		 */
		public static final String ZKMAX_VERSION = "org.zkoss.zkmax.Version";

		/**
		 * ZK Stateless version class name for conditional configuration.
		 */
		public static final String STATELESS_VERSION = "org.zkoss.stateless.Version";

		/**
		 * ZK Client Bind version class name for conditional configuration.
		 */
		public static final String CLIENT_BIND_VERSION = "org.zkoss.clientbind.Version";

		/**
		 * Client Bind BinderPropertiesRenderer class name.
		 */
		public static final String BINDER_PROPERTIES_RENDERER = "org.zkoss.clientbind.BinderPropertiesRenderer";

		/**
		 * Client Bind ClientBindComposer class name.
		 */
		public static final String CLIENT_BIND_COMPOSER = "org.zkoss.clientbind.ClientBindComposer";

		private ClassNames() {
			// Utility class
		}
	}

	/**
	 * Library property names.
	 */
	public static final class LibraryProperties {
		/**
		 * Property name for default composer class.
		 */
		public static final String DEFAULT_COMPOSER_CLASS = "org.zkoss.bind.defaultComposer.class";

		private LibraryProperties() {
			// Utility class
		}
	}

	/**
	 * Servlet URL patterns and mappings.
	 */
	public static final class Mappings {
		/**
		 * URL pattern for ZUL files.
		 */
		public static final String ZUL_PATTERN = "*.zul";

		/**
		 * URL pattern for ZHTML files.
		 */
		public static final String ZHTML_PATTERN = "*.zhtml";

		/**
		 * URL pattern parameter name for base packages.
		 */
		public static final String BASE_PACKAGES_PARAM = "basePackages";

		private Mappings() {
			// Utility class
		}
	}

	/**
	 * Logging message prefixes.
	 */
	public static final class LogMessages {
		/**
		 * Prefix for all ZK Spring Boot log messages.
		 */
		public static final String PREFIX = "ZK-Springboot:";

		/**
		 * Message for servlet registration.
		 */
		public static final String SERVLET_REGISTRATION = PREFIX + " ServletRegistrationBean for {} with url pattern {}";

		/**
		 * Message for filter registration.
		 */
		public static final String FILTER_REGISTRATION = PREFIX + " FilterRegistrationBean for {} with url pattern {}";

		/**
		 * Message for servlet registration with path.
		 */
		public static final String SERVLET_REGISTRATION_PATH = PREFIX + " ServletRegistrationBean for {} with path {}";

		/**
		 * Message for filter registration with path.
		 */
		public static final String FILTER_REGISTRATION_PATH = PREFIX + " FilterRegistrationBean for {} with path {}";

		/**
		 * Message for homepage configuration.
		 */
		public static final String HOMEPAGE_CONFIGURATION = PREFIX + " ZkHomepageConfiguration enabled - mapping the root path '/' to '{}'";

		/**
		 * Message for view resolver configuration.
		 */
		public static final String VIEW_RESOLVER_ENABLED = PREFIX + " InternalViewResolver enabled - e.g. resolving view 'example' to '{}example{}'";

		/**
		 * Message for stateless filter configuration.
		 */
		public static final String STATELESS_FILTER_CONFIGURATION = PREFIX + " add stateless DispatcherRichletFilter with url pattern {}, base packages: {}";

		/**
		 * Message for client MVVM listener addition.
		 */
		public static final String CLIENT_MVVM_LISTENER_ADDED = PREFIX + " add {}";

		/**
		 * Message for client MVVM globally enabled.
		 */
		public static final String CLIENT_MVVM_GLOBALLY_ENABLED = PREFIX + " enable client MVVM globally";

		/**
		 * Warning message for empty base packages.
		 */
		public static final String WARN_EMPTY_BASE_PACKAGES = PREFIX + " stateless-dispatcher-richlet-filter-base should not be empty";

		/**
		 * Error message for failed client MVVM listener addition.
		 */
		public static final String ERROR_CLIENT_MVVM_LISTENER_FAILED = PREFIX + " Failed to add {}";

		private LogMessages() {
			// Utility class
		}
	}

	/**
	 * Packaging types.
	 */
	public static final class Packaging {
		/**
		 * JAR packaging type.
		 */
		public static final String JAR = "jar";

		/**
		 * WAR packaging type.
		 */
		public static final String WAR = "war";

		private Packaging() {
			// Utility class
		}
	}
}

