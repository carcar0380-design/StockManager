package com.stockmanager.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.math.BigDecimal;

// Indicamos que Producto es una entidad de la base de datos.
@Entity

// Relacionamos la clase con la tabla products de MySQL.
@Table(name = "products")
public class Producto {

    // ID único generado automáticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Relacionamos los atributos con las columnas de MySQL.
    @Column(name = "name")
    private String nombre;

    @Column(name = "category")
    private String categoria;

    // Guardamos el precio con dos decimales.
    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "stock")
    private int existencias;

    // Constructor vacío requerido por JPA.
    public Producto() {
    }

    // Constructor para crear un producto con sus datos.
    public Producto(int id, String nombre, String categoria,BigDecimal precio, int existencias) {

        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.existencias = existencias;
    }

    // Obtenemos el ID del producto.
    public int getId() {
        return id;
    }

    // Obtenemos el nombre del producto.
    public String getNombre() {
        return nombre;
    }

    // Obtenemos la categoría del producto.
    public String getCategoria() {
        return categoria;
    }

    // Obtenemos el precio del producto.
    public BigDecimal getPrecio() {
        return precio;
    }

    // Obtenemos las existencias del producto.
    public int getExistencias() {
        return existencias;
    }

    // Mostramos la información del producto por consola.
    public void mostrarInformacion() {
        System.out.println(nombre + " | " + precio + "€ | Existencias: " + existencias);
    }

    // Añadimos unidades al stock.
    public void reponerExistencias(int cantidad) {
        existencias += cantidad;
    }

    // Descontamos unidades al realizar una venta.
    public void vender(int cantidad) {

        // Comprobamos que haya suficientes unidades.
        if (cantidad > 0 && cantidad <= existencias) {

            existencias -= cantidad;

        } else {

            System.out.println("Venta no permitida");
        }
    }
}