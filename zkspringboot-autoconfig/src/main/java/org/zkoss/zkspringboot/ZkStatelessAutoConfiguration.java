package org.zkoss.zkspringboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.zkoss.stateless.ui.http.DispatcherRichletFilter;

/**
 * Auto-configuration class for ZK Stateless features.
 * <p>
 * This configuration is only active when ZK Stateless classes are present in the classpath.
 * It configures the DispatcherRichletFilter for stateless richlet dispatching.
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 3.2.3
 */
@Configuration
@EnableConfigurationProperties({ ZkProperties.class })
@ConditionalOnClass(org.zkoss.stateless.Version.class)
@Slf4j
public class ZkStatelessAutoConfiguration {

	private final ZkProperties zkProperties;

	/**
	 * Constructs a new {@code ZkStatelessAutoConfiguration} with the specified properties.
	 *
	 * @param zkProperties the ZK configuration properties (must not be null)
	 * @throws ZkConfigurationException if zkProperties is null
	 */
	public ZkStatelessAutoConfiguration(ZkProperties zkProperties) {
		if (zkProperties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}
		this.zkProperties = zkProperties;
	}

	/**
	 * Creates a filter registration bean for DispatcherRichletFilter (stateless).
	 * <p>
	 * This filter enables stateless richlet dispatching with the specified base packages.
	 * The filter is only registered when both {@code stateless-dispatcher-richlet-filter-mapping}
	 * and {@code stateless-dispatcher-richlet-filter-base} properties are set.
	 * </p>
	 *
	 * @return the filter registration bean, or null if configuration is invalid
	 * @throws ZkConfigurationException if required properties are missing
	 */
	@Bean
	@ConditionalOnProperty(prefix = ZkConstants.Properties.PREFIX, name = ZkConstants.Properties.STATELESS_DISPATCHER_RICHLET_FILTER_MAPPING)
	public FilterRegistrationBean<DispatcherRichletFilter> dispatcherRichletFilter() {
		try {
			return ZkFilterRegistrationFactory.createStatelessDispatcherRichletFilter(zkProperties);
		} catch (ZkConfigurationException e) {
			log.error("Failed to create DispatcherRichletFilter registration", e);
			throw e;
		}
	}
}
