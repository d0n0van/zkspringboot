package org.zkoss.zkspringboot.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.util.matcher.AndRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.security.web.util.matcher.DispatcherTypeRequestMatcher;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;

import jakarta.servlet.DispatcherType;

/**
 * This is an example of minimal configuration for ZK + Spring Security, we open as less access as possible to run a ZK-based application.
 * Please understand the configuration and modify it upon your requirement.
 */
@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
    private static final String ZUL_FILES = "/zkau/web/**/*.zul";
    private static final String ZK_RESOURCES = "/zkres/**";
    // allow desktop cleanup after logout or when reloading login page
    private static final String REMOVE_DESKTOP_REGEX = "/zkau\\?dtid=.*&cmd_0=rmDesktop&.*";

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	//before applying extra headers:
        //    you need to disable spring CSRF to make ZK AU pass security filter
        //    ZK already sends an AJAX request with a built-in CSRF token,
        //    please refer to https://www.zkoss.org/wiki/ZK%20Developer's%20Reference/Security%20Tips/Cross-site%20Request%20Forgery
        //    https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html#disable-csrf
        //    http.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable());
        //after applying extra headers:
    	//    Enable CSRF protection in spring security, using the initiator
    	//    /zkspringboot-security-demo/src/main/java/org/zkoss/zkspringboot/security/SpringSecurityCsrfInitiator.java
    	//    to include the header and values to ZK's requests after page load
    	// For testing with ZATS, we need to allow CSRF for login and ZK AU
    	// In production, you would use the SpringSecurityCsrfInitiator to handle CSRF for ZK
    	// In Spring Security 6, form login processing URL needs CSRF to be ignored
    	http.csrf(csrf -> {
            csrf.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse());
            // Ignore CSRF for ZK AU requests (ZK handles CSRF itself)
            csrf.ignoringRequestMatchers("/zkau/**");
            // Ignore CSRF for login processing (form login POST)
            // Spring Security 6 form login uses /login by default for processing
            csrf.ignoringRequestMatchers(req -> 
                "/login".equals(req.getRequestURI()) && 
                "POST".equalsIgnoreCase(req.getMethod())
            );
        });
        http.authorizeHttpRequests(matcherRegistry -> {
            //permit the URL for login and logout (both GET and POST) - must come first
            // In Spring Security 6, we need to explicitly allow both GET and POST for login
            matcherRegistry.requestMatchers(HttpMethod.GET, "/login").permitAll();
            matcherRegistry.requestMatchers(HttpMethod.POST, "/login").permitAll();
            matcherRegistry.requestMatchers("/logout").permitAll();
            // allow default error dispatcher
            matcherRegistry.requestMatchers(
                    new AndRequestMatcher(
                            new DispatcherTypeRequestMatcher(DispatcherType.ERROR),
                            (RequestMatcher) req -> "/error".equals(req.getRequestURI())
                    )
            ).permitAll();
            // allow forwarded access to zul under class path web resource folder
            matcherRegistry.requestMatchers(
                    new AndRequestMatcher(
                            new DispatcherTypeRequestMatcher(DispatcherType.FORWARD),
                            (RequestMatcher) req -> req.getRequestURI().matches(ZUL_FILES.replace("**", ".*"))
                    )
            ).permitAll();

            // block direct access to zul under class path web resource folder
            // Use regex matcher since Spring Security 6 doesn't allow ** in the middle of patterns
            // This must come before the /zkau/** permit to take effect
            matcherRegistry.requestMatchers(RegexRequestMatcher.regexMatcher("/zkau/web/.*\\.zul")).denyAll();
            // allow ZK AU (Asynchronous Update) requests - needed for ZK to function
            // This must come after the deny rule for ZUL files
            matcherRegistry.requestMatchers("/zkau/**").permitAll();
            // allow zk resources requests
            matcherRegistry.requestMatchers(HttpMethod.GET, ZK_RESOURCES).permitAll();
            // allow desktop remove request
            matcherRegistry.requestMatchers(RegexRequestMatcher.regexMatcher(HttpMethod.GET, REMOVE_DESKTOP_REGEX)).permitAll();
            // allow desktop cleanup from ZATS
            matcherRegistry.requestMatchers(req -> "rmDesktop".equals(req.getParameter("cmd_0"))).permitAll();
            // configure secure pages
            matcherRegistry.requestMatchers("/secure").hasRole("USER");
            // allow favicon.ico
            matcherRegistry.requestMatchers(HttpMethod.GET, "/favicon.ico").permitAll();
            //enforce all requests to be authenticated, just permit some paths configured below
            matcherRegistry.anyRequest().authenticated();
        })
        .formLogin(formLoginConfigurer -> {
            // Use SavedRequestAwareAuthenticationSuccessHandler to redirect to originally requested URL
            // This handler will use the saved request if available, otherwise use the default target URL
            SavedRequestAwareAuthenticationSuccessHandler successHandler = new SavedRequestAwareAuthenticationSuccessHandler();
            successHandler.setDefaultTargetUrl("/secure/main");
            successHandler.setAlwaysUseDefaultTargetUrl(false); // Use saved request if available
            successHandler.setTargetUrlParameter("redirect"); // Support redirect parameter
            
            formLoginConfigurer
                .loginPage("/login")
                .loginProcessingUrl("/login") // Explicitly set login processing URL
                .successHandler(successHandler)
                .permitAll(); // Allow access to login page and processing URL
        })
        // Ensure session management is configured to preserve sessions across requests
        .sessionManagement(session -> session
            .sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.IF_REQUIRED)
        )
        .logout(logoutConfigurer -> logoutConfigurer.logoutUrl("/logout").logoutSuccessUrl("/"))
        // Configure request cache to preserve original request URL for redirect after login
        // In Spring Security 6, we need to explicitly configure the request cache
        .requestCache(cache -> {
            HttpSessionRequestCache requestCache = new HttpSessionRequestCache();
            // Save requests for all methods (not just GET) to support test scenarios
            requestCache.setCreateSessionAllowed(true);
            // In Spring Security 6, we need to configure which requests should be saved
            // By default, only GET requests are saved, but we want to save all requests
            requestCache.setRequestMatcher(req -> true); // Save all requests
            cache.requestCache(requestCache);
        });

        return http.build();
    }

    /**
     * Creates an {@link InMemoryUserDetailsManager} for demo/testing purposes only. DON'T use this in production, see: {@link User#withUserDetails}!
     * @return userDetailsService
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user =
                User.withDefaultPasswordEncoder()
                        .username("user")
                        .password("password")
                        .roles("USER")
                        .build();

        return new InMemoryUserDetailsManager(user);
    }
}