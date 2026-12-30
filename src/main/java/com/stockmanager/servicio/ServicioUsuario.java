package com.stockmanager.servicio;

import org.springframework.stereotype.Service;

import com.stockmanager.modelo.Usuario;
import com.stockmanager.repositorio.RepositorioUsuario;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// Indicamos que esta clase contiene la lógica del inventario.
@Service
public class ServicioUsuario {

    // Declaramos el repositorio para acceder a los Usuarios.
    private final RepositorioUsuario repositorioUsuario;
    private final BCryptPasswordEncoder codificadorContraseñas;

    // Inyectamos el repositorio y el codificador de contraseñas mediante el constructor.
     public ServicioUsuario(RepositorioUsuario repositorioUsuario,BCryptPasswordEncoder codificadorContraseñas) {
        this.repositorioUsuario = repositorioUsuario;
        this.codificadorContraseñas = codificadorContraseñas;
    }

    // Buscamos el correo electrónico en la base de datos y comprobamos si existe un usuario con ese correo.
   // Devuelve true si lo encuentra y false si no existe.
   public boolean existeCorreo(String correoElectronico){
    return repositorioUsuario.findByCorreoElectronico(correoElectronico).isPresent();
   }

   // Si el correo electrónico ya está registrado, lanzamos una excepción para impedir que se cree otro usuario con el mismo correo.
   public void registroUsuario(Usuario usuario){
    if (existeCorreo(usuario.getCorreoElectronico())) {
        throw new IllegalArgumentException("El correo electronico ya esta registrado");
    }

    // Codificamos la contraseña con BCrypt.
    String contraseñaCodificada = codificadorContraseñas.encode(usuario.getContraseña());

    // Sustituimos la contraseña original por la codificada.
    usuario.setContraseña(contraseñaCodificada);

    usuario.setRol("USER");
    // Guardamos el nuevo usuario en la base de datos.
    repositorioUsuario.save(usuario);
   }

    
}
