
package com.digitalcapital.campaign.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .authorizeHttpRequests(auth -> auth

                // Anyone with a valid token can view campaigns
            		.requestMatchers(HttpMethod.GET, "/api/campaigns/**")
            		.hasAnyRole("BACKER", "USER", "ADMIN")
                // Only administrators can create campaigns
                .requestMatchers(HttpMethod.POST, "/api/campaigns/**")
                .hasRole("ADMIN")

                // Only administrators can update campaigns
                .requestMatchers(HttpMethod.PUT, "/api/campaigns/*/add-amount")
                .hasAnyRole("USER", "ADMIN")

                .requestMatchers(HttpMethod.PUT, "/api/campaigns/**")
                .hasRole("ADMIN")
                
                // Only administrators can delete campaigns
                .requestMatchers(HttpMethod.DELETE, "/api/campaigns/**")
                .hasRole("ADMIN")

                .anyRequest().authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
