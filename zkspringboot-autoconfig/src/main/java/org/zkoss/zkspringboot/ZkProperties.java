package org.zkoss.zkspringboot;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Pattern;

/**
 * Configuration properties for ZK Spring Boot integration.
 * <p>
 * These properties can be configured in {@code application.properties} or {@code application.yml}
 * using the {@code zk.*} prefix. Spring Boot supports relaxed binding, so properties can be
 * written in various formats (e.g., {@code zk.update-uri}, {@code zk.updateUri}, {@code ZK_UPDATE_URI}).
 * </p>
 * <p>
 * For more information on Spring Boot configuration properties, see:
 * <a href="https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.external-config.typesafe-configuration-properties">
 * Spring Boot Documentation - Configuration Properties</a>
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 * @see ConfigurationProperties
 */
@ConfigurationProperties(prefix = ZkConstants.Properties.PREFIX)
@Validated
@Getter
@Setter
public class ZkProperties {

	/**
	 * Spring Boot packaging type: "jar" or "war".
	 * <p>
	 * Determines how the application is packaged and affects resource loading behavior.
	 * </p>
	 */
	@Pattern(regexp = "(jar)|(war)", message = "springbootPackaging must be either 'jar' or 'war'")
	private String springbootPackaging = ZkConstants.Packaging.JAR;

	/**
	 * URI path for ZK's update engine servlet.
	 * <p>
	 * This URI must start with a slash and cannot contain any further slashes.
	 * Default is {@value ZkConstants.Uris#DEFAULT_UPDATE_URI}.
	 * </p>
	 * <p>
	 * Example: {@code /zkau}
	 * </p>
	 */
	@Pattern(regexp = "/[^/]+", message = "updateUri must start with a slash and cannot contain any further slashes, e.g. '/zkau'")
	private String updateUri = ZkConstants.Uris.DEFAULT_UPDATE_URI;

	/**
	 * URI path for ZK's resource engine servlet (optional).
	 * <p>
	 * If set, enables a separate servlet path for ZK's Resource Engine (since ZK 9.5.0).
	 * This URI must start with a slash and cannot contain any further slashes.
	 * </p>
	 * <p>
	 * Example: {@code /zkres}
	 * </p>
	 */
	@Pattern(regexp = "/[^/]+", message = "resourceUri must start with a slash and cannot contain any further slashes, e.g. '/zkres'")
	private String resourceUri = null;
	/**
	 * Enable WebSocket support (ZK Enterprise Edition only).
	 * <p>
	 * When enabled, registers the WebSocket filter for ZK Max WebSocket support.
	 * </p>
	 */
	private boolean websocketsEnabled = true;

	/**
	 * Enable Servlet 3 Comet Server Push (ZK Enterprise Edition only).
	 * <p>
	 * When enabled, registers the CometAsyncServlet for server push functionality.
	 * </p>
	 */
	private boolean servlet3PushEnabled = true;

	/**
	 * Homepage view name (optional).
	 * <p>
	 * When set, creates a Spring MVC controller mapping the root path "/" to this view name.
	 * The view will be resolved using the configured ZUL view resolver.
	 * </p>
	 */
	private String homepage = null;

	/**
	 * Enable ZUL view resolver.
	 * <p>
	 * When enabled, configures an InternalResourceViewResolver for resolving ZUL file views.
	 * </p>
	 */
	private boolean zulViewResolverEnabled = true;

	/**
	 * Prefix for ZUL view resolver.
	 * <p>
	 * This prefix is prepended to view names when resolving ZUL files.
	 * </p>
	 */
	private String zulViewResolverPrefix = "";

	/**
	 * Suffix for ZUL view resolver.
	 * <p>
	 * This suffix is appended to view names when resolving ZUL files.
	 * Default is ".zul".
	 * </p>
	 */
	private String zulViewResolverSuffix = ".zul";

	/**
	 * URL pattern for Richlet filter mapping (optional).
	 * <p>
	 * When set, enables ZK's RichletFilter with the specified URL pattern.
	 * Requires additional richlet mappings configured in zk.xml.
	 * </p>
	 * <p>
	 * Example: {@code /richlet/*}
	 * </p>
	 */
	private String richletFilterMapping = null;

	/**
	 * URL pattern for stateless dispatcher richlet filter mapping (optional).
	 * <p>
	 * When set along with {@link #statelessDispatcherRichletFilterBase}, enables
	 * the stateless DispatcherRichletFilter.
	 * </p>
	 * <p>
	 * Example: {@code /*}
	 * </p>
	 */
	private String statelessDispatcherRichletFilterMapping;

	/**
	 * Base package(s) for stateless dispatcher richlet filter (optional).
	 * <p>
	 * Comma-separated list of base packages where StatelessRichlet classes are located.
	 * Required when {@link #statelessDispatcherRichletFilterMapping} is set.
	 * </p>
	 * <p>
	 * Example: {@code com.example.richlets}
	 * </p>
	 */
	private String statelessDispatcherRichletFilterBase;

	/**
	 * Enable client MVVM listener.
	 * <p>
	 * When enabled, adds BinderPropertiesRenderer as a listener for client-side MVVM support.
	 * </p>
	 */
	private boolean clientMvvmListenerEnabled;

	/**
	 * Enable client MVVM globally.
	 * <p>
	 * When enabled, sets the default composer class to ClientBindComposer for the entire application.
	 * </p>
	 */
	private boolean clientMvvmGloballyEnabled;

	/**
	 * Checks if the packaging type is WAR.
	 *
	 * @return {@code true} if packaging is WAR, {@code false} otherwise
	 */
	public boolean isWar() {
		return ZkConstants.Packaging.WAR.equals(getSpringbootPackaging());
	}
}