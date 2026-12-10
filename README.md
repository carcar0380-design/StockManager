# StockManager
Aplicación de gestión de inventario desarrollada en Java. Proyecto de aprendizaje Full Stack.

## Descripción

StockManager es una aplicación de gestión de inventario
orientada a empresas, tiendas y almacenes.

Su objetivo es facilitar el control de productos,
existencias, reposiciones y ventas.

Actualmente está desarrollada en Java y se encuentra
en proceso de evolución hacia una aplicación Full Stack.

## Tecnologías utilizadas

- Java
- Git
- GitHub

## Funcionalidades implementadas

- Buscar productos por ID.
- Filtrar productos por categoría y stock.
- Calcular el valor total del inventario.
- Realizar reposiciones de stock.
- Realizar ventas de productos.
- Eliminar productos del inventario.
- Buscar el producto más caro.

## Estructura del proyecto

- Main.java: ejecuta la aplicación, crea los productos
  y muestra los resultados.

- Product.java: representa los productos y contiene
  sus atributos, constructor, getters y métodos.

- InventoryService.java: gestiona la lógica del
  inventario, búsquedas, filtros, ventas, reposiciones
  y eliminación de productos.

## Instrucciones de ejecución

### Requisitos

- Tener instalado el JDK de Java.

### Ejecución desde VS Code

1. Descargar o clonar el repositorio.
2. Abrir la carpeta StockManager en VS Code.
3. Abrir el archivo Main.java.
4. Ejecutar el método main.

### Ejecución desde la terminal

Desde la carpeta principal del proyecto:

bash
javac src/*.java
java -cp src Main

## Próximas funcionalidades

- Integración con MySQL.
- Creación de una API REST con Spring Boot.
- Desarrollo de una interfaz con HTML y CSS.
- Conexión del frontend con JavaScript.
