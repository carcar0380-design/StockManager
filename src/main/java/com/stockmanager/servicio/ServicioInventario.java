package com.stockmanager.servicio;

import com.stockmanager.modelo.Producto;
import com.stockmanager.repositorio.RepositorioProductoJpa;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;

@Service
public class ServicioInventario {

    // Declaramos nuestro repositorio.
    private final RepositorioProductoJpa repositorioProducto;

    // Inyección de dependencias mediante el constructor.
    public ServicioInventario(RepositorioProductoJpa repositorioProducto) {
        this.repositorioProducto = repositorioProducto;
    }

    // Obtenemos todos los productos.
    public List<Producto> obtenerProductos() {

        return repositorioProducto.findAll();
    }

    // Buscamos un producto mediante su ID.
    public Producto obtenerProductoPorId(int id) {

        return repositorioProducto.findById(id).orElse(null);
    }

    // Guardamos un producto.
    public Producto guardarProducto(Producto producto) {

        return repositorioProducto.save(producto);
    }

    // Actualizamos un producto existente.
    @Transactional
    public Producto actualizarProducto(int id, Producto producto) {

        int filasAfectadas = repositorioProducto.actualizarProducto(
                id,
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getExistencias());

        if (filasAfectadas == 0) {
            return null;
        }

        return obtenerProductoPorId(id);
    }

    // Reponemos las existencias de un producto.
    public boolean reponerExistencias(int id, int cantidad) {

        if (cantidad <= 0) {
            return false;
        }

        int filasAfectadas =
                repositorioProducto.reponerExistencias(id, cantidad);

        return filasAfectadas > 0;
    }

    // Vendemos una cantidad de un producto.
    public boolean venderProducto(int id, int cantidad) {

        if (cantidad <= 0) {
            return false;
        }

        int filasAfectadas =
                repositorioProducto.vender(id, cantidad);

        return filasAfectadas > 0;
    }

    // Eliminamos un producto.
    public boolean eliminarProducto(int id) {

        return repositorioProducto.eliminarProducto(id) > 0;
    }

    // Calculamos el valor económico total del inventario.
    public BigDecimal calcularValorTotalInventario(List<Producto> productos) {

        BigDecimal valorTotal = BigDecimal.ZERO;

        for (Producto producto : productos) {

            BigDecimal valorProducto = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(producto.getExistencias()));

            valorTotal = valorTotal.add(valorProducto);
        }

        return valorTotal;
    }

    // Filtramos productos por categoría y existencias.
    public List<Producto> filtrarProductos(
            List<Producto> productos, String categoria, int maxExistencias) {

        List<Producto> productosFiltrados = new ArrayList<>();

        for (Producto producto : productos) {

            if (producto.getCategoria() != null
                    && producto.getCategoria().equalsIgnoreCase(categoria)
                    && producto.getExistencias() < maxExistencias) {

                productosFiltrados.add(producto);
            }
        }

        return productosFiltrados;
    }

    // Buscamos el producto más caro del inventario.
    public Producto buscarProductoMasCaro(List<Producto> productos) {

        Producto productoMasCaro = null;

        for (Producto producto : productos) {

            if (productoMasCaro == null
                    || producto.getPrecio()
                    .compareTo(productoMasCaro.getPrecio()) > 0) {

                productoMasCaro = producto;
            }
        }

        return productoMasCaro;
    }
}