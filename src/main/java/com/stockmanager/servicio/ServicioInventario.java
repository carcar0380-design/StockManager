package com.stockmanager.servicio;

import com.stockmanager.modelo.Producto;
import com.stockmanager.repositorio.RepositorioProducto;

import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;

public class ServicioInventario {

    // Método para calcular el valor económico total del inventario.
    public static BigDecimal calcularValorTotalInventario(List<Producto> productos) {

        // Inicializamos el acumulador a cero.
        BigDecimal valorTotal = BigDecimal.ZERO;

        // Recorremos todos los productos del inventario.
        for (Producto producto : productos) {

            // Multiplicamos el precio por las existencias.
            BigDecimal valorProducto = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(producto.getExistencias()));

            // Sumamos el valor del producto al total del inventario.
            valorTotal = valorTotal.add(valorProducto);
        }

        // Devolvemos el valor total del inventario.
        return valorTotal;
    }


    // Método para filtrar productos por categoría y existencias.
    public static List<Producto> filtrarProductos(
            List<Producto> productos, String categoria, int maxExistencias) {

        // Creamos una lista para almacenar los productos filtrados.
        List<Producto> productosFiltrados = new ArrayList<>();

        // Recorremos todos los productos.
        for (Producto producto : productos) {

            // Comprobamos la categoría y el límite de existencias.
            if (producto.getCategoria() != null
                    && producto.getCategoria().equalsIgnoreCase(categoria)
                    && producto.getExistencias() < maxExistencias) {

                // Añadimos el producto a la lista de productos filtrados.
                productosFiltrados.add(producto);
            }
        }

        // Devolvemos la lista de productos filtrados.
        return productosFiltrados;
    }


    // Método para buscar el producto más caro del inventario.
    public static Producto buscarProductoMasCaro(List<Producto> productos) {

        // Inicializamos la variable sin ningún producto seleccionado.
        Producto productoMasCaro = null;

        // Recorremos todos los productos.
        for (Producto producto : productos) {

            // Comprobamos si es el primer producto o tiene un precio mayor.
            if (productoMasCaro == null
                    || producto.getPrecio()
                    .compareTo(productoMasCaro.getPrecio()) > 0) {

                // Guardamos el producto más caro encontrado.
                productoMasCaro = producto;
            }
        }

        // Devolvemos el producto más caro.
        return productoMasCaro;
    }


    // Método para obtener todos los productos de MySQL.
    public static List<Producto> obtenerProductos() {

        return RepositorioProducto.buscarTodos();
    }


    // Método para buscar un producto por su ID.
    public static Producto obtenerProductoPorId(int id) {

        return RepositorioProducto.buscarPorId(id);
    }


    // Método para guardar un nuevo producto.
    public static boolean guardarProducto(Producto producto) {

        return RepositorioProducto.guardar(producto);
    }


    // Método para reponer las existencias de un producto.
    public static boolean reponerExistencias(int id, int cantidad) {

        return RepositorioProducto.reponerExistencias(id, cantidad);
    }


    // Método para vender una cantidad de un producto.
    public static boolean venderProducto(int id, int cantidad) {

        return RepositorioProducto.vender(id, cantidad);
    }


    // Método para eliminar un producto.
    public static boolean eliminarProducto(int id) {

        return RepositorioProducto.eliminarPorId(id);
    }
}