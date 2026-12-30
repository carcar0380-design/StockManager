package com.stockmanager.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;
import com.stockmanager.modelo.Usuario;
import java.util.List;
import java.util.Optional;


// Repositorio para trabajar con los productos de la base de datos.
public interface RepositorioUsuario extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByCorreoElectronico(String correoElectronico);
}
