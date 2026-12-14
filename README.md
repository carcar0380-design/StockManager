# StockManager

Aplicación de gestión de inventario desarrollada en Java y MySQL.
Proyecto personal de aprendizaje y desarrollo Full Stack.

## Descripción

StockManager es una aplicación de gestión de inventario
orientada a empresas, tiendas y almacenes.

Su objetivo es facilitar el control de productos,
existencias, reposiciones y ventas.

Actualmente dispone de una arquitectura organizada por capas,
con persistencia de datos en MySQL mediante JDBC.

El proyecto se encuentra en evolución hacia una aplicación
Full Stack con Spring Boot y una interfaz web.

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

- Consultar todos los productos del inventario.
- Buscar productos por ID.
- Insertar nuevos productos.
- Eliminar productos.
- Filtrar productos por categoría y existencias.
- Calcular el valor económico total del inventario.
- Buscar el producto más caro.
- Realizar reposiciones de existencias.
- Realizar ventas de productos.
- Validar cantidades negativas o iguales a cero
  en reposiciones y ventas.
- Impedir ventas superiores a las existencias disponibles.
- Gestionar excepciones relacionadas con SQL.
- Almacenar y recuperar datos mediante MySQL.

## Operaciones CRUD

| Operación | SQL | Método del repositorio |
|-----------|-----|------------------------|
| Create | INSERT | guardar() |
| Read | SELECT | buscarTodos() |
| Read | SELECT | buscarPorId() |
| Update | UPDATE | reponerExistencias() |
| Update | UPDATE | vender() |
| Delete | DELETE | eliminarPorId() |

## Arquitectura de la aplicación

El proyecto está organizado por capas para separar
las responsabilidades de cada clase.

```text
Main.java
    |
ServicioInventario.java
    |
RepositorioProducto.java
    |
ConexionBaseDatos.java
    |
MySQL
```

### Responsabilidades

- Main: punto de entrada y ejecución de operaciones.
- Producto: modelo de datos del producto.
- ServicioInventario: lógica de negocio y comunicación
  con el repositorio.
- RepositorioProducto: consultas y operaciones SQL.
- ConexionBaseDatos: gestión de la conexión con MySQL.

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

## Base de datos

StockManager utiliza MySQL como sistema de gestión
de bases de datos.

- Base de datos: stockmanager.
- Tabla principal: products.

| Columna | Tipo de dato | Descripción |
|---------|--------------|-------------|
| id | INT | Identificador único |
| name | VARCHAR(100) | Nombre |
| category | VARCHAR(50) | Categoría |
| price | DECIMAL(10,2) | Precio |
| stock | INT | Existencias |

Los identificadores se generan automáticamente
mediante AUTO_INCREMENT.

MySQL es la fuente principal de datos de la aplicación.
Los filtros y cálculos se realizan utilizando los
productos recuperados de la base de datos.

## Seguridad y gestión de recursos

- Uso de PreparedStatement para realizar consultas
  parametrizadas.
- Gestión de excepciones mediante SQLException.
- Cierre automático de recursos mediante try-with-resources.
- Contraseña de MySQL almacenada en una variable
  de entorno llamada DB_PASSWORD.
- Exclusión de las credenciales del código fuente.

La configuración actual está orientada al desarrollo local.

## Organización del código

El proyecto utiliza nombres de clases, métodos,
atributos, variables y comentarios en español.

Se conserva la nomenclatura original de las librerías
de Java, JDBC y la sintaxis de SQL.

Durante el desarrollo se han realizado distintas
refactorizaciones para eliminar código duplicado,
mejorar la organización y separar responsabilidades.

## Instrucciones de ejecución

### Requisitos

- JDK de Java.
- MySQL Server.
- MySQL Connector/J.
- Variable de entorno DB_PASSWORD configurada.

### Configuración inicial

1. Descargar o clonar el repositorio.
2. Ejecutar sql/schema.sql para crear la base de datos.
3. Ejecutar sql/data.sql para cargar los datos iniciales.
4. Descargar MySQL Connector/J.
5. Crear la carpeta lib si no existe.
6. Añadir el archivo JAR del conector a la carpeta lib.
7. Configurar la variable de entorno DB_PASSWORD.
8. Comprobar que MySQL está funcionando.

Configuración actual de la conexión:

- Servidor: localhost.
- Puerto: 3306.
- Base de datos: stockmanager.
- Usuario: root (desarrollo local).

### Ejecución desde Visual Studio Code

1. Abrir la carpeta StockManager.
2. Configurar el conector JDBC.
3. Abrir Main.java.
4. Ejecutar el método main.

### Ejecución desde la terminal de Windows

```bash
javac -encoding UTF-8 -cp "lib/*" -d out src/*.java
java -cp "out;lib/*" Main
```

## Pruebas realizadas

- Conexión entre Java y MySQL.
- Consulta de todos los productos.
- Búsqueda de productos existentes e inexistentes.
- Inserción de nuevos productos.
- Reposición de existencias.
- Rechazo de reposiciones negativas.
- Venta de productos.
- Rechazo de ventas con existencias insuficientes.
- Rechazo de cantidades negativas.
- Eliminación de productos existentes.
- Eliminación de productos inexistentes.
- Integración del servicio con el repositorio.
- Cálculo del valor del inventario con datos de MySQL.

Actualmente las pruebas se realizan manualmente
desde Java y MySQL Workbench.

## Control de versiones

El proyecto utiliza Git y GitHub para gestionar
el desarrollo y el historial de modificaciones.

Se trabaja mediante:

- Ramas de desarrollo.
- Commits descriptivos.
- Revisión de cambios.
- Publicación en repositorios remotos.
- Refactorizaciones progresivas.

## Estado del desarrollo

### Sprint 01 - Java y lógica

- [x] Clases y objetos.
- [x] Encapsulación.
- [x] Constructores y getters.
- [x] Listas, bucles y condiciones.
- [x] Lógica de gestión del inventario.

### Sprint 02 - Refactorización

- [x] Separación de responsabilidades.
- [x] Creación de servicios.
- [x] Reutilización de métodos.
- [x] Nomenclatura del código en español.

### Sprint 03 - Git y GitHub

- [x] Creación del repositorio.
- [x] Gestión de ramas.
- [x] Commits y publicación de cambios.
- [x] Documentación del proyecto.

### Sprint 04 - MySQL y JDBC

- [x] Creación de la base de datos.
- [x] Consultas SQL.
- [x] Conexión de Java con MySQL.
- [x] Creación del repositorio de productos.
- [x] CRUD completo.
- [x] Validaciones de reposición y venta.
- [x] Integración del servicio con el repositorio.
- [x] Eliminación del código antiguo.
- [x] Pruebas finales de funcionamiento.
- [ ] Integración de la rama MySQL en main.

### Sprint 05 - Spring Boot

- [ ] Configuración del proyecto con Maven.
- [ ] Entidades y anotaciones.
- [ ] Spring Data JPA.
- [ ] Repositorios y servicios.
- [ ] Controladores REST.
- [ ] Creación de endpoints.
- [ ] GET, POST, PUT y DELETE.
- [ ] PathVariable, RequestParam y RequestBody.
- [ ] Pruebas mediante Postman.

### Sprint 06 - HTML y CSS

- [ ] Diseño de la interfaz web.
- [ ] Listado de productos.
- [ ] Formularios.
- [ ] Diseño adaptable a diferentes pantallas.

### Sprint 07 - JavaScript

- [ ] Consumo de la API REST.
- [ ] Peticiones HTTP mediante Fetch.
- [ ] Gestión dinámica de productos.
- [ ] Integración del frontend con el backend.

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