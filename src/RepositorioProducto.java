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

        // Connection: conexión con la base de datos.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion()) {

            String consulta = "SELECT * FROM products";

            // PreparedStatement: sentencia SQL preparada.
            // ResultSet: conjunto de resultados de la consulta.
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
                        id, nombre, categoria, precio, existencias
                    );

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

        // Consulta SQL para buscar un producto por su ID.
        String consulta = "SELECT * FROM products WHERE id = ?";

        // Establecemos la conexión y preparamos la consulta.
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

            // Asignamos el ID recibido al primer parámetro.
            sentencia.setInt(1, id);

            // Ejecutamos la consulta y obtenemos los resultados.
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
                        id, nombre, categoria, precio, existencias
                    );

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

        // Preparamos la consulta SQL para insertar un producto.
        String consulta = "INSERT INTO products (name, category, price, stock) VALUES (?, ?, ?, ?)";

        // Establecemos la conexión y preparamos la consulta SQL.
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

            // Informamos del error si ocurre una excepción.
            System.out.println("Error al insertar el producto: " 
                + error.getMessage());

            return false;
        }
    }

        // Método para reponer las existencias de un producto en MySQL.
        public static boolean reponerExistencias(int id, int cantidad) {

            if(cantidad <= 0) {
                System.out.println("La cantidad a reponer debe ser mayor que cero.");
                return false;
            }

            // Consulta SQL para actualizar las existencias de un producto.
            String consulta = "UPDATE products SET stock = stock + ? WHERE id = ?";

            // Establecemos la conexión y preparamos la consulta SQL.
            try (Connection conexion = ConexionBaseDatos.obtenerConexion();
                 PreparedStatement sentencia = conexion.prepareStatement(consulta)) {

                // Asignamos los valores de cantidad y id a la consulta.
                sentencia.setInt(1, cantidad);
                sentencia.setInt(2, id);

                // Ejecutamos la consulta y obtenemos las filas afectadas.
                int filasAfectadas = sentencia.executeUpdate();
                return filasAfectadas > 0;

                // Devolvemos true si se han actualizado las existencias.
            } catch (SQLException error) {
                System.out.println("Error al reponer existencias: " + error.getMessage());
                return false;
            }
        }
    }
