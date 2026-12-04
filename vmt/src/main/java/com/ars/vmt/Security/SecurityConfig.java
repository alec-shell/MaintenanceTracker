/**
 * 11/30/2026   Class created.
 */

package com.ars.vmt.Security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final Logger logger =  LoggerFactory.getLogger(SecurityConfig.class);

    @Bean
    public SecurityFilterChain springSecurityFilterChain(HttpSecurity http, CookieFilter cookieFilter) throws Exception {
        logger.debug("SecurityConfig.springSecurityFilterChain");

        return http
                .addFilter(cookieFilter)
                .build();
    }

}
