import com.stockmanager.modelo.Producto;
import com.stockmanager.servicio.ServicioInventario;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Creamos una lista para almacenar objetos Producto.
        List<Producto> productos = ServicioInventario.obtenerProductos();

        // Mensaje para la visualizacion de todo el inventario.
        System.out.println("INVENTARIO ACTUAL:");

        // Iniciamos un bucle for para mostrar todos los inventarios
        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }
/* 
        // STOCK-001 Y STOCK-002: FILTRAR PRODUCTOS.

        // Obtenemos los productos que cumplen las condiciones.
        List<Producto> productosFiltrados = ServicioInventario.filtrarProductos(productos, "Technology", 5);

        // Recorremos la lista de productos filtrados.
        for (Producto producto : productosFiltrados) {

            // Mostramos la información de cada producto.
            producto.mostrarInformacion();
        }

        // STOCK-003: VALOR TOTAL DEL INVENTARIO.

        // Calculamos el valor total del inventario.
        double valorTotal = ServicioInventario.calcularValorTotalInventario(productos);

        System.out.println("Valor total: " + valorTotal + "€");

        // STOCK-004: BUSCAR EL PRODUCTO MÁS CARO.

        // Buscamos el producto más caro del inventario.
        Producto productoMasCaro = ServicioInventario.buscarProductoMasCaro(productos);

        // Comprobamos que hemos encontrado un producto.
        if (productoMasCaro != null) {
            productoMasCaro.mostrarInformacion();
        }

        // STOCK-009: BUSCAR PRODUCTO POR ID EN LA BASE DE DATOS.

        // Buscamos un producto mediante su ID en MySQL.
        Producto productoEncontrado = ServicioInventario.obtenerProductoPorId(3);

        // Comprobamos si el producto existe.
        if (productoEncontrado != null) {

            productoEncontrado.mostrarInformacion();

        } else {

            System.out.println("Producto no encontrado en la base de datos");

        }

        
         * // STOCK-010: INSERTAR UN NUEVO PRODUCTO EN MYSQL.
         * 
         * // Creamos el nuevo producto.
         * Producto nuevoProducto = new Producto(0, "Monitor", "Technology", 150.00,
         * 10);
         * 
         * // Guardamos el nuevo producto en la base de datos.
         * boolean productoGuardado = ServicioInventario.guardarProducto(nuevoProducto);
         * 
         * if(productoGuardado) {
         * System.out.println("Producto guardado correctamente en la base de datos");
         * } else {
         * System.out.println("Error al guardar el producto en la base de datos");
         * }
         */

        // STOCK-011: REPONER EXISTENCIAS EN MYSQL.

        // Añadimos 20 unidades al producto con ID 6.
        /*
         * boolean productoRepuestoDB = ServicioInventario.reponerExistencias(3, 20);
         * 
         * // Comprobamos si la reposición se ha realizado correctamente.
         * if (productoRepuestoDB) {
         * System.out.println("Existencias actualizadas correctamente");
         * } else {
         * System.out.println("No se han podido actualizar las existencias");
         * }
         */

        /*
         * // STOCK-012: VENDER PRODUCTOS EN MYSQL.
         * 
         * // Vendemos 5 unidades del producto con ID 6.
         * boolean productoVendidoBD = ServicioInventario.venderProducto(3, 5);
         * 
         * // Comprobamos si la venta se ha realizado correctamente.
         * if (productoVendidoBD) {
         * System.out.println("Venta realizada correctamente");
         * } else {
         * System.out.println("No se ha podido realizar la venta");
         * }
         

        // STOCK-013: ELIMINAR PRODUCTOS EN MYSQL.

        // Eliminamos el producto con ID 7.
        boolean productoEliminadoBD = ServicioInventario.eliminarProducto(7);

        if (productoEliminadoBD) {
            System.out.println("Producto eliminado correctamente");
        } else {
            System.out.println("No se ha podido eliminar el producto");
        } */
    }
}