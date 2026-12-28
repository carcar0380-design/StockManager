package com.stockmanager.repositorio;

import com.stockmanager.modelo.Producto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

// Repositorio para trabajar con los productos de la base de datos.
public interface RepositorioProductoJpa
        extends JpaRepository<Producto, Integer> {

    // Añadimos unidades al stock de un producto.
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Producto p SET p.existencias = p.existencias + :cantidad WHERE p.id = :id")
    int reponerExistencias(@Param("id") int id,
                          @Param("cantidad") int cantidad);

    // Descontamos unidades si hay existencias suficientes.
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Producto p SET p.existencias = p.existencias - :cantidad WHERE p.id = :id AND p.existencias >= :cantidad")
    int vender(@Param("id") int id,
               @Param("cantidad") int cantidad);

    // Actualizamos los datos de un producto existente.
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE Producto p
            SET p.nombre = :nombre,
                p.categoria = :categoria,
                p.precio = :precio,
                p.existencias = :existencias
            WHERE p.id = :id
            """)
    int actualizarProducto(
            @Param("id") int id,
            @Param("nombre") String nombre,
            @Param("categoria") String categoria,
            @Param("precio") BigDecimal precio,
            @Param("existencias") int existencias);

    // Eliminamos un producto mediante su ID.
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM Producto p WHERE p.id = :id")
    int eliminarProducto(@Param("id") int id);
}
