
package com.stockmanager.servicio;

// Importamos las herramientas necesarias de Spring Security.
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

// Importamos la anotación para registrar esta clase como servicio.
import org.springframework.stereotype.Service;

// Importamos Optional para gestionar resultados que pueden estar vacíos.
import java.util.Optional;

// Importamos la entidad Usuario.
import com.stockmanager.modelo.Usuario;

// Importamos el repositorio para consultar los usuarios en la base de datos.
import com.stockmanager.repositorio.RepositorioUsuario;

// Indicamos a Spring que esta clase es un servicio.
@Service

// Implementamos UserDetailsService para conectar nuestros usuarios con Spring Security.
public class ServicioAutenticacion implements UserDetailsService {

    // Declaramos el repositorio que utilizaremos para buscar usuarios.
    private final RepositorioUsuario repositorioUsuario;

    // Recibimos el repositorio mediante inyección de dependencias.
    public ServicioAutenticacion(RepositorioUsuario repositorioUsuario) {
        this.repositorioUsuario = repositorioUsuario;
    }

    // Indicamos que estamos implementando un método de UserDetailsService.
    @Override

    // Buscamos al usuario por su correo electrónico.
    public UserDetails loadUserByUsername(String correoElectronico)
            throws UsernameNotFoundException {

        // Buscamos el usuario en la base de datos.
        Optional<Usuario> usuarioEncontrado =
                repositorioUsuario.findByCorreoElectronico(correoElectronico);

        // Recuperamos el usuario o lanzamos una excepción si no existe.
        Usuario usuario = usuarioEncontrado.orElseThrow(
                () -> new UsernameNotFoundException("Usuario no encontrado")
        );

        // Convertimos nuestro usuario al formato que necesita Spring Security.
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreoElectronico())
                .password(usuario.getContraseña())
                .roles(usuario.getRol())
                .build();
    }
}
