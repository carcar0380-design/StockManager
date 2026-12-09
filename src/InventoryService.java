import java.util.List;
import java.util.ArrayList;

public class InventoryService {

    public static Product findProductById(List<Product> products, int id) {

        for (Product product : products) { // Recorremos la lista recibida.

            if (product.getId() == id) { // Comparamos el ID actual con el solicitado.

                return product; // Devolvemos el objeto y terminamos el método.
            }
        }

        return null; // Devolvemos null si no encontramos ningún producto.
    }

    // Recibimos la lista y devolvemos su valor económico total.
    public static double calculateTotalInventoryValue(List<Product> products) {
        double totalValue = 0.0;
        // Inicializamos el acumulador a cero.

        for (Product product : products) { // Recorremos todos los productos del inventario.
            totalValue += product.getPrice() * product.getStock(); // Multiplicamos el precio por el stock y acumulamos.
        }

        return totalValue; // Devolvemos el valor total del inventario.
    }

    public static List<Product> filteredProducts(List<Product> products, String category, int maxStocks) { 
        List<Product> filterProducts = new ArrayList<>(); // Creamos una nueva lista para almacenar los productos
                                                          // filtrados.

        for (Product product : products) { // Comprobamos la categoría y el límite de stock.
            if (product.getCategory() != null && product.getCategory().equalsIgnoreCase(category)
                    && product.getStock() < maxStocks) {
                filterProducts.add(product); // Añadimos el producto a la nueva lista.
            }
        }
        return filterProducts; // Devolvemos la lista de productos filtrados.
    }

    public static Product findMostExpensiveProduct(List<Product> products) {
        Product mostExpensive = null; // Inicializamos la variable sin ningún producto seleccionado.

        for (Product product : products) { // Recorremos todos los productos.
            if (mostExpensive == null || product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product; // Guardamos la referencia al producto más caro.
            }
        }
        return mostExpensive; // Devolvemos el producto más caro encontrado.
    }

    public static void restockProduct(List<Product> products, int id, int quantity) {
        Product foundProduct = findProductById(products, id); // Buscamos el producto por su ID.
        if(foundProduct !=null) {
            foundProduct.restock(quantity); // Reponemos el stock del producto encontrado.
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    public static void sellProduct(List<Product> products, int id , int quantity) {
        Product foundProduct = findProductById(products, id); // Buscamos el producto por su ID.
        if(foundProduct !=null) {
            foundProduct.sell(quantity); // Vendemos la cantidad solicitada.
        } else {
            System.out.println("Producto no encontrado");
        }   
        }

        public static boolean removeProduct(List<Product> products, int id ) {
            Product productToRemove = findProductById(products, id); // Buscamos el producto por su ID.
            if(productToRemove !=null) { // Comprobamos que el producto existe.
                products.remove(productToRemove); // Eliminamos el producto de la lista.
                return true;
            }
            return false; // Devolvemos false si no encontramos el producto.
        }
    }
