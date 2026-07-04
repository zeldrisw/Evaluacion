package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> {})
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth

                        // Rutas públicas
                        .requestMatchers("/api/auth/**", "/", "/index.html", "/*.html").permitAll()

                        // DELETE — solo ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/api/medicos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/pacientes/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/perfiles/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/consultas/**").hasRole("ADMIN")

                        // GET — ADMIN y USER
                        .requestMatchers(HttpMethod.GET, "/api/medicos/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/pacientes/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/perfiles/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/consultas/**").hasAnyRole("ADMIN", "USER")

                        // POST y PUT — solo ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/medicos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,  "/api/medicos/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/pacientes/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,  "/api/pacientes/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/perfiles/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,  "/api/perfiles/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/consultas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,  "/api/consultas/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .httpBasic(basic -> basic
                        .authenticationEntryPoint((request, response, ex) -> {
                            response.setContentType("application/json");
                            response.setStatus(401);
                            response.getWriter().write(
                                    "{\"error\": \"No autenticado. Debes enviar usuario y contrasena.\"}");
                        })
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setContentType("application/json");
                            response.setStatus(403);
                            response.getWriter().write(
                                    "{\"error\": \"Acceso denegado. No tienes permisos para esta accion.\"}");
                        })
                );
        return http.build();
    }
}