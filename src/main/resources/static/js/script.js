// Comprobamos la conexión con JavaScript.
console.log("StockManager conectado correctamente");

// Localizamos el cuerpo de la tabla mediante su ID.
const tablaProductos = document.getElementById("tablaProductos");

// Buscamos el formulario y los campos en el HTML.
const formularioProducto = document.getElementById("formularioProducto");
const inputNombre = document.getElementById("nombre");
const inputCategoria = document.getElementById("categoria");
const inputPrecio = document.getElementById("precio");
const inputExistencias = document.getElementById("existencias");

// Función para obtener los productos de MySQL.
async function cargarProductos() {
  // Realizamos una petición GET a nuestra API REST.
  const respuesta = await fetch("/api/productos");

  // Comprobamos si la petición ha funcionado.
  if (!respuesta.ok) {
    console.error("Error al cargar los productos");
    return;
  }

  // Convertimos el JSON en datos de JavaScript.
  const productos = await respuesta.json();

  // Limpiamos la tabla para evitar filas duplicadas.
  tablaProductos.textContent = "";

  // Recorremos todos los productos.
  for (const producto of productos) {
    console.log(producto.nombre);

    // Creamos la fila del producto.
    const fila = document.createElement("tr");

    // Creamos las celdas.
    const celdaId = document.createElement("td");
    celdaId.textContent = producto.id;

    const celdaNombre = document.createElement("td");
    celdaNombre.textContent = producto.nombre;

    const celdaCategoria = document.createElement("td");
    celdaCategoria.textContent = producto.categoria;

    const celdaPrecio = document.createElement("td");
    celdaPrecio.textContent = producto.precio + " €";

    const celdaExistencias = document.createElement("td");
    celdaExistencias.textContent = producto.existencias;

    // Creamos la celda de acciones.
    const celdaAcciones = document.createElement("td");

    // BOTÓN EDITAR
    const botonEditar = document.createElement("button");
    botonEditar.type = "button";
    botonEditar.textContent = "Editar";
    botonEditar.className = "editar";

    // BOTÓN REPONER

    // Creamos un botón para reponer las existencias del producto.
    const botonReponer = document.createElement("button");
    botonReponer.type = "button"; // Evitamos que el botón envíe accidentalmente un formulario.
    botonReponer.textContent = "Reponer"; // Establecemos el texto que aparecerá en el botón.
    botonReponer.className = "reponer"; // Asignamos una clase CSS para poder darle estilos.

    // Escuchamos el evento de clic sobre el botón.
    botonReponer.addEventListener("click", async () => {
      // Utilizamos async porque necesitamos esperar la respuesta del servidor.
      // Solicitamos al usuario cuántas unidades quiere añadir.
      const unidades = prompt("¿Cuántas unidades quieres reponer?");

      // Comprobamos si el usuario ha cancelado la operación.
      if (unidades === null) {
        return; // Detenemos la ejecución.
      }

      // Convertimos el texto introducido por el usuario en un número.
      const cantidad = Number(unidades);

      // Comprobamos que la cantidad sea un número entero y positivo.
      if (!Number.isInteger(cantidad) || cantidad <= 0) {
        alert("Introduce una cantidad válida");
        return; // Evitamos enviar datos incorrectos al servidor.
      }

      // Creamos un objeto con todos los datos del producto.
      // Mantenemos sus datos actuales y sumamos las nuevas existencias.
      const productoActualizado = {
        nombre: producto.nombre,
        categoria: producto.categoria,
        precio: producto.precio,
        existencias: producto.existencias + cantidad,
      };

      // Enviamos una petición PUT al backend para actualizar el producto.
      const respuesta = await fetch(`/api/productos/${producto.id}`, {
        method: "PUT",

        // Indicamos que el contenido que enviamos está en formato JSON.
        headers: {
          "Content-Type": "application/json",
        },

        // Convertimos el objeto JavaScript en texto JSON para enviarlo.
        body: JSON.stringify(productoActualizado),
      });

      // Comprobamos si el servidor ha procesado correctamente la petición.
      if (respuesta.ok) {
        // Volvemos a cargar los productos para actualizar la tabla.
        await cargarProductos();
      } else {
        // Informamos al usuario si no se ha podido actualizar el producto.
        alert("No se pudo reponer el producto");
      }
    });

    // BOTÓN VENDER
    const botonVender = document.createElement("button");
    botonVender.type = "button";
    botonVender.textContent = "Vender";
    botonVender.className = "vender";

    botonVender.addEventListener("click", async () => {
      const unidades = prompt("¿Cuántas unidades quieres vender?");

      if (unidades === null) {
        return;
      }

      const cantidad = Number(unidades);

      // Validamos que sea un número entero y positivo.
      if (!Number.isInteger(cantidad) || cantidad <= 0) {
        alert("La cantidad no es válida");
        return;
      }

      // Comprobamos que haya suficientes existencias.
      if (cantidad > producto.existencias) {
        alert("No hay suficientes existencias");
        return;
      }

      // Creamos el producto actualizado restando las unidades vendidas.
      const productoActualizado = {
        nombre: producto.nombre,
        categoria: producto.categoria,
        precio: producto.precio,
        existencias: producto.existencias - cantidad,
      };

      // Enviamos la petición PUT al backend.
      const respuesta = await fetch(`/api/productos/${producto.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(productoActualizado),
      });

      // Comprobamos el resultado de la operación.
      if (respuesta.ok) {
        await cargarProductos();
      } else {
        alert("No se pudo vender el producto");
      }
    });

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

// Escuchamos cuándo se envía el formulario.
formularioProducto.addEventListener("submit", async (evento) => {
  // Evitamos que la página se recargue.
  evento.preventDefault();

  // Creamos un objeto con los datos escritos por el usuario.
  const nuevoProducto = {
    nombre: inputNombre.value.trim(),
    categoria: inputCategoria.value.trim(),
    precio: Number(inputPrecio.value),
    existencias: Number(inputExistencias.value),
  };

  // Enviamos el producto al servidor mediante POST.
  const respuesta = await fetch("/api/productos", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(nuevoProducto),
  });

  // Comprobamos si el producto se ha guardado correctamente.
  if (respuesta.ok) {
    formularioProducto.reset();

    // Actualizamos la tabla.
    await cargarProductos();
  } else {
    console.error("No se pudo guardar el producto");
  }
});

// Ejecutamos la función al iniciar la página.
cargarProductos();
