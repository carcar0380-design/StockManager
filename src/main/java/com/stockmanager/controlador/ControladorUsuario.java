
package com.stockmanager.controlador;

// Importamos las herramientas necesarias para recibir peticiones HTTP.
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.stockmanager.modelo.Usuario;
import com.stockmanager.servicio.ServicioUsuario;

// Indicamos que esta clase será un controlador REST.
@RestController

// Establecemos la ruta principal para trabajar con usuarios.
@RequestMapping("/api/usuarios")
public class ControladorUsuario {

    // Declaramos el servicio que se encargará de registrar usuarios.
    private final ServicioUsuario servicioUsuario;

    // Recibimos el servicio para poder utilizar sus métodos.
    public ControladorUsuario(ServicioUsuario servicioUsuario) {
        this.servicioUsuario = servicioUsuario;
    }

    // Recibimos una petición POST para registrar un usuario.
    @PostMapping("/registro")
    public void registroUsuario(@RequestBody Usuario usuario) {

        // Enviamos el usuario al servicio para que lo guarde.
        servicioUsuario.registroUsuario(usuario);
    }
}
