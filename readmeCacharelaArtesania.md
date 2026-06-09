# Cacharela Artesanía

Aplicación web de comercio electrónico desarrollada con Spring Boot para la gestión y venta de productos de artesanía gallega.

## Descripción

Cacharela Artesanía es una plataforma de venta online diseñada para digitalizar la gestión de una tienda de artesanía tradicional. Permite a los clientes explorar el catálogo, guardar favoritos y realizar pedidos, mientras que los administradores pueden gestionar productos, stock y ventas desde un panel privado.

### Funcionalidades principales

* Registro e inicio de sesión de usuarios.
* Gestión de roles (Administrador y Cliente).
* Catálogo de productos con imágenes.
* Gestión de favoritos.
* Carrito de compra.
* Realización de pedidos.
* Gestión de stock en tiempo real.
* Administración completa de productos (CRUD).
* Gestión de estados de pedidos.
* Control de acceso mediante Spring Security.

---

## Tecnologías utilizadas

### Backend

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* Maven

### Base de datos

* MySQL 8

### Frontend

* Thymeleaf
* Bootstrap 5
* HTML5
* CSS3

### Herramientas

* IntelliJ IDEA
* Git
* GitHub

---

## Arquitectura

La aplicación sigue una arquitectura de tres capas:

```text
Frontend (Thymeleaf)
        │
        ▼
Backend (Spring Boot)
        │
        ▼
Base de Datos (MySQL)
```

### Estructura principal

```text
src/main/java/com/maria

├── config
├── controller
├── dto
├── entity
├── model
├── repository
└── service

src/main/resources

├── static
├── templates
├── application.properties
└── import.sql
```

---

# Arranque rápido

## 1. Clonar el repositorio

```bash
git clone https://github.com/usuario/cacharela-artesania.git

cd cacharela-artesania
```

## 2. Crear la base de datos

Desde MySQL:

```sql
CREATE DATABASE cacharelaartesania;
```

## 3. Configurar application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cacharelaartesania
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
```

## 4. Compilar el proyecto

```bash
mvn clean install
```

## 5. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

o

```bash
java -jar target/cacharela-artesania.jar
```

## 6. Acceder a la aplicación

Abrir en el navegador:

```text
http://localhost:8080
```

---

# Datos de ejemplo

La aplicación puede cargar datos iniciales mediante el archivo:

```text
src/main/resources/import.sql
```

### Usuario administrador

```text
Email: admin@cacharela.com
Contraseña: admin123
Rol: ADMIN
```

### Usuario cliente

```text
Email: cliente@cacharela.com
Contraseña: cliente123
Rol: USER
```

### Productos de ejemplo

| Nombre                         | Categoría  | Precio  | Stock |
| ------------------------------ | ---------- | ------- | ----- |
| Colgante de Madera Celta       | Bisutería  | 15.95 € | 12    |
| Taza Artesanal Gallega         | Cerámica   | 18.50 € | 8     |
| Caja Decorativa Pintada        | Decoración | 24.99 € | 5     |
| Figura de Cerámica Tradicional | Cerámica   | 29.90 € | 4     |
| Portavelas Artesanal           | Decoración | 12.50 € | 10    |

---

# Modelo de datos

## Usuario

```text
id
email
password
nombre
rol
```

## Producto

```text
id
nombre
descripcion
precio
stock
categoria
seccion
imagenUrl
```

## Pedido

```text
id
fecha
total
estado
direccionEnvio
nombreEnvio
telefonoEnvio
usuario_id
```

## LineaPedido

```text
id
cantidad
precioUnitario
pedido_id
producto_id
```

## Favoritos

```text
usuario_id
producto_id
```

---

# Seguridad

La aplicación utiliza Spring Security para:

* Autenticación de usuarios.
* Gestión de sesiones.
* Protección de rutas privadas.
* Diferenciación entre roles:

  * ADMIN
  * USER

### Rutas públicas

```text
/
/login
/registro
/productos
```

### Rutas protegidas

```text
/carrito
/pedidos
/favoritos
```

### Rutas exclusivas de administrador

```text
/admin/**
/producto/admin/**
```

---

# Funcionalidades por rol

## Cliente

* Registrarse.
* Iniciar sesión.
* Ver catálogo.
* Añadir productos al carrito.
* Gestionar favoritos.
* Realizar pedidos.
* Consultar historial de pedidos.

## Administrador

* Crear productos.
* Editar productos.
* Eliminar productos.
* Gestionar stock.
* Consultar pedidos.
* Actualizar estados de pedidos.

---

# Pruebas realizadas

* Registro de usuario.
* Inicio de sesión válido.
* Inicio de sesión inválido.
* Añadir productos al carrito.
* Finalización de pedidos.
* Acceso administrativo.
* Protección de rutas.
* Eliminación de productos.

---

# Mejoras futuras

* Integración con Stripe.
* Integración con PayPal.
* Sistema de valoraciones.
* Facturación PDF.
* Buscador avanzado.
* Notificaciones por correo.
* Dashboard de estadísticas para administradores.

