package com.stockmanager.modelo;

public class Producto {

    // Atributos privados del producto.
    private int id;
    private String nombre;
    private String categoria;
    private double precio;
    private int existencias;

    // Constructor del producto.
    public Producto(int id, String nombre, String categoria,
            double precio, int existencias) {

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
    public double getPrecio() {
        return precio;
    }

    // Obtenemos las existencias del producto.
    public int getExistencias() {
        return existencias;
    }

    // Mostramos la información del producto.
    public void mostrarInformacion() {
        System.out.println(nombre + " | " + precio + "€ | Existencias: " + existencias);
    }

    // Reponemos las existencias del producto.
    public void reponerExistencias(int cantidad) {
        existencias += cantidad;
    }

    // Vendemos una determinada cantidad del producto.
    public void vender(int cantidad) {

        // Comprobamos que la cantidad sea válida y haya suficientes existencias.
        if (cantidad > 0 && cantidad <= existencias) {

            // Restamos la cantidad vendida.
            existencias -= cantidad;

        } else {

            System.out.println("Venta no permitida");
        }
    }
}