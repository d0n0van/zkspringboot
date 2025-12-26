package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.zkoss.zkmax.au.websocket.WebSocketFilter;
import org.zkoss.zkmax.au.websocket.WebSocketWebAppInit;
import org.zkoss.zkmax.ui.comet.CometAsyncServlet;

/**
 * Auto-configuration class for ZK Max (Enterprise Edition) features.
 * <p>
 * This configuration is only active when ZK Max classes are present in the classpath.
 * It configures:
 * <ul>
 *   <li>CometAsyncServlet for Servlet 3 server push</li>
 *   <li>WebSocketFilter for WebSocket support</li>
 *   <li>Servlet context attributes to prevent duplicate installation</li>
 * </ul>
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Configuration
@EnableConfigurationProperties({ ZkProperties.class })
@ConditionalOnClass(org.zkoss.zkmax.Version.class)
@Slf4j
public class ZkMaxAutoConfiguration {

	/**
	 * Creates a servlet context initializer to set attributes preventing duplicate installation.
	 * <p>
	 * This is required because the startup sequence in Spring Boot is different from a normal
	 * servlet webapp, and we need to avoid duplicate installation of CometAsyncServlet and
	 * WebSocketFilter.
	 * </p>
	 *
	 * @return the servlet context initializer
	 */
	@Bean
	public ServletContextInitializer manualServletConfigInit() {
		return servletContext -> {
			servletContext.setAttribute(ZkConstants.Attributes.COMET_ASYNC_INSTALLED, true);
			servletContext.setAttribute(ZkConstants.Attributes.WEBSOCKET_FILTER_INSTALLED, true);
			log.debug("Set servlet context attributes to prevent duplicate ZK Max component installation");
		};
	}

	/**
	 * Creates a servlet registration bean for CometAsyncServlet.
	 * <p>
	 * This servlet enables Servlet 3 Comet Server Push functionality (ZK Enterprise Edition only).
	 * The servlet is registered at {@value ZkConstants.Uris#DEFAULT_COMET_URI} by default.
	 * </p>
	 *
	 * @return the servlet registration bean
	 */
	@Bean
	@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.SERVLET3_PUSH_ENABLED, matchIfMissing = true)
	public ServletRegistrationBean<CometAsyncServlet> cometAsyncServlet() {
		final String cometUri = ZkConstants.Uris.DEFAULT_COMET_URI;
		ServletRegistrationBean<CometAsyncServlet> registration = new ServletRegistrationBean<>(
				new CometAsyncServlet(), cometUri + "/*");
		registration.setAsyncSupported(true);
		log.info(ZkConstants.LogMessages.SERVLET_REGISTRATION_PATH, "CometAsyncServlet", cometUri);
		return registration;
	}

	/**
	 * Creates a filter registration bean for WebSocketFilter.
	 * <p>
	 * This filter enables WebSocket support for ZK Max (Enterprise Edition only).
	 * The filter is only registered when websockets are enabled in zk.xml.
	 * </p>
	 *
	 * @return the filter registration bean
	 */
	@Bean
	@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.WEBSOCKETS_ENABLED, matchIfMissing = true)
	public FilterRegistrationBean<WebSocketFilter> wsFilter() {
		return ZkFilterRegistrationFactory.createWebSocketFilter();
	}
}
