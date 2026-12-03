# OBSIDIAN — # OBSIDIAN — E-Commerce Backend API (Java + Spring Boot + MySQL)

Trabajo Final Integrador del curso **Back-End en Java (Talento Tech)**.  
API RESTful para la gestión de un e-commerce de joyería y accesorios de estética dark/rock (**Obsidian**), desarrollada con Spring Boot y persistencia relacional en MySQL.

- **Repositorio Frontend:** [proyecto-final-frontend-ecommerce-luis-herenu](https://github.com/LuisHerenu11/proyecto-final-frontend-ecommerce-luis-herenu.git)

---

## Tecnologías Utilizadas

- **Lenguaje:** Java 21 (LTS)
- **Framework:** Spring Boot 4.2.0 (Spring Web, Spring Data JPA, Bean Validation, DevTools)
- **Base de Datos:** MySQL 8 + Hibernate ORM
- **Gestor de Dependencias:** Maven
- **Herramientas:** IntelliJ IDEA, MySQL Workbench, Git y GitHub

---

## Arquitectura y Estructura del Proyecto

El proyecto sigue una arquitectura en capas desacopladas aplicando principios de Programación Orientada a Objetos, inyección de dependencias por constructor y manejo centralizado de excepciones:

```text
src/main/java/com/obsidian/ecommerce/
├── config/       # Configuración global de CORS y precarga inicial (DataInitializer)
├── controller/   # Controladores REST (@RestController)
├── dto/          # Objetos de transferencia y validaciones (@Valid)
├── exception/    # Excepciones personalizadas y @ControllerAdvice
├── model/        # Entidades JPA (@Entity, relaciones @ManyToOne / @OneToMany)
├── repository/   # Interfaces JpaRepository y Derived Query Methods
└── service/      # Lógica de negocio, cálculos y control transaccional de stock
```

---

## Funcionalidades Principales

- **Categorías:** CRUD completo y validación de nombres duplicados.
- **Productos:** CRUD completo, relación con categorías y filtros dinámicos (`categoriaId`, `nombre`, `precioMax`).
- **Usuarios:** Alta, consulta e historial de pedidos por usuario.
- **Pedidos y Stock:** Confirmación de pedidos en estado `pendiente` dentro de una transacción (`@Transactional`), cálculo automático del total, validación y descuento real de stock en MySQL.
- **Manejo de Errores:** Respuestas JSON estructuradas con códigos HTTP adecuados (`400 Bad Request` para `StockInsuficienteException`, validaciones fallidas o JSON inválido; `404 Not Found` para `ResourceNotFoundException`; `500` para errores inesperados).

---

## Cómo Ejecutar el Proyecto Localmente

### 1. Preparar la base de datos en MySQL

Ejecutar en MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS obsidian_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

### 2. Configurar credenciales

Crear el archivo `src/main/resources/application-local.properties` (ignorado por Git) con tus credenciales de MySQL:

```properties
spring.datasource.username=root
spring.datasource.password=TU_CONTRASEÑA_MYSQL
```

### 3. Levantar el Backend

Desde IntelliJ IDEA ejecutando `EcommerceBackendApplication`, o por consola con Maven:

```bash
./mvnw spring-boot:run
```

La API quedará disponible en `http://localhost:8080`. Al iniciar por primera vez con tablas vacías, `DataInitializer` precarga 4 categorías, 4 productos del catálogo de **Obsidian** y 1 usuario demo (ID `1`).

### 4. Levantar el Frontend

Clonar y ejecutar el cliente web desde el repositorio [proyecto-final-frontend-ecommerce-luis-herenu](https://github.com/TU_USUARIO/proyecto-final-frontend-ecommerce-luis-herenu) en el puerto `5500` (ya habilitado en `CorsConfig`).

---

## Endpoints de la API

### Categorías (`/api/categorias`)
| Método | Endpoint | Descripción | Código HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/categorias` | Lista todas las categorías | `200 OK` |
| `GET` | `/api/categorias/{id}` | Obtiene una categoría por ID | `200 OK` / `404` |
| `POST` | `/api/categorias` | Crea una nueva categoría | `201 Created` |
| `PUT` | `/api/categorias/{id}` | Actualiza una categoría | `200 OK` / `404` |
| `DELETE` | `/api/categorias/{id}` | Elimina una categoría | `204 No Content` |

### Productos (`/api/productos`)
| Método | Endpoint | Descripción | Código HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/productos` | Lista productos (filtros opcionales: `?categoriaId=`, `?nombre=`, `?precioMax=`) | `200 OK` |
| `GET` | `/api/productos/{id}` | Obtiene un producto por ID | `200 OK` / `404` |
| `POST` | `/api/productos` | Crea un nuevo producto | `201 Created` / `400` |
| `PUT` | `/api/productos/{id}` | Actualiza un producto existente | `200 OK` / `404` |
| `DELETE` | `/api/productos/{id}` | Elimina un producto | `204 No Content` |

### Usuarios y Pedidos (`/api/usuarios` y `/api/pedidos`)
| Método | Endpoint | Descripción | Código HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/usuarios` | Lista los usuarios registrados | `200 OK` |
| `POST` | `/api/usuarios` | Registra un usuario | `201 Created` |
| `GET` | `/api/usuarios/{id}/pedidos` | Historial de pedidos de un usuario | `200 OK` / `404` |
| `GET` | `/api/pedidos` | Lista todos los pedidos | `200 OK` |
| `GET` | `/api/pedidos/{id}` | Consulta un pedido por ID | `200 OK` / `404` |
| `POST` | `/api/pedidos` | Crea un pedido validando y descontando stock | `201 Created` / `400` |

### Ejemplos de Payload JSON

**Crear producto (`POST /api/productos`):**
```json
{
  "nombre": "Corazón de Cristal Carmesí",
  "descripcion": "Dije de cristal rojo facetado con engarce gótico.",
  "precio": 24500.00,
  "stock": 12,
  "categoriaId": 1,
  "imagenUrl": "[https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?auto=format&fit=crop&w=600&q=80](https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?auto=format&fit=crop&w=600&q=80)"
}
```

**Realizar pedido (`POST /api/pedidos`):**
```json
{
  "usuarioId": 1,
  "itemsPedido": [
    { "productoId": 1, "cantidad": 2 },
    { "productoId": 4, "cantidad": 1 }
  ]
}
```

---

## Autor

**Luis Marcelo Hereñú**