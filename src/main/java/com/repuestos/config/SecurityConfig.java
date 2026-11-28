package com.repuestos.config;

import com.repuestos.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/** Configura acceso sin sesión, autenticación JWT y orígenes permitidos para Angular. */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Value("${app.cors.allowed-origins}")
    private String allowedOrigins;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // El inicio de sesión, registro y endpoint temporal de conexión no necesitan token.
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/test/conexion").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/productos/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/categorias/**").permitAll()
                // La compatibilidad con vehículos es información pública del catálogo (solo lectura).
                .requestMatchers(HttpMethod.GET, "/api/producto-compatibilidades/**", "/api/modelo-vehiculos/**",
                        "/api/marca-vehiculos/**").permitAll()
                .requestMatchers("/api/proformas/**").authenticated()
                // Solo administración puede crear cuentas de trabajador o modificar roles y empleados.
                .requestMatchers("/api/usuarios/**", "/api/roles/**", "/api/empleados/**")
                    .hasRole("ADMINISTRADOR")
                // Los procesos de inventario y caja requieren una cuenta de trabajador o administrador.
                .requestMatchers("/api/proveedores/**", "/api/orden-compras/**", "/api/detalle-orden-compras/**",
                        "/api/comprobante-pagos/**", "/api/metodo-pagos/**", "/api/tipo-comprobantes/**",
                        "/api/estado-orden-compras/**", "/api/estado-proformas/**", "/api/marca-repuestos/**",
                        "/api/marca-vehiculos/**", "/api/modelo-vehiculos/**", "/api/producto-compatibilidades/**")
                    .hasAnyRole("TRABAJADOR", "ADMINISTRADOR")
                .requestMatchers(HttpMethod.POST, "/api/productos/**").hasAnyRole("TRABAJADOR", "ADMINISTRADOR")
                .requestMatchers(HttpMethod.PUT, "/api/productos/**").hasAnyRole("TRABAJADOR", "ADMINISTRADOR")
                .requestMatchers(HttpMethod.DELETE, "/api/productos/**").hasAnyRole("TRABAJADOR", "ADMINISTRADOR")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(allowedOrigins));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt guarda hashes salados; el sistema no almacena contraseñas en texto plano.
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
