import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    public static List<Product> findAll() {

        // Creamos una lista vacía de productos.
        List<Product> products = new ArrayList<>();

        // Establecemos la conexión con MySQL.
        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM products";

            // Preparamos y ejecutamos la consulta.
            try (PreparedStatement statement = connection.prepareStatement(sql);
                    ResultSet resultSet = statement.executeQuery()) {

                // Recorremos los resultados.
                while (resultSet.next()) {

                    // Obtenemos los atributos del producto.
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    String category = resultSet.getString("category");
                    double price = resultSet.getDouble("price");
                    int stock = resultSet.getInt("stock");

                    // Creamos un objeto Product.
                    Product productFromDB = new Product(id, name, category, price, stock);

                    // Añadimos el producto a nuestra lista.
                    products.add(productFromDB);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al trabajar con la base de datos: " + e.getMessage());
        }

        // Devolvemos la lista de productos.
        return products;
    }
}
