package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Configuration class for ZK homepage mapping.
 * <p>
 * This configuration creates a Spring MVC controller that maps the root path "/" to
 * a configured homepage view name. The view will be resolved using the configured
 * ZUL view resolver.
 * </p>
 * <p>
 * This configuration is only active when the {@code zk.homepage} property is set.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 4.0.1
 */
@Configuration
@Controller
@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.HOMEPAGE)
@EnableConfigurationProperties({ ZkProperties.class })
@Slf4j
public class ZkHomepageConfiguration {

	private final String homepage;

	/**
	 * Constructs a new {@code ZkHomepageConfiguration} with the specified properties.
	 *
	 * @param zkProperties the ZK configuration properties (must not be null)
	 * @throws ZkConfigurationException if zkProperties is null or homepage is not set
	 */
	public ZkHomepageConfiguration(ZkProperties zkProperties) {
		if (zkProperties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}

		String configuredHomepage = zkProperties.getHomepage();
		if (configuredHomepage == null || configuredHomepage.isEmpty()) {
			throw new ZkConfigurationException("homepage property must be set when ZkHomepageConfiguration is enabled");
		}

		this.homepage = configuredHomepage;
		log.info(ZkConstants.LogMessages.HOMEPAGE_CONFIGURATION, homepage);
	}

	/**
	 * Handles requests to the root path "/" and returns the configured homepage view name.
	 *
	 * @return the homepage view name (will be resolved by the ZUL view resolver)
	 */
	@GetMapping(ZkConstants.Uris.ROOT_PATH)
	public String home() {
		return homepage;
	}
}
