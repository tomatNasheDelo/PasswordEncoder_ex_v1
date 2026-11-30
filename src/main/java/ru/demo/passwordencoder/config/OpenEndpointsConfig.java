package ru.demo.passwordencoder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class OpenEndpointsConfig {
    @Bean
    SecurityFilterChain openEndpoints(HttpSecurity http) throws Exception {
        // Учебная песочница: намеренно нет аутентификации и авторизации.
        // CSRF отключён, чтобы POST-запросы можно было отправлять из curl.
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
                .build();
    }
}
