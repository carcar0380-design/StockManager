# 📦 StockManager

Aplicación de gestión de inventario desarrollada en Java,
Spring Boot y MySQL.

El objetivo del proyecto es construir una aplicación Full Stack
que permita gestionar productos, controlar existencias,
realizar ventas, reponer unidades y calcular el valor
económico del inventario.

El proyecto se desarrolla progresivamente mediante sprints
y tickets, simulando una metodología de trabajo profesional.

## 🎯 Objetivos del proyecto

- Practicar programación orientada a objetos.
- Desarrollar lógica de negocio.
- Trabajar con bases de datos relacionales.
- Crear una API REST mediante Spring Boot.
- Utilizar Git y GitHub para el control de versiones.
- Desarrollar una interfaz web.
- Conectar el frontend con el backend.

## 🛠️ Tecnologías utilizadas

### Backend

- Java 26
- Spring Boot 4.0.10
- Spring Data JPA
- Hibernate
- Jakarta Validation
- Maven
- API REST

### Base de datos

- MySQL
- SQL
- JPQL

### Frontend (pendiente)

- HTML5
- CSS3
- JavaScript
- Fetch API

### Herramientas de desarrollo

- Visual Studio Code
- MySQL Workbench
- Postman
- Git
- GitHub

## 📁 Estructura del proyecto

```text
StockManager/
├── sql/
│   ├── schema.sql
│   └── data.sql
├── src/
│   └── main/
│       ├── java/
│       │   └── com/stockmanager/
│       │       ├── controlador/
│       │       │   └── ControladorProducto.java
│       │       ├── dto/
│       │       │   └── DatosProducto.java
│       │       ├── modelo/
│       │       │   └── Producto.java
│       │       ├── repositorio/
│       │       │   └── RepositorioProductoJpa.java
│       │       ├── servicio/
│       │       │   └── ServicioInventario.java
│       │       └── AplicacionStockManager.java
│       └── resources/
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

## 🏗️ Arquitectura del proyecto

El proyecto utiliza una arquitectura por capas para separar
las responsabilidades de cada componente.

### Controlador

Recibe las peticiones HTTP, valida los datos y devuelve
las respuestas correspondientes.

### Servicio

Contiene la lógica de negocio del inventario:

- Calcular el valor total.
- Filtrar productos.
- Buscar el producto más caro.
- Gestionar ventas.
- Reponer existencias.
- Crear, actualizar y eliminar productos.

### Repositorio

Gestiona el acceso a la base de datos mediante Spring Data
JPA y consultas personalizadas JPQL.

### Modelo

Representa la entidad Producto y sus atributos.

### DTO

Define y valida los datos recibidos mediante la API REST.

### Flujo de comunicación

```text
Cliente / Postman
        ↓
ControladorProducto
        ↓
ServicioInventario
        ↓
RepositorioProductoJpa
        ↓
Hibernate
        ↓
