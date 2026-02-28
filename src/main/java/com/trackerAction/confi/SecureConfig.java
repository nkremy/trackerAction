package com.trackerAction.confi;

import java.util.ArrayList;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecureConfig {

    // Voici le bean pour le hachage
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Pour simplifier, on désactive CSRF (pratique de développement)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/register", "/login").permitAll() // ✅ LA LIGNE CLÉ : On autorise /register et /login
                .anyRequest().authenticated() // 🔒 Tout le reste demande une connexion
            );
        
        return http.build();
    }
    
    // ... nous ajouterons la configuration de sécurité ici plus tard ...
}