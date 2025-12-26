package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.zkoss.web.util.resource.ClassWebResource;

/**
 * Web MVC configuration for ZK Spring Boot integration.
 * <p>
 * This configuration class sets up the ZUL view resolver for resolving ZUL file views
 * in Spring MVC controllers. The view resolver is configured differently based on
 * the packaging type (JAR vs WAR).
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Configuration
@EnableConfigurationProperties({ ZkProperties.class })
@Slf4j
public class ZkWebMvcConfiguration implements WebMvcConfigurer {

	private final ZkProperties zkProperties;

	/**
	 * Constructs a new {@code ZkWebMvcConfiguration} with the specified properties.
	 *
	 * @param zkProperties the ZK configuration properties (must not be null)
	 * @throws ZkConfigurationException if zkProperties is null
	 */
	public ZkWebMvcConfiguration(ZkProperties zkProperties) {
		if (zkProperties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}
		this.zkProperties = zkProperties;
	}

	/**
	 * Configures the view resolver registry with ZUL view resolver if enabled.
	 * <p>
	 * For WAR packaging, the prefix is simply the configured prefix.
	 * For JAR packaging, the prefix includes the update URI and class web resource path.
	 * </p>
	 *
	 * @param registry the view resolver registry
	 */
	@Override
	public void configureViewResolvers(ViewResolverRegistry registry) {
		if (!zkProperties.isZulViewResolverEnabled()) {
			log.debug("ZUL view resolver is disabled");
			return;
		}

		String prefix = buildViewResolverPrefix();
		String suffix = zkProperties.getZulViewResolverSuffix();
		if (suffix == null) {
			suffix = ".zul";
		}

		log.info(ZkConstants.LogMessages.VIEW_RESOLVER_ENABLED, prefix, suffix);
		InternalResourceViewResolver resolver = new InternalResourceViewResolver(prefix, suffix);
		resolver.setOrder(InternalResourceViewResolver.LOWEST_PRECEDENCE);
		registry.viewResolver(resolver);
	}

	/**
	 * Builds the view resolver prefix based on packaging type.
	 *
	 * @return the view resolver prefix
	 */
	private String buildViewResolverPrefix() {
		String configuredPrefix = zkProperties.getZulViewResolverPrefix();
		if (configuredPrefix == null) {
			configuredPrefix = "";
		}

		if (zkProperties.isWar()) {
			return configuredPrefix + "/";
		} else {
			String updateUri = zkProperties.getUpdateUri();
			if (updateUri == null || updateUri.isEmpty()) {
				updateUri = ZkConstants.Uris.DEFAULT_UPDATE_URI;
			}
			return updateUri + ClassWebResource.PATH_PREFIX + configuredPrefix + "/";
		}
	}
}
