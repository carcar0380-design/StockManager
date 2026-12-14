import com.stockmanager.modelo.Producto;
import com.stockmanager.servicio.ServicioInventario;

import java.util.List;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // Obtenemos los productos almacenados en MySQL.
        List<Producto> productos = ServicioInventario.obtenerProductos();

        // Mostramos todos los productos del inventario.
        System.out.println("INVENTARIO ACTUAL:");

        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }


        // STOCK-001 Y STOCK-002: FILTRAR PRODUCTOS.

        System.out.println("\nPRODUCTOS FILTRADOS:");

        // Obtenemos los productos que cumplen las condiciones.
        List<Producto> productosFiltrados =
                ServicioInventario.filtrarProductos(productos, "Technology", 5);

        // Recorremos la lista de productos filtrados.
        for (Producto producto : productosFiltrados) {
            producto.mostrarInformacion();
        }


        // STOCK-003: VALOR TOTAL DEL INVENTARIO.

        // Calculamos el valor total utilizando BigDecimal.
        BigDecimal valorTotal =
                ServicioInventario.calcularValorTotalInventario(productos);

        System.out.println("\nValor total: " + valorTotal + "€");


        // STOCK-004: BUSCAR EL PRODUCTO MÁS CARO.

        System.out.println("\nPRODUCTO MÁS CARO:");

        Producto productoMasCaro =
                ServicioInventario.buscarProductoMasCaro(productos);

        // Comprobamos que hemos encontrado un producto.
        if (productoMasCaro != null) {
            productoMasCaro.mostrarInformacion();
        }


        // STOCK-009: BUSCAR PRODUCTO POR ID EN MYSQL.

        System.out.println("\nPRODUCTO BUSCADO POR ID:");

        Producto productoEncontrado =
                ServicioInventario.obtenerProductoPorId(3);

        // Comprobamos si el producto existe.
        if (productoEncontrado != null) {

            productoEncontrado.mostrarInformacion();

        } else {

            System.out.println("Producto no encontrado en la base de datos");
        }


        // STOCK-010: INSERTAR UN NUEVO PRODUCTO EN MYSQL.

        /*
        // Creamos un producto utilizando BigDecimal.
        Producto nuevoProducto = new Producto(
                0, "Monitor", "Technology", new BigDecimal("150.00"), 10);

        // Guardamos el nuevo producto en MySQL.
        boolean productoGuardado =
                ServicioInventario.guardarProducto(nuevoProducto);

        if (productoGuardado) {

            System.out.println("Producto guardado correctamente");

        } else {

            System.out.println("Error al guardar el producto");
        }
        */


        // STOCK-011: REPONER EXISTENCIAS EN MYSQL.

        /*
        // Añadimos 20 unidades al producto con ID 3.
        boolean productoRepuestoDB =
                ServicioInventario.reponerExistencias(3, 20);

        if (productoRepuestoDB) {

            System.out.println("Existencias actualizadas correctamente");

        } else {

            System.out.println("No se han podido actualizar las existencias");
        }
        */


        // STOCK-012: VENDER PRODUCTOS EN MYSQL.

        /*
        // Vendemos 5 unidades del producto con ID 3.
        boolean productoVendidoBD =
                ServicioInventario.venderProducto(3, 5);

        if (productoVendidoBD) {

            System.out.println("Venta realizada correctamente");

        } else {

            System.out.println("No se ha podido realizar la venta");
        }
        */


        // STOCK-013: ELIMINAR PRODUCTOS EN MYSQL.

        /*
        // Eliminamos el producto con ID 7.
        boolean productoEliminadoBD =
                ServicioInventario.eliminarProducto(7);

        if (productoEliminadoBD) {

            System.out.println("Producto eliminado correctamente");

        } else {

            System.out.println("No se ha podido eliminar el producto");
        }
        */
    }
}