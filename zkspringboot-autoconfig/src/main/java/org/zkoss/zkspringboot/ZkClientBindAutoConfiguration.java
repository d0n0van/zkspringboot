package org.zkoss.zkspringboot;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.zkoss.clientbind.BinderPropertiesRenderer;
import org.zkoss.lang.Library;
import org.zkoss.zk.ui.WebApps;

/**
 * Auto-configuration class for ZK Client Bind (Client MVVM) features.
 * <p>
 * This configuration is only active when ZK Client Bind classes are present in the classpath.
 * It configures:
 * <ul>
 *   <li>BinderPropertiesRenderer listener (if enabled)</li>
 *   <li>Global client MVVM support (if enabled)</li>
 * </ul>
 * </p>
 *
 * @author ZK Spring Boot Team
 * @since 3.2.3
 */
@Configuration
@EnableConfigurationProperties({ ZkProperties.class })
@ConditionalOnClass(org.zkoss.clientbind.Version.class)
@Slf4j
public class ZkClientBindAutoConfiguration {

	private final ZkProperties zkProperties;

	/**
	 * Constructs a new {@code ZkClientBindAutoConfiguration} with the specified properties.
	 *
	 * @param zkProperties the ZK configuration properties (must not be null)
	 * @throws ZkConfigurationException if zkProperties is null
	 */
	public ZkClientBindAutoConfiguration(ZkProperties zkProperties) {
		if (zkProperties == null) {
			throw new ZkConfigurationException("ZkProperties cannot be null");
		}
		this.zkProperties = zkProperties;
	}

	/**
	 * Configures the BinderPropertiesRenderer listener if client MVVM listener is enabled.
	 * <p>
	 * This method adds BinderPropertiesRenderer as a listener to the ZK WebApp configuration
	 * to enable client-side MVVM support.
	 * </p>
	 *
	 * @throws ZkInitializationException if the listener cannot be added
	 */
	protected void binderPropertiesRenderer() {
		if (!zkProperties.isClientMvvmListenerEnabled()) {
			log.debug("Client MVVM listener is disabled, skipping BinderPropertiesRenderer configuration");
			return;
		}

		try {
			WebApps.getCurrent().getConfiguration().addListener(BinderPropertiesRenderer.class);
			log.info(ZkConstants.LogMessages.CLIENT_MVVM_LISTENER_ADDED, ZkConstants.ClassNames.BINDER_PROPERTIES_RENDERER);
		} catch (Exception e) {
			String message = String.format(ZkConstants.LogMessages.ERROR_CLIENT_MVVM_LISTENER_FAILED,
					ZkConstants.ClassNames.BINDER_PROPERTIES_RENDERER);
			log.error(message, e);
			throw new ZkInitializationException(message, e);
		}
	}

	/**
	 * Enables client MVVM globally if the global enable flag is set.
	 * <p>
	 * This method sets the default composer class to ClientBindComposer for the entire application,
	 * enabling client MVVM on all pages.
	 * </p>
	 */
	protected void globallyEnabled() {
		if (zkProperties.isClientMvvmGloballyEnabled()) {
			Library.setProperty(ZkConstants.LibraryProperties.DEFAULT_COMPOSER_CLASS,
					ZkConstants.ClassNames.CLIENT_BIND_COMPOSER);
			log.info(ZkConstants.LogMessages.CLIENT_MVVM_GLOBALLY_ENABLED);
		} else {
			log.debug("Client MVVM globally enabled is disabled");
		}
	}

	/**
	 * Configures client MVVM features after bean initialization.
	 * <p>
	 * This method is called after all dependencies are injected and the bean is fully initialized.
	 * </p>
	 */
	@PostConstruct
	public void configure() {
		log.debug("Configuring ZK Client Bind features");
		binderPropertiesRenderer();
		globallyEnabled();
	}
}
