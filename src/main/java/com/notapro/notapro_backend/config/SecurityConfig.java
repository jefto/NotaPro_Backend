package com.notapro.notapro_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration de sécurité Spring Security
 *
 * ⚠️ ATTENTION : Configuration temporaire pour la démo !
 * Cette configuration désactive CSRF et autorise toutes les routes.
 * NE PAS UTILISER EN PRODUCTION !
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configure la chaîne de filtres de sécurité
     *
     * Actions :
     * 1. Désactive CSRF (pour autoriser POST/PATCH/DELETE sans token)
     * 2. Autorise toutes les requêtes sans authentification
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Désactiver CSRF (Cross-Site Request Forgery)
                // Nécessaire pour les requêtes POST/PATCH/DELETE depuis Postman ou un frontend
                .csrf(AbstractHttpConfigurer::disable)

                // Configurer les autorisations
                .authorizeHttpRequests(auth -> auth
                        // Autoriser toutes les routes sans authentification
                        .requestMatchers("/**").permitAll()
                        // Toute autre requête est aussi autorisée
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}

