package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.zkoss.zk.ui.http.RichletFilter;
import org.zkoss.zkmax.au.websocket.WebSocketFilter;
import org.zkoss.stateless.ui.http.DispatcherRichletFilter;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory class for creating ZK filter registration beans.
 * <p>
 * This factory centralizes the creation logic for ZK filters to reduce code duplication
 * and ensure consistent configuration across the application.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Slf4j
public final class ZkFilterRegistrationFactory {

	/**
	 * Private constructor to prevent instantiation.
	 */
	private ZkFilterRegistrationFactory() {
		throw new UnsupportedOperationException("Utility class cannot be instantiated");
	}

	/**
	 * Creates a filter registration bean for RichletFilter.
	 * <p>
	 * The RichletFilter enables ZK Richlet functionality with the specified URL pattern.
	 * Requires additional richlet mappings configured in zk.xml.
	 * </p>
	 *
	 * @param properties the ZK configuration properties
	 * @return the filter registration bean
	 * @throws ZkConfigurationException if the filter mapping is invalid
	 */
	public static FilterRegistrationBean<RichletFilter> createRichletFilter(ZkProperties properties) {
		if (properties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		String richletFilterMapping = properties.getRichletFilterMapping();
		if (richletFilterMapping == null || richletFilterMapping.isEmpty()) {
			throw new ZkConfigurationException("richletFilterMapping cannot be null or empty");
		}

		FilterRegistrationBean<RichletFilter> registration = new FilterRegistrationBean<>(new RichletFilter());
		registration.addUrlPatterns(richletFilterMapping);
		log.info(ZkConstants.LogMessages.FILTER_REGISTRATION, "RichletFilter", richletFilterMapping);
		return registration;
	}

	/**
	 * Creates a filter registration bean for WebSocketFilter.
	 * <p>
	 * This filter enables WebSocket support for ZK Max (Enterprise Edition only).
	 * </p>
	 *
	 * @return the filter registration bean
	 */
	public static FilterRegistrationBean<WebSocketFilter> createWebSocketFilter() {
		FilterRegistrationBean<WebSocketFilter> registration = new FilterRegistrationBean<>(new WebSocketFilter());
		String webSocketUrl = org.zkoss.zkmax.au.websocket.WebSocketWebAppInit.getWebSocketUrl();
		String path = webSocketUrl + "/*";
		registration.addUrlPatterns(path);
		log.info(ZkConstants.LogMessages.FILTER_REGISTRATION_PATH, "WebSocketFilter", path);
		return registration;
	}

	/**
	 * Creates a filter registration bean for DispatcherRichletFilter (stateless).
	 * <p>
	 * This filter enables stateless richlet dispatching with the specified base packages.
	 * </p>
	 *
	 * @param properties the ZK configuration properties
	 * @return the filter registration bean, or null if configuration is invalid
	 * @throws ZkConfigurationException if required properties are missing
	 */
	public static FilterRegistrationBean<DispatcherRichletFilter> createStatelessDispatcherRichletFilter(
			ZkProperties properties) {
		if (properties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		String basePackages = properties.getStatelessDispatcherRichletFilterBase();
		if (basePackages == null || basePackages.isEmpty()) {
			log.warn(ZkConstants.LogMessages.WARN_EMPTY_BASE_PACKAGES);
			return null;
		}

		String filterMapping = properties.getStatelessDispatcherRichletFilterMapping();
		if (filterMapping == null || filterMapping.isEmpty()) {
			throw new ZkConfigurationException("statelessDispatcherRichletFilterMapping cannot be null or empty");
		}

		FilterRegistrationBean<DispatcherRichletFilter> registration = new FilterRegistrationBean<>(
				new DispatcherRichletFilter());
		registration.addUrlPatterns(filterMapping);

		Map<String, String> initParams = new HashMap<>();
		initParams.put(ZkConstants.Mappings.BASE_PACKAGES_PARAM, basePackages);
		registration.setInitParameters(initParams);

		log.info(ZkConstants.LogMessages.STATELESS_FILTER_CONFIGURATION, filterMapping, basePackages);
		return registration;
	}
}

