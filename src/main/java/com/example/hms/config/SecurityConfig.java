package com.example.hms.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disables CSRF (this is the key for POST)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // allows GET, POST, PUT, DELETE, PATCH
                )
                .formLogin(form -> form.disable()) // disables login form
                .httpBasic(basic -> basic.disable()); // disables basic auth

        return http.build();
    }
}
