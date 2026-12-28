
const tablaProductos = document.getElementById("tablaProductos");
const formularioProducto = document.getElementById("formularioProducto");

// Cargamos los productos desde el backend
async function cargarProductos() {
    try {
        const respuesta = await fetch("/api/productos");

        if (!respuesta.ok) {
            throw new Error("Error al cargar los productos");
        }

        const productos = await respuesta.json();

        // Limpiamos la tabla antes de mostrar los productos
        tablaProductos.textContent = "";

        productos.forEach(producto => {
            const fila = document.createElement("tr");

            // Añadimos los datos del producto a la fila
            const datos = [
                producto.id,
                producto.nombre,
                producto.precio + " €",
                producto.categoria,
                producto.existencias
            ];

            datos.forEach(dato => {
                const celda = document.createElement("td");
                celda.textContent = dato;
                fila.appendChild(celda);
            });

            // Creamos la celda para los botones
            const celdaAcciones = document.createElement("td");

            // Botón para editar un producto
            const botonEditar = document.createElement("button");
            botonEditar.textContent = "Editar";
            botonEditar.classList.add("editar");

            botonEditar.addEventListener("click", async () => {
                const nombre = prompt("Nuevo nombre:", producto.nombre);
                if (nombre === null) return;

                const categoria = prompt("Nueva categoría:", producto.categoria);
                if (categoria === null) return;

                const precioTexto = prompt("Nuevo precio:", producto.precio);
                if (precioTexto === null) return;

                const existenciasTexto = prompt("Nuevas existencias:", producto.existencias);
                if (existenciasTexto === null) return;

                // Comprobamos que los campos no estén vacíos
                if (
                    nombre.trim() === "" ||
                    categoria.trim() === "" ||
                    precioTexto.trim() === "" ||
                    existenciasTexto.trim() === ""
                ) {
                    alert("Todos los campos son obligatorios");
                    return;
                }

                const precio = Number(precioTexto);
                const existencias = Number(existenciasTexto);

                if (
                    !Number.isFinite(precio) ||
                    precio < 0 ||
                    !Number.isInteger(existencias) ||
                    existencias < 0
                ) {
                    alert("Introduce un precio y unas existencias válidas");
                    return;
                }

                // Enviamos los datos modificados al backend
                const productoActualizado = {
                    nombre: nombre.trim(),
                    categoria: categoria.trim(),
                    precio: precio,
                    existencias: existencias
                };

                try {
                    const respuesta = await fetch(`/api/productos/${producto.id}`, {
                        method: "PUT",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify(productoActualizado)
                    });

                    if (!respuesta.ok) {
                        throw new Error("No se pudo actualizar el producto");
                    }

                    alert("Producto actualizado correctamente");
                    cargarProductos();

                } catch (error) {
                    console.error("Error:", error);
                    alert("Error al actualizar el producto");
                }
            });

            // Botón para reponer existencias
            const botonReponer = document.createElement("button");
            botonReponer.textContent = "Reponer";
            botonReponer.classList.add("reponer");

            botonReponer.addEventListener("click", async () => {
                const cantidadTexto = prompt("¿Cuántas unidades quieres reponer?");

                if (cantidadTexto === null) return;

                const cantidad = Number(cantidadTexto);

                if (!Number.isInteger(cantidad) || cantidad <= 0) {
                    alert("Introduce una cantidad entera mayor que cero");
                    return;
                }

                try {
                    // Enviamos únicamente la cantidad mediante PATCH
                    const respuesta = await fetch(
                        `/api/productos/${producto.id}/reponer?cantidad=${cantidad}`,
                        {
                            method: "PATCH"
                        }
                    );

                    if (!respuesta.ok) {
                        throw new Error("No se pudieron reponer las existencias");
                    }

                    alert("Existencias repuestas correctamente");
                    cargarProductos();

                } catch (error) {
                    console.error("Error:", error);
                    alert("Error al reponer las existencias");
                }
            });

            // Botón para vender existencias
            const botonVender = document.createElement("button");
            botonVender.textContent = "Vender";
            botonVender.classList.add("vender");

            botonVender.addEventListener("click", async () => {
                const cantidadTexto = prompt("¿Cuántas unidades quieres vender?");

                if (cantidadTexto === null) return;

                const cantidad = Number(cantidadTexto);

                if (!Number.isInteger(cantidad) || cantidad <= 0) {
                    alert("Introduce una cantidad entera mayor que cero");
                    return;
                }

                try {
                    // Enviamos únicamente la cantidad mediante PATCH
                    const respuesta = await fetch(
                        `/api/productos/${producto.id}/vender?cantidad=${cantidad}`,
                        {
                            method: "PATCH"
                        }
                    );

                    if (respuesta.status === 409) {
                        alert("No hay suficientes existencias");
                        return;
                    }

                    if (!respuesta.ok) {
                        throw new Error("No se pudo realizar la venta");
                    }

                    alert("Venta realizada correctamente");
                    cargarProductos();

                } catch (error) {
                    console.error("Error:", error);
                    alert("Error al realizar la venta");
                }
            });

            // Botón para eliminar un producto
            const botonEliminar = document.createElement("button");
            botonEliminar.textContent = "Eliminar";
            botonEliminar.classList.add("eliminar");

            botonEliminar.addEventListener("click", async () => {
                const confirmar = confirm(
                    `¿Seguro que quieres eliminar ${producto.nombre}?`
                );

                if (!confirmar) return;

                try {
                    const respuesta = await fetch(`/api/productos/${producto.id}`, {
                        method: "DELETE"
                    });

                    if (!respuesta.ok) {
                        throw new Error("No se pudo eliminar el producto");
                    }

                    alert("Producto eliminado correctamente");
                    cargarProductos();

                } catch (error) {
                    console.error("Error:", error);
                    alert("Error al eliminar el producto");
                }
            });

            // Añadimos los botones a la tabla
            celdaAcciones.appendChild(botonEditar);
            celdaAcciones.appendChild(botonReponer);
            celdaAcciones.appendChild(botonVender);
            celdaAcciones.appendChild(botonEliminar);

            fila.appendChild(celdaAcciones);
            tablaProductos.appendChild(fila);
        });

    } catch (error) {
        console.error("Error:", error);
        alert("No se pudieron cargar los productos");
    }
}

// Guardamos un producto nuevo
formularioProducto.addEventListener("submit", async (evento) => {
    evento.preventDefault();

    const nuevoProducto = {
        nombre: document.getElementById("nombre").value.trim(),
        categoria: document.getElementById("categoria").value.trim(),
        precio: Number(document.getElementById("precio").value),
        existencias: Number(document.getElementById("existencias").value)
    };

    try {
        const respuesta = await fetch("/api/productos", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(nuevoProducto)
        });

        if (!respuesta.ok) {
            throw new Error("No se pudo guardar el producto");
        }

        alert("Producto guardado correctamente");

        formularioProducto.reset();
        cargarProductos();

    } catch (error) {
        console.error("Error:", error);
        alert("Error al guardar el producto");
    }
});

// Cargamos los productos al iniciar la página
cargarProductos();
