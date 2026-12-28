package com.stockmanager.servicio;

import com.stockmanager.modelo.Producto;
import com.stockmanager.repositorio.RepositorioProductoJpa;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Indicamos que esta clase contiene la lógica del inventario.
@Service
public class ServicioInventario {

    // Declaramos el repositorio para acceder a los productos.
    private final RepositorioProductoJpa repositorioProducto;

    // Inyectamos el repositorio mediante el constructor.
    public ServicioInventario(RepositorioProductoJpa repositorioProducto) {
        this.repositorioProducto = repositorioProducto;
    }

    // Obtenemos todos los productos.
    public List<Producto> obtenerProductos() {

        return repositorioProducto.findAll();
    }

    // Buscamos un producto por su ID.
    public Producto obtenerProductoPorId(int id) {

        return repositorioProducto.findById(id).orElse(null);
    }

    // Guardamos un nuevo producto.
    public Producto guardarProducto(Producto producto) {

        return repositorioProducto.save(producto);
    }

    // Actualizamos los datos de un producto.
    @Transactional
    public Producto actualizarProducto(int id, Producto producto) {

        int filasAfectadas = repositorioProducto.actualizarProducto(
                id,
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getExistencias());

        // Comprobamos si se ha actualizado algún producto.
        if (filasAfectadas == 0) {
            return null;
        }

        return obtenerProductoPorId(id);
    }

    // Añadimos unidades al stock de un producto.
    public boolean reponerExistencias(int id, int cantidad) {

        // Comprobamos que la cantidad sea válida.
        if (cantidad <= 0) {
            return false;
        }

        int filasAfectadas =
                repositorioProducto.reponerExistencias(id, cantidad);

        return filasAfectadas > 0;
    }

    // Descontamos unidades del stock al realizar una venta.
    public boolean venderProducto(int id, int cantidad) {

        if (cantidad <= 0) {
            return false;
        }

        int filasAfectadas =
                repositorioProducto.vender(id, cantidad);

        return filasAfectadas > 0;
    }

    // Eliminamos un producto mediante su ID.
    public boolean eliminarProducto(int id) {

        return repositorioProducto.eliminarProducto(id) > 0;
    }

    // Calculamos el valor total de los productos del inventario.
    public BigDecimal calcularValorTotalInventario(List<Producto> productos) {

        BigDecimal valorTotal = BigDecimal.ZERO;

        for (Producto producto : productos) {

            // Multiplicamos el precio por las unidades disponibles.
            BigDecimal valorProducto = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(producto.getExistencias()));

            valorTotal = valorTotal.add(valorProducto);
        }

        return valorTotal;
    }

    // Filtramos productos según su categoría y existencias.
    public List<Producto> filtrarProductos(
            List<Producto> productos, String categoria, int maxExistencias) {

        List<Producto> productosFiltrados = new ArrayList<>();

        for (Producto producto : productos) {

            // Comprobamos si cumple las condiciones del filtro.
            if (producto.getCategoria() != null
                    && producto.getCategoria().equalsIgnoreCase(categoria)
                    && producto.getExistencias() < maxExistencias) {

                productosFiltrados.add(producto);
            }
        }

        return productosFiltrados;
    }

    // Buscamos el producto con el precio más alto.
    public Producto buscarProductoMasCaro(List<Producto> productos) {

        Producto productoMasCaro = null;

        for (Producto producto : productos) {

            // Comparamos los precios para encontrar el más alto.
            if (productoMasCaro == null
                    || producto.getPrecio()
                    .compareTo(productoMasCaro.getPrecio()) > 0) {

                productoMasCaro = producto;
            }
        }

        return productoMasCaro;
    }
}