MySQL
```

## ⚙️ Funcionalidades implementadas

- [x] Consultar todos los productos.
- [x] Buscar productos mediante su ID.
- [x] Crear nuevos productos.
- [x] Actualizar productos existentes.
- [x] Eliminar productos.
- [x] Reponer existencias.
- [x] Vender productos.
- [x] Comprobar existencias disponibles.
- [x] Filtrar por categoría y existencias.
- [x] Calcular el valor total del inventario.
- [x] Buscar el producto más caro.
- [x] Validar los datos recibidos.
- [x] Gestionar errores HTTP básicos.
- [ ] Crear una interfaz gráfica.
- [ ] Conectar JavaScript con la API REST.
- [ ] Incorporar pruebas automatizadas.

## 🌐 API REST

Dirección principal:

http://localhost:8080/api/productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/productos | Obtener todos los productos |
| GET | /api/productos/{id} | Buscar por ID |
| POST | /api/productos | Crear producto |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto |
| PATCH | /api/productos/{id}/reponer?cantidad=10 | Reponer existencias |
| PATCH | /api/productos/{id}/vender?cantidad=5 | Vender productos |
| GET | /api/productos/filtrar?categoria=Technology&maxExistencias=5 | Filtrar productos |
| GET | /api/productos/valor-total | Valor total del inventario |
| GET | /api/productos/mas-caro | Producto más caro |

## 📋 Ejemplo de petición POST

```json
{
    "nombre": "Monitor",
    "categoria": "Technology",
    "precio": 150.00,
    "existencias": 10
}
```

## 📋 Ejemplo de respuesta JSON

```json
{
    "id": 8,
    "nombre": "Monitor",
    "categoria": "Technology",
    "precio": 150.00,
    "existencias": 10
}
```

El identificador se genera automáticamente en MySQL.

## 🚦 Códigos de respuesta HTTP

| Código | Significado |
|--------|-------------|
| 200 | Operación correcta |
| 201 | Producto creado correctamente |
| 204 | Operación correcta sin contenido |
| 400 | Datos incorrectos |
| 404 | Producto no encontrado |
| 409 | Conflicto por existencias insuficientes |

## 🗄️ Base de datos

Nombre de la base de datos: `stockmanager`

Tabla: `products`

| Columna | Tipo |
|---------|------|
| id | INT PRIMARY KEY AUTO_INCREMENT |
| name | VARCHAR(100) |
| category | VARCHAR(50) |
| price | DECIMAL(10,2) |
| stock | INT |

Se utiliza BigDecimal en Java para representar los precios
y realizar cálculos monetarios con precisión decimal.

Las operaciones de venta y reposición actualizan directamente
las existencias en la base de datos.

## 🚀 Instalación y ejecución

### Requisitos

- JDK 26.
- Maven.
- MySQL Server.
- Git.

### 1. Clonar el repositorio

```bash
git clone https://github.com/carcar0380-design/StockManager.git
cd StockManager
```

### 2. Configurar MySQL

Para una instalación nueva, ejecutar los scripts SQL:

1. sql/schema.sql
2. sql/data.sql

No volver a ejecutar los datos iniciales si ya existe
un inventario que se desea conservar.

### 3. Configurar las credenciales

La configuración de MySQL se encuentra en:

src/main/resources/application.properties

La contraseña se obtiene mediante la variable de entorno
DB_PASSWORD.

En PowerShell:

```powershell
$env:DB_PASSWORD = Read-Host "Introduce tu contraseña de MySQL"
```

La contraseña no debe guardarse en el repositorio.

Si el usuario o puerto de MySQL son diferentes, será
necesario adaptar application.properties.

### 4. Compilar el proyecto

```bash
mvn clean compile
```

### 5. Ejecutar Spring Boot

```bash
mvn spring-boot:run
```

### 6. Acceder a la API

Abrir en el navegador:

http://localhost:8080/api/productos

También se pueden realizar peticiones mediante Postman.

## ✅ Pruebas realizadas

Se han realizado pruebas funcionales manuales mediante
Postman y el navegador.

- [x] GET: consultar productos.
- [x] POST: crear productos.
- [x] PUT: actualizar productos.
- [x] PATCH: reponer existencias.
- [x] PATCH: vender productos.
- [x] DELETE: eliminar productos.
- [x] Compilación mediante Maven.
- [x] Funcionamiento tras eliminar el antiguo código JDBC.
- [ ] Completar las pruebas de validación y errores.
- [ ] Incorporar pruebas automatizadas.

## 🔄 Evolución del proyecto

Inicialmente, StockManager funcionaba como una aplicación
de consola desarrollada con Java.

Posteriormente, se incorporó MySQL mediante JDBC para
almacenar los productos de forma persistente.

En el siguiente sprint se realizó una migración a Spring
Boot, Hibernate y Spring Data JPA, sustituyendo la conexión
manual y creando una API REST.

El código de las etapas anteriores se conserva en el
historial de Git.

## 📈 Progreso del proyecto

| Sprint | Contenido | Estado |
|--------|-----------|--------|
| 01 | Java y programación orientada a objetos | Completado |
| 02 | Refactorización y separación de responsabilidades | Completado |
| 03 | Git y GitHub | Completado |
| 04 | MySQL y JDBC | Completado |
| 05 | Spring Boot y API REST | Cierre del sprint |
| 06 | HTML y CSS | Pendiente |
| 07 | JavaScript y conexión con la API | Pendiente |

## 🌱 Próximas funcionalidades

- Crear la página principal del inventario.
- Diseñar una tabla de productos.
- Crear formularios HTML.
- Incorporar estilos mediante CSS.
- Mostrar indicadores del inventario.
- Conectar JavaScript con la API mediante fetch().
- Crear botones para editar y eliminar productos.
- Gestionar ventas y reposiciones desde la web.
- Adaptar la interfaz a diferentes dispositivos.

## 🔒 Seguridad

Actualmente, StockManager es un proyecto educativo
destinado a su ejecución en un entorno local.

Todavía no dispone de autenticación ni autorización
de usuarios, por lo que no está preparado para su
publicación en producción.

## 👨‍💻 Autor

Carlo Rodríguez

Estudiante de Desarrollo Full Stack.

Proyecto personal orientado al aprendizaje de Java,
Spring Boot, bases de datos y desarrollo web.

GitHub: https://github.com/carcar0380-design

## 📌 Estado actual

Backend funcional con API REST y persistencia en MySQL.

Próxima etapa: desarrollo del frontend mediante
HTML, CSS y JavaScript.