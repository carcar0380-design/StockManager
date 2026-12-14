# StockManager

Aplicación de gestión de inventario desarrollada en Java.
Proyecto de aprendizaje y desarrollo Full Stack.

## Descripción

StockManager es una aplicación de gestión de inventario
orientada a empresas, tiendas y almacenes.

Su objetivo es facilitar el control de productos,
existencias, reposiciones y ventas.

Actualmente está desarrollada en Java, con conexión
a una base de datos MySQL mediante JDBC, y se encuentra
en proceso de evolución hacia una aplicación Full Stack.

## Tecnologías utilizadas

- Java
- Programación Orientada a Objetos (POO)
- MySQL
- JDBC
- MySQL Connector/J
- MySQL Workbench
- Git
- GitHub
- Visual Studio Code

## Funcionalidades implementadas

### Gestión del inventario en memoria

- Buscar productos por ID.
- Filtrar productos por categoría y existencias.
- Calcular el valor total del inventario.
- Realizar reposiciones de existencias.
- Realizar ventas de productos.
- Eliminar productos del inventario.
- Buscar el producto más caro.

### Gestión del inventario en MySQL

- Establecer la conexión con la base de datos.
- Consultar todos los productos.
- Buscar productos por ID.
- Insertar nuevos productos (pendiente de pruebas).
- Utilizar consultas parametrizadas.
- Gestionar excepciones relacionadas con SQL.

## Estructura del proyecto

```text
StockManager/
├── src/
│   ├── Main.java
│   ├── Producto.java
│   ├── ServicioInventario.java
│   ├── RepositorioProducto.java
│   └── ConexionBaseDatos.java
├── sql/
│   ├── schema.sql
│   └── data.sql
├── lib/
├── .gitignore
└── README.md
```

### Responsabilidades de las clases

- Main.java: punto de entrada de la aplicación.
- Producto.java: modelo de los productos del inventario.
- ServicioInventario.java: lógica de negocio del inventario.
- RepositorioProducto.java: operaciones y consultas en MySQL.
- ConexionBaseDatos.java: gestión de la conexión con MySQL.
- schema.sql: creación de la base de datos y sus tablas.
- data.sql: datos iniciales del inventario.
- lib: dependencias externas del proyecto.

## Base de datos

StockManager utiliza MySQL como sistema de gestión
de bases de datos.

Nombre de la base de datos: stockmanager.

Tabla principal: products.

| Columna  | Tipo de dato   | Descripción           |
|----------|----------------|-----------------------|
| id       | INT            | Identificador único   |
| name     | VARCHAR(100)   | Nombre del producto   |
| category | VARCHAR(50)    | Categoría             |
| price    | DECIMAL(10,2)  | Precio del producto   |
| stock    | INT            | Existencias           |

El identificador de cada producto se genera
automáticamente mediante AUTO_INCREMENT.

## Seguridad y conexión

La conexión con MySQL se realiza mediante JDBC.

Para evitar almacenar la contraseña directamente
en el código fuente, se utiliza la variable de
entorno DB_PASSWORD.

Las consultas SQL utilizan PreparedStatement
para asignar parámetros de forma segura.

También se utiliza try-with-resources para cerrar
automáticamente las conexiones y otros recursos
de la base de datos.

## Organización del código

El proyecto utiliza nombres de clases, métodos,
atributos, variables y comentarios en español
para facilitar la comprensión y el aprendizaje.

Se mantiene la nomenclatura original de las
librerías de Java, JDBC y la sintaxis de SQL.

El código está organizado separando el modelo
de datos, la lógica de negocio, la persistencia
y el punto de entrada de la aplicación.

## Instrucciones de ejecución

### Requisitos

- Tener instalado el JDK de Java.
- Tener instalado MySQL Server.
- Disponer de MySQL Connector/J.
- Configurar la variable de entorno DB_PASSWORD.

### Configuración de la base de datos

Para una instalación nueva:

1. Ejecutar el archivo sql/schema.sql.
2. Ejecutar el archivo sql/data.sql.
3. Descargar MySQL Connector/J.
4. Crear la carpeta lib si no existe.
5. Introducir el archivo JAR del conector en lib.
6. Configurar la variable de entorno DB_PASSWORD.

La configuración actual utiliza MySQL en localhost,
puerto 3306 y el usuario root para desarrollo local.

### Ejecución desde VS Code

1. Descargar o clonar el repositorio.
2. Abrir la carpeta StockManager en VS Code.
3. Comprobar que MySQL está funcionando.
4. Comprobar que el conector JDBC está configurado.
5. Abrir el archivo Main.java.
6. Ejecutar el método main.

### Ejecución desde la terminal de Windows

Desde la carpeta principal del proyecto:

bash
javac -encoding UTF-8 -cp "lib/*" -d out src/*.java
java -cp "out;lib/*" Main


## Control de versiones

El proyecto utiliza Git y GitHub para gestionar
el desarrollo y el historial de modificaciones.

Se trabaja mediante ramas, commits y publicación
de cambios en el repositorio remoto.

## Estado del desarrollo

- [x] Fundamentos de Java.
- [x] Programación Orientada a Objetos.
- [x] Lógica de negocio del inventario.
- [x] Refactorización del código.
- [x] Git y GitHub.
- [x] Creación de la base de datos MySQL.
- [x] Consultas SQL.
- [x] Conexión entre Java y MySQL mediante JDBC.
- [x] Consulta de productos desde Java.
- [x] Búsqueda de productos por ID en MySQL.
- [x] Refactorización de la nomenclatura al español.
- [ ] Pruebas de inserción de productos en MySQL.
- [ ] Reposición de existencias en MySQL.
- [ ] Venta de productos en MySQL.
- [ ] Eliminación de productos en MySQL.
- [ ] Integración completa de la persistencia.
- [ ] Spring Boot.
- [ ] Creación de una API REST.
- [ ] Pruebas de endpoints con Postman.
- [ ] Desarrollo de la interfaz con HTML y CSS.
- [ ] Conexión del frontend mediante JavaScript.

## Objetivo final

Desarrollar una aplicación Full Stack funcional
que permita gestionar un inventario mediante
una interfaz web conectada a una API REST
y una base de datos MySQL.

## Autor

Carlo Rodriguez

Proyecto personal de aprendizaje de desarrollo
de software Full Stack.

Actualmente en desarrollo.