package com.stockmanager.controlador;

import com.stockmanager.modelo.Producto;
import com.stockmanager.servicio.ServicioInventario;
import com.stockmanager.dto.DatosProducto;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.net.URI;

// Indicamos que esta clase es un controlador REST.
@RestController

// Dirección principal de nuestra API.
@RequestMapping("/api/productos")
public class ControladorProducto {

    private final ServicioInventario servicioInventario;

    // Inyectamos nuestro servicio.
    public ControladorProducto(ServicioInventario servicioInventario) {
        this.servicioInventario = servicioInventario;
    }

    // GET: obtener todos los productos.
    @GetMapping
    public List<Producto> obtenerProductos() {

        return servicioInventario.obtenerProductos();
    }

    // GET: buscar un producto por ID.
    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable("id") int id) {

        return buscarProductoExistente(id);
    }

    // POST: crear un nuevo producto.
    @PostMapping
    public ResponseEntity<Producto> guardarProducto(
            @Valid @RequestBody DatosProducto datos) {

        Producto producto = new Producto(
                0,
                datos.nombre(),
                datos.categoria(),
                datos.precio(),
                datos.existencias());

        Producto productoGuardado =
                servicioInventario.guardarProducto(producto);

        return ResponseEntity
                .created(URI.create("/api/productos/" + productoGuardado.getId()))
                .body(productoGuardado);
    }

    // PUT: actualizar un producto existente.
    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable("id") int id,
            @Valid @RequestBody DatosProducto datos) {

        Producto producto = new Producto(
                id,
                datos.nombre(),
                datos.categoria(),
                datos.precio(),
                datos.existencias());

        Producto productoActualizado =
                servicioInventario.actualizarProducto(id, producto);

        if (productoActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return productoActualizado;
    }

    // PATCH: reponer existencias.
    @PatchMapping("/{id}/reponer")
    public ResponseEntity<Void> reponerExistencias(
            @PathVariable("id") int id,
            @RequestParam("cantidad") int cantidad) {

        validarCantidad(cantidad);

        boolean productoRepuesto =
                servicioInventario.reponerExistencias(id, cantidad);

        if (!productoRepuesto) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return ResponseEntity.noContent().build();
    }

    // PATCH: vender productos.
    @PatchMapping("/{id}/vender")
    public ResponseEntity<Void> venderProducto(
            @PathVariable("id") int id,
            @RequestParam("cantidad") int cantidad) {

        validarCantidad(cantidad);

        boolean productoVendido =
                servicioInventario.venderProducto(id, cantidad);

        if (!productoVendido) {

            // Comprobamos si el producto existe.
            buscarProductoExistente(id);

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Existencias insuficientes");
        }

        return ResponseEntity.noContent().build();
    }

    // DELETE: eliminar un producto.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable("id") int id) {

        boolean productoEliminado =
                servicioInventario.eliminarProducto(id);

        if (!productoEliminado) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return ResponseEntity.noContent().build();
    }

    // GET: filtrar productos.
    @GetMapping("/filtrar")
    public List<Producto> filtrarProductos(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxExistencias") int maxExistencias) {

        if (maxExistencias < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Limite de existencias no valido");
        }

        List<Producto> productos =
                servicioInventario.obtenerProductos();

        return servicioInventario.filtrarProductos(
                productos, categoria, maxExistencias);
    }

    // GET: calcular el valor total del inventario.
    @GetMapping("/valor-total")
    public Map<String, BigDecimal> calcularValorTotal() {

        List<Producto> productos =
                servicioInventario.obtenerProductos();

        BigDecimal valorTotal =
                servicioInventario.calcularValorTotalInventario(productos);

        return Map.of("valorTotal", valorTotal);
    }

    // GET: obtener el producto más caro.
    @GetMapping("/mas-caro")
    public Producto obtenerProductoMasCaro() {

        List<Producto> productos =
                servicioInventario.obtenerProductos();

        Producto producto =
                servicioInventario.buscarProductoMasCaro(productos);

        if (producto == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "El inventario esta vacio");
        }

        return producto;
    }

    // Método auxiliar para comprobar que existe un producto.
    private Producto buscarProductoExistente(int id) {

        Producto producto =
                servicioInventario.obtenerProductoPorId(id);

        if (producto == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return producto;
    }

    // Método auxiliar para validar las cantidades.
    private void validarCantidad(int cantidad) {

        if (cantidad <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La cantidad debe ser mayor que cero");
        }
    }
}