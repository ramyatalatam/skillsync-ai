package com.skillsync.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;


import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // Authentication
                        .requestMatchers("/api/auth/**").permitAll()

                        // Company
                        .requestMatchers("/api/company/**").permitAll()

                        // Student
                        .requestMatchers("/api/student/**").permitAll()

                        // Jobs
                        .requestMatchers("/api/jobs/**").permitAll()

                        // Skills
                        .requestMatchers("/api/skills/**").permitAll()

                        // Projects
                        .requestMatchers("/api/projects/**").permitAll()

                        // Resume
                        .requestMatchers("/api/resume/**").permitAll()

                        // Job Applications
                        .requestMatchers("/api/job-applications/**").permitAll()

                        // Saved Jobs
                        .requestMatchers("/api/saved-jobs/**").permitAll()

                        // Dashboard
                        .requestMatchers("/api/dashboard/**").permitAll()

                        // Admin
                        .requestMatchers("/api/admin/**").permitAll()

                        // Swagger
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll()

                        // Any other request
                        .anyRequest().authenticated())

                .httpBasic(httpBasic -> httpBasic.disable());

        http.addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }
}