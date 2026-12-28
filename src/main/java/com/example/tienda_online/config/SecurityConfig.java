package com.example.tienda_online.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // 1. Rutas públicas (Anónimo + todos los roles)
                .requestMatchers("/", "/login", "/registro", "/acceso-denegado", "/css/**", "/js/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/products", "/categories", "/brands", "/tags").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/**").permitAll()

                // 2. Administración de usuarios: solo ADMIN
                .requestMatchers("/admin/**").hasRole("ADMIN")

                // 3. Eliminar en catálogo: solo ADMIN
                .requestMatchers(HttpMethod.POST,
                        "/products/eliminar/**",
                        "/categories/eliminar/**",
                        "/brands/eliminar/**",
                        "/tags/eliminar/**"
                ).hasRole("ADMIN")

                // 4. Crear y editar en catálogo: GESTOR y ADMIN
                .requestMatchers(
                        "/products/nuevo", "/products/editar/**", "/products/guardar",
                        "/categories/nuevo", "/categories/editar/**", "/categories/guardar",
                        "/brands/nuevo", "/brands/editar/**", "/brands/guardar",
                        "/tags/nuevo", "/tags/editar/**", "/tags/guardar"
                ).hasAnyRole("GESTOR", "ADMIN")

                // 5. Hacer pedidos y ver mis pedidos: solo CLIENTE
                .requestMatchers("/pedidos/nuevo", "/pedidos/guardar", "/pedidos/mis").hasRole("CLIENTE")

                // 6. Detalle y cancelación de pedido: CLIENTE (solo suyos, comprobado en controller), GESTOR y ADMIN
                .requestMatchers(HttpMethod.GET, "/pedidos/*").hasAnyRole("CLIENTE", "GESTOR", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/pedidos/*/cancelar").hasAnyRole("CLIENTE", "GESTOR", "ADMIN")

                // 7. Todos los pedidos y cambiar estado: GESTOR y ADMIN
                .requestMatchers(HttpMethod.GET, "/pedidos").hasAnyRole("GESTOR", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/pedidos/*/estado").hasAnyRole("GESTOR", "ADMIN")

                // Cualquier otra ruta requiere estar autenticado
                .anyRequest().authenticated()
            )
            // Formulario de login propio
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            // Logout por POST hacia /logout
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            // Página 403 cuando un usuario autenticado no tiene rol suficiente
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/acceso-denegado")
            );

        return http.build();
    }
}