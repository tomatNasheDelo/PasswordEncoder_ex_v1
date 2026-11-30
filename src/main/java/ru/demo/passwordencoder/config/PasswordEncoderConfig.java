package ru.demo.passwordencoder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncoderConfig {
    @Bean
    PasswordEncoder passwordEncoder() {
        // BCrypt ге��ерирует случайную соль для каждого encode() и хранит её вместе с хэшем.
        // Поэтому одинаковые пароли обычно дают разные строки; matches() извлекает соль из хэша.
        return new BCryptPasswordEncoder(10);
    }
}
