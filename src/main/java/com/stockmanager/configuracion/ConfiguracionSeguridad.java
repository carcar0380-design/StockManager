
package com.stockmanager.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;

// Indicamos que esta clase contiene configuraciones de Spring.
@Configuration
public class ConfiguracionSeguridad {

    // Creamos el codificador para proteger las contraseñas.
    @Bean
    public BCryptPasswordEncoder codificarContraseña() {
        return new BCryptPasswordEncoder();
    }

    // Registramos el gestor de autenticación.
    @Bean
    public AuthenticationManager gestorAutenticacion(
            AuthenticationConfiguration configuracion) throws Exception {

        return configuracion.getAuthenticationManager();
    }

    // Configuramos las reglas de seguridad de nuestra aplicación.
    @Bean
    public SecurityFilterChain filtroSeguridad(HttpSecurity http) throws Exception {

        return http

                // Desactivamos CSRF para esta API REST.
                .csrf(csrf -> csrf.disable())

                // Configuramos la aplicación para no guardar sesiones.
                .sessionManagement(sesion -> sesion
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Indicamos qué rutas son públicas y cuáles están protegidas.
                .authorizeHttpRequests(autorizaciones -> autorizaciones

                        // Permitimos registrar usuarios sin iniciar sesión.
                        .requestMatchers("/api/usuarios/registro").permitAll()

                        // El resto de rutas necesitan autenticación.
                        .anyRequest().authenticated()
                )

                // Activamos la autenticación mediante HTTP Basic.
                .httpBasic(Customizer.withDefaults())

                // Construimos la configuración.
                .build();
    }
}
