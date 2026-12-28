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

    // Inyectamos el servicio para utilizar sus métodos.
    public ControladorProducto(ServicioInventario servicioInventario) {
        this.servicioInventario = servicioInventario;
    }

    // GET: obtener todos los productos.
    @GetMapping
    public List<Producto> obtenerProductos() {

        return servicioInventario.obtenerProductos();
    }

    // GET: buscar un producto por su ID.
    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable("id") int id) {

        return buscarProductoExistente(id);
    }

    // POST: crear y guardar un producto.
    @PostMapping
    public ResponseEntity<Producto> guardarProducto(
            @Valid @RequestBody DatosProducto datos) {

        // Creamos el producto con los datos recibidos.
        Producto producto = new Producto(
                0,
                datos.nombre(),
                datos.categoria(),
                datos.precio(),
                datos.existencias());

        // Guardamos el producto mediante el servicio.
        Producto productoGuardado =
                servicioInventario.guardarProducto(producto);

        // Devolvemos el producto creado con su dirección.
        return ResponseEntity
                .created(URI.create("/api/productos/" + productoGuardado.getId()))
                .body(productoGuardado);
    }

    // PUT: actualizar los datos de un producto.
    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable("id") int id,
            @Valid @RequestBody DatosProducto datos) {

        // Creamos el producto con los nuevos datos.
        Producto producto = new Producto(
                id,
                datos.nombre(),
                datos.categoria(),
                datos.precio(),
                datos.existencias());

        // Enviamos el producto al servicio para actualizarlo.
        Producto productoActualizado =
                servicioInventario.actualizarProducto(id, producto);

        // Comprobamos si el producto existe.
        if (productoActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return productoActualizado;
    }

    // PATCH: añadir unidades al stock de un producto.
    @PatchMapping("/{id}/reponer")
    public ResponseEntity<Void> reponerExistencias(
            @PathVariable("id") int id,
            @RequestParam("cantidad") int cantidad) {

        // Comprobamos que la cantidad sea válida.
        validarCantidad(cantidad);

        boolean productoRepuesto =
                servicioInventario.reponerExistencias(id, cantidad);

        // Comprobamos si se ha podido reponer el producto.
        if (!productoRepuesto) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return ResponseEntity.noContent().build();
    }

    // PATCH: descontar unidades del stock al vender.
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

    // DELETE: eliminar un producto por su ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable("id") int id) {

        boolean productoEliminado =
                servicioInventario.eliminarProducto(id);

        // Comprobamos si se ha podido eliminar.
        if (!productoEliminado) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }

        return ResponseEntity.noContent().build();
    }

    // GET: filtrar productos por categoría y existencias.
    @GetMapping("/filtrar")
    public List<Producto> filtrarProductos(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxExistencias") int maxExistencias) {

        // Evitamos que el límite de existencias sea negativo.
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

        // Calculamos el valor de todos los productos.
        BigDecimal valorTotal =
                servicioInventario.calcularValorTotalInventario(productos);

        return Map.of("valorTotal", valorTotal);
    }

    // GET: buscar el producto con el precio más alto.
    @GetMapping("/mas-caro")
    public Producto obtenerProductoMasCaro() {

        List<Producto> productos =
                servicioInventario.obtenerProductos();

        Producto producto =
                servicioInventario.buscarProductoMasCaro(productos);

        // Comprobamos si hay productos en el inventario.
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

    // Método auxiliar para comprobar que la cantidad sea válida.
    private void validarCantidad(int cantidad) {

        if (cantidad <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La cantidad debe ser mayor que cero");
        }
    }
}
