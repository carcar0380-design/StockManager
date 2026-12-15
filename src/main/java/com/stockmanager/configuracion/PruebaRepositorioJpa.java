package com.stockmanager.configuracion;

import com.stockmanager.modelo.Producto;
import com.stockmanager.repositorio.RepositorioProductoJpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// Indicamos que Spring debe gestionar esta clase.
@Component
public class PruebaRepositorioJpa implements CommandLineRunner {

    private final RepositorioProductoJpa repositorioProducto;

    // Inyectamos el repositorio mediante el constructor.
    public PruebaRepositorioJpa(RepositorioProductoJpa repositorioProducto) {
        this.repositorioProducto = repositorioProducto;
    }

    // Este método se ejecuta durante el arranque de Spring Boot.
    @Override
    public void run(String... args) {

        // Obtenemos todos los productos mediante JPA.
        List<Producto> productos = repositorioProducto.findAll();

        System.out.println("INVENTARIO MEDIANTE JPA:");

        // Mostramos los productos recuperados.
        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }
    }
}