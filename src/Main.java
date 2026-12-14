import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Creamos una lista para almacenar objetos Producto.
        List<Producto> productos = new ArrayList<>();

        // Creamos y añadimos productos al inventario.
        productos.add(new Producto(1, "Laptop", "Technology", 800, 10));
        productos.add(new Producto(2, "Mouse", "Technology", 20, 25));
        productos.add(new Producto(3, "Keyboard", "Technology", 50, 3));
        productos.add(new Producto(4, "Chair", "Furniture", 120, 2));
        productos.add(new Producto(5, "Table", "Furniture", 200, 8));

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

        // STOCK-005: REPONER MERCANCÍA.

        // Reponemos 20 unidades de Keyboard.
        ServicioInventario.reponerProducto(productos, 3, 20);

        // Recuperamos el producto actualizado mediante su ID.
        Producto productoRepuesto = ServicioInventario.buscarProductoPorId(productos, 3);

        // Comprobamos que el producto existe.
        if (productoRepuesto != null) {
            productoRepuesto.mostrarInformacion();
        }

        // STOCK-006: VENDER MERCANCÍA.

        // Vendemos 5 unidades de Keyboard.
        ServicioInventario.venderProducto(productos, 3, 5);

        // Recuperamos el producto actualizado.
        Producto productoVendido = ServicioInventario.buscarProductoPorId(productos, 3);

        // Comprobamos que el producto existe.
        if (productoVendido != null) {
            productoVendido.mostrarInformacion();
        }

        // Reponemos otras 20 unidades de Keyboard.
        ServicioInventario.reponerProducto(productos, 3, 20);

        // Recuperamos nuevamente el producto actualizado.
        Producto productoActualizado = ServicioInventario.buscarProductoPorId(productos, 3);

        if (productoActualizado != null) {
            productoActualizado.mostrarInformacion();
        }

        // STOCK-007: ELIMINAR PRODUCTO DEL INVENTARIO.

        // Intentamos eliminar el producto con ID 4.
        boolean productoEliminado = ServicioInventario.eliminarProducto(productos, 4);

        // Comprobamos si el producto fue eliminado.
        if (productoEliminado) {

            System.out.println("Producto eliminado correctamente");

        } else {

            System.out.println("Producto no encontrado");

        }

        System.out.println("INVENTARIO ACTUALIZADO:");

        // Recorremos el inventario actualizado.
        for (Producto producto : productos) {

            producto.mostrarInformacion();
        }

        // STOCK-008: OBTENER PRODUCTOS DE LA BASE DE DATOS.

        // Obtenemos todos los productos almacenados en MySQL.
        List<Producto> productosBD = RepositorioProducto.buscarTodos();

        // Recorremos los productos obtenidos de MySQL.
        for (Producto producto : productosBD) {

            producto.mostrarInformacion();
        }

        // STOCK-009: BUSCAR PRODUCTO POR ID EN LA BASE DE DATOS.

        // Buscamos un producto mediante su ID en MySQL.
        Producto productoEncontrado = RepositorioProducto.buscarPorId(99);

        // Comprobamos si el producto existe.
        if (productoEncontrado != null) {

            productoEncontrado.mostrarInformacion();

        } else {

            System.out.println("Producto no encontrado en la base de datos");

        }

        /*
         * // STOCK-010: INSERTAR UN NUEVO PRODUCTO EN MYSQL.
         * 
         * // Creamos el nuevo producto.
         * Producto nuevoProducto = new Producto(0, "Monitor", "Tecnologia", 150.00,
         * 10);
         * 
         * // Guardamos el nuevo producto en la base de datos.
         * boolean productoGuardado = RepositorioProducto.guardar(nuevoProducto);
         * 
         * if(productoGuardado) {
         * System.out.println("Producto guardado correctamente en la base de datos");
         * } else {
         * System.out.println("Error al guardar el producto en la base de datos");
         * }
         */

        /*
         * // STOCK-011: REPONER EXISTENCIAS EN MYSQL.
         * 
         * // Añadimos 20 unidades al producto con ID 6.
         * boolean productoRepuestoDB = RepositorioProducto.reponerExistencias(6, 20);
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
         * boolean productoVendidoBD = RepositorioProducto.vender(6, 5);
         * boolean productoVendidoBD = RepositorioProducto.vender(6, 5);
         * 
         * // Comprobamos si la venta se ha realizado correctamente.
         * if (productoVendidoBD) {
         * System.out.println("Venta realizada correctamente");
         * } else {
         * System.out.println("No se ha podido realizar la venta");
         * }
         */

        // STOCK-013: ELIMINAR PRODUCTOS EN MYSQL.

        // Eliminamos el producto con ID 6.
        boolean productoEliminadoBD = RepositorioProducto.eliminarPorId(6);

        if (productoEliminadoBD) {
            System.out.println("Producto eliminado correctamente");
        } else {
            System.out.println("No se ha podido eliminar el producto");
        }
    }
}