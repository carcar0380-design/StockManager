import java.util.List;
import java.util.ArrayList;

public class ServicioInventario {

    // Método para buscar un producto por su ID.
    public static Producto buscarProductoPorId(List<Producto> productos, int id) {

        // Recorremos la lista de productos.
        for (Producto producto : productos) {

            // Comparamos el ID del producto con el solicitado.
            if (producto.getId() == id) {

                // Devolvemos el producto encontrado.
                return producto;
            }
        }

        // Devolvemos null si no encontramos el producto.
        return null;
    }


    // Método para calcular el valor económico total del inventario.
    public static double calcularValorTotalInventario(List<Producto> productos) {

        // Inicializamos el acumulador a cero.
        double valorTotal = 0.0;

        // Recorremos todos los productos del inventario.
        for (Producto producto : productos) {

            // Multiplicamos el precio por las existencias y acumulamos.
            valorTotal += producto.getPrecio() * producto.getExistencias();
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

            // Comprobamos si es el primer producto o si tiene un precio mayor.
            if (productoMasCaro == null
                    || producto.getPrecio() > productoMasCaro.getPrecio()) {

                // Guardamos el producto más caro encontrado.
                productoMasCaro = producto;
            }
        }

        // Devolvemos el producto más caro.
        return productoMasCaro;
    }


    // Método para reponer las existencias de un producto.
    public static void reponerProducto(
            List<Producto> productos, int id, int cantidad) {

        // Buscamos el producto mediante su ID.
        Producto productoEncontrado = buscarProductoPorId(productos, id);

        // Comprobamos si el producto existe.
        if (productoEncontrado != null) {

            // Reponemos la cantidad solicitada.
            productoEncontrado.reponerExistencias(cantidad);

        } else {

            System.out.println("Producto no encontrado");
        }
    }


    // Método para vender un producto.
    public static void venderProducto(
            List<Producto> productos, int id, int cantidad) {

        // Buscamos el producto mediante su ID.
        Producto productoEncontrado = buscarProductoPorId(productos, id);

        // Comprobamos si el producto existe.
        if (productoEncontrado != null) {

            // Vendemos la cantidad solicitada.
            productoEncontrado.vender(cantidad);

        } else {

            System.out.println("Producto no encontrado");
        }
    }


    // Método para eliminar un producto del inventario.
    public static boolean eliminarProducto(List<Producto> productos, int id) {

        // Buscamos el producto mediante su ID.
        Producto productoAEliminar = buscarProductoPorId(productos, id);

        // Comprobamos si el producto existe.
        if (productoAEliminar != null) {

            // Eliminamos el producto de la lista.
            productos.remove(productoAEliminar);

            // Confirmamos que el producto ha sido eliminado.
            return true;
        }

        // Devolvemos false si no encontramos el producto.
        return false;
    }
}