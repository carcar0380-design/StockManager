// Comprobamos la conexión con JavaScript.
console.log("StockManager conectado correctamente");

// Localizamos el cuerpo de la tabla mediante su ID.
const tablaProductos = document.getElementById("tablaProductos");

// Función para obtener los productos de MySQL.
async function cargarProductos() {

    // Realizamos una petición GET a nuestra API REST.
    const respuesta = await fetch("/api/productos");

    // Convertimos el JSON en datos de JavaScript.
    const productos = await respuesta.json();

    // Limpiamos la tabla para evitar filas duplicadas.
    tablaProductos.textContent = "";

    // Recorremos todos los productos.
    for (const producto of productos) {

        // Mostramos el nombre del producto en la consola.
        console.log(producto.nombre);

        // Creamos la fila del producto.
        const fila = document.createElement("tr");

        // Creamos la celda del ID.
        const celdaId = document.createElement("td");
        celdaId.textContent = producto.id;

        // Creamos la celda del nombre.
        const celdaNombre = document.createElement("td");
        celdaNombre.textContent = producto.nombre;

        // Creamos la celda de la categoría.
        const celdaCategoria = document.createElement("td");
        celdaCategoria.textContent = producto.categoria;

        // Creamos la celda del precio.
        const celdaPrecio = document.createElement("td");
        celdaPrecio.textContent = producto.precio + " €";

        // Creamos la celda de las existencias.
        const celdaExistencias = document.createElement("td");
        celdaExistencias.textContent = producto.existencias;

        // Creamos la celda que contendrá los botones.
        const celdaAcciones = document.createElement("td");


        // BOTÓN EDITAR

        const botonEditar = document.createElement("button");
        botonEditar.type = "button";
        botonEditar.textContent = "Editar";
        botonEditar.className = "editar";


        // BOTÓN REPONER

        const botonReponer = document.createElement("button");
        botonReponer.type = "button";
        botonReponer.textContent = "Reponer";
        botonReponer.className = "reponer";


        // BOTÓN VENDER

        const botonVender = document.createElement("button");
        botonVender.type = "button";
        botonVender.textContent = "Vender";
        botonVender.className = "vender";


        // BOTÓN ELIMINAR

        const botonEliminar = document.createElement("button");
        botonEliminar.type = "button";
        botonEliminar.textContent = "Eliminar";
        botonEliminar.className = "eliminar";


        // Añadimos los botones a la celda de acciones.
        celdaAcciones.appendChild(botonEditar);
        celdaAcciones.appendChild(botonReponer);
        celdaAcciones.appendChild(botonVender);
        celdaAcciones.appendChild(botonEliminar);

        // Añadimos todas las celdas a la fila.
        fila.appendChild(celdaId);
        fila.appendChild(celdaNombre);
        fila.appendChild(celdaCategoria);
        fila.appendChild(celdaPrecio);
        fila.appendChild(celdaExistencias);
        fila.appendChild(celdaAcciones);

        // Añadimos la fila al cuerpo de la tabla.
        tablaProductos.appendChild(fila);
    }
}

// Ejecutamos la función.
cargarProductos();