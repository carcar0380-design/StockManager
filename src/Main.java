import java.util.ArrayList; // Importamos la implementación ArrayList.
import java.util.List; // Importamos la interfaz List.
import java.sql.Connection;
import java.sql.SQLException;

public class Main { // Clase principal del programa.

    public static void main(String[] args) { // Punto de entrada del programa.

        // Creamos una lista para almacenar objetos Product.
        List<Product> products = new ArrayList<>();

        // Creamos y añadimos productos al inventario.
        products.add(new Product(1, "Laptop", "Technology", 800, 10));
        products.add(new Product(2, "Mouse", "Technology", 20, 25));
        products.add(new Product(3, "Keyboard", "Technology", 50, 3));
        products.add(new Product(4, "Chair", "Furniture", 120, 2));
        products.add(new Product(5, "Table", "Furniture", 200, 8));

        // ==========================================
        // STOCK-001 Y STOCK-002: FILTRAR PRODUCTOS
        // ==========================================

        // Recorremos todos los productos de la lista.
        List<Product> result = InventoryService.filteredProducts(products, "Technology", 5); // Obtenemos los productos
                                                                                             // que cumplen las
                                                                                             // condiciones.
        for (Product product : result) { // Recorremos la lista de productos filtrados.
            product.showInfo(); // Mostramos la información de cada producto.
        }

        // ==========================================
        // STOCK-003: VALOR TOTAL DEL INVENTARIO
        // ==========================================

        double totalValue = InventoryService.calculateTotalInventoryValue(products);
        {
            System.out.println("Valor total: " + totalValue + "€");
        }

        // ==========================================
        // STOCK-004: BUSCAR EL PRODUCTO MÁS CARO
        // ==========================================
        Product mostExpensiveProduct = InventoryService.findMostExpensiveProduct(products); // Buscamos el producto más
                                                                                            // caro del inventario.
        if (mostExpensiveProduct != null) { // Comprobamos que hemos encontrado un producto.
            mostExpensiveProduct.showInfo(); // Mostramos la información del producto más caro.
        }

        // ==========================================
        // STOCK-005: REPONER MERCANCÍA
        // ==========================================

        // Reponemos 20 unidades de Keyboard.
        InventoryService.restockProduct(products, 3, 20);
        // Recuperamos el producto actualizado mediante su ID.
        Product restockProduct = InventoryService.findProductById(products, 3);
        // Comprobamos que el producto existe.
        if (restockProduct != null) {
            // Mostramos la información del producto actualizado.
            restockProduct.showInfo();
        }

        // ==========================================
        // STOCK-006: VENDER MERCANCÍA
        // ==========================================
        InventoryService.sellProduct(products, 3, 5); // Vendemos 5 unidades de Keyboard mediante el método de la clase
                                                      // InventoryService.
        Product soldProduct = InventoryService.findProductById(products, 3); // Recuperamos el producto actualizado
                                                                             // mediante su ID.
        if (soldProduct != null) { // Comprobamos que el producto existe.
            soldProduct.showInfo(); // Mostramos el stock actualizado.
        }

        // Reponemos 20 unidades de Keyboard.
        InventoryService.restockProduct(products, 3, 20);
        // Recuperamos el producto actualizado mediante su ID.
        Product restockProducts = InventoryService.findProductById(products, 3);
        // Comprobamos que el producto existe.
        if (restockProducts != null) {
            // Mostramos la información del producto actualizado.
            restockProducts.showInfo();

            // ==========================================
            // STOCK-007: BUSCAR PRODUCTO POR ID
            // ==========================================

            // Llamamos al método de búsqueda y guardamos el objeto devuelto.
            Product foundProduct = InventoryService.findProductById(products, 3);

            // Mostramos el producto encontrado.
            if (foundProduct != null) { // Comprobamos que el producto existe
                foundProduct.showInfo(); // Mostramos la información del producto encontrado.
            } else {
                System.out.println("Producto no encontrado"); // Informamos al usuario de que el producto no existe.
            }

            boolean productRemoved = InventoryService.removeProduct(products, 4); // Intentamos eliminar el producto con
                                                                                  // ID 4.
            if (productRemoved) { // Comprobamos si el producto fue eliminado correctamente.
                System.out.println("Producto eliminado correctamente"); // Informamos al usuario de que el producto fue
                                                                        // eliminado.
            } else {
                System.out.println("Producto no encontrado"); // Informamos al usuario de que el producto no existe.
            }

            System.out.println("INVENTARIO ACTUALIZADO:");

            for (Product product : products) { // Recorremos la lista de productos actualizada.
                product.showInfo(); // Mostramos la información de cada producto.
            }
        }

        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("Conexión a la base de datos establecida correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }

    }
}