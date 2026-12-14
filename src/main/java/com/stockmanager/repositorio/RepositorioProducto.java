package com.stockmanager.repositorio;

import com.stockmanager.modelo.Producto;
import com.stockmanager.configuracion.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioProducto {

    // Método para obtener todos los productos de MySQL.
    public static List<Producto> buscarTodos() {

        // Creamos una lista vacía de productos.
        List<Producto> productos = new ArrayList<>();

        // Establecemos la conexión con MySQL.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion()) {

            String consulta = "SELECT * FROM products";

            // Preparamos la consulta y obtenemos los resultados.
            try (PreparedStatement sentencia = conexion.prepareStatement(consulta);
                 ResultSet resultados = sentencia.executeQuery()) {

                // Recorremos los resultados de la consulta.
                while (resultados.next()) {

                    // Obtenemos los atributos del producto.
                    int id = resultados.getInt("id");
                    String nombre = resultados.getString("name");
                    String categoria = resultados.getString("category");
                    double precio = resultados.getDouble("price");
                    int existencias = resultados.getInt("stock");

                    // Creamos un objeto Producto.
                    Producto productoBD = new Producto(
                            id, nombre, categoria, precio, existencias);

                    // Añadimos el producto a nuestra lista.
                    productos.add(productoBD);
                }
            }

        } catch (SQLException error) {
            System.out.println("Error al trabajar con la base de datos: "
                    + error.getMessage());
        }

        // Devolvemos la lista de productos.
        return productos;
    }


    // Método para buscar un producto por su ID.
    public static Producto buscarPorId(int id) {

        // Preparamos la consulta SQL.
        String consulta = "SELECT * FROM products WHERE id = ?";

        // Establecemos la conexión y preparamos la consulta.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

            // Asignamos el ID recibido al primer parámetro.
            sentencia.setInt(1, id);

            // Ejecutamos la consulta.
            try (ResultSet resultados = sentencia.executeQuery()) {

                // Comprobamos si existe el producto.
                if (resultados.next()) {

                    // Recuperamos los atributos del producto.
                    String nombre = resultados.getString("name");
                    String categoria = resultados.getString("category");
                    double precio = resultados.getDouble("price");
                    int existencias = resultados.getInt("stock");

                    // Creamos el objeto Producto.
                    Producto producto = new Producto(
                            id, nombre, categoria, precio, existencias);

                    // Devolvemos el producto encontrado.
                    return producto;
                }
            }

        } catch (SQLException error) {
            System.out.println("Error al trabajar con la base de datos: "
                    + error.getMessage());
        }

        // Devolvemos null si no encontramos el producto
        // o si falla la consulta.
        return null;
    }


    // Método para insertar un nuevo producto en MySQL.
    public static boolean guardar(Producto producto) {

        // Preparamos la consulta SQL.
        String consulta = "INSERT INTO products (name, category, price, stock) VALUES (?, ?, ?, ?)";

        // Establecemos la conexión y preparamos la consulta.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

            // Asignamos los valores del objeto Producto.
            sentencia.setString(1, producto.getNombre());
            sentencia.setString(2, producto.getCategoria());
            sentencia.setDouble(3, producto.getPrecio());
            sentencia.setInt(4, producto.getExistencias());

            // Ejecutamos la consulta y obtenemos las filas afectadas.
            int filasAfectadas = sentencia.executeUpdate();

            // Devolvemos true si se ha insertado el producto.
            return filasAfectadas > 0;

        } catch (SQLException error) {
            System.out.println("Error al insertar el producto: "
                    + error.getMessage());

            return false;
        }
    }


    // Método para reponer las existencias de un producto.
    public static boolean reponerExistencias(int id, int cantidad) {

        // Validamos la cantidad solicitada.
        if (cantidad <= 0) {
            System.out.println("La cantidad a reponer debe ser mayor que cero.");
            return false;
        }

        // Preparamos la consulta SQL.
        String consulta = "UPDATE products SET stock = stock + ? WHERE id = ?";

        // Establecemos la conexión y preparamos la consulta.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

            // Asignamos los parámetros.
            sentencia.setInt(1, cantidad);
            sentencia.setInt(2, id);

            // Ejecutamos la consulta.
            int filasAfectadas = sentencia.executeUpdate();

            // Devolvemos true si se han actualizado las existencias.
            return filasAfectadas > 0;

        } catch (SQLException error) {
            System.out.println("Error al reponer existencias: "
                    + error.getMessage());

            return false;
        }
    }


    // Método para vender productos en MySQL.
    public static boolean vender(int id, int cantidad) {

        // Validamos la cantidad solicitada.
        if (cantidad <= 0) {
            System.out.println("La cantidad a vender debe ser mayor que cero.");
            return false;
        }

        // Preparamos la consulta y comprobamos las existencias.
        String consulta = "UPDATE products SET stock = stock - ? WHERE id = ? AND stock >= ?";

        // Establecemos la conexión y preparamos la sentencia.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

            // Asignamos los parámetros a la sentencia.
            sentencia.setInt(1, cantidad);
            sentencia.setInt(2, id);
            sentencia.setInt(3, cantidad);

            // Ejecutamos la consulta y obtenemos las filas afectadas.
            int filasAfectadas = sentencia.executeUpdate();

            // Devolvemos true si se ha realizado la venta.
            return filasAfectadas > 0;

        } catch (SQLException error) {
            System.out.println("Error al vender productos: "
                    + error.getMessage());

            return false;
        }

    }
        // Método para eliminar un producto de MySQL.
        public static boolean eliminarPorId(int id) {

            // Preparamos la consulta SQL.
            String consulta = "DELETE FROM products WHERE id = ?";

             // Establecemos la conexión y preparamos la sentencia.
            try (Connection conexion = ConexionBaseDatos.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

                    // Asignamos el ID del producto.
                    sentencia.setInt(1, id);

                    // Ejecutamos la eliminación.
                    int filasAfectadas = sentencia.executeUpdate();

                    // Devolvemos true si se ha eliminado el producto.
                    return filasAfectadas > 0;

                } catch (SQLException error) {
                    // Informamos si ocurre algún error.
                    System.out.println("Error al eliminar el producto: " + error.getMessage());
                    return false;
                }
    }
}
