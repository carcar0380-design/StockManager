package com.stockmanager.repositorio;

import com.stockmanager.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para gestionar los productos mediante JPA.
public interface RepositorioProductoJpa // interface define un contrato de métodos
        extends JpaRepository<Producto, Integer> { // extends permite heredar los métodos de otra interfaz y JPA proporciona operaciones de persistencia.

}