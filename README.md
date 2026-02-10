# 🛒 Productos API - Spring Boot CRUD

API REST desarrollada con **Spring Boot** que permite gestionar productos mediante operaciones CRUD (Crear, Consultar, Actualizar, Eliminar).  
Incluye arquitectura en capas, DTOs, validación de datos y manejo global de errores.

---

## 🚀 Tecnologías usadas

- Java 21+ (o la versión que uses)
- Spring Boot
- Spring Web (REST)
- Spring Data JPA
- Validation (Jakarta Validation)
- Lombok
- H2 Database (desarrollo)
- MySQL (producción / real)
- Maven

---

## 📌 Funcionalidades

✅ Crear producto  
✅ Obtener todos los productos  
✅ Obtener producto por ID  
✅ Actualizar producto  
✅ Eliminar producto  
✅ Validación con anotaciones (`@Valid`)  
✅ Manejo de errores con `@RestControllerAdvice`  
✅ Respuestas HTTP correctas (`200, 201, 204, 400, 404`)  

---

## 🏗️ Arquitectura del proyecto (en capas)

```
com.tuproyecto.productos
│
├── controller
├── service
│ └── impl
├── repository
├── model
├── dto
└── exception
```

---

## 📦 Endpoints

Base URL:
http://localhost:8080/api/productos


| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST   | `/api/productos` | Crear producto |
| GET    | `/api/productos` | Obtener todos |
| GET    | `/api/productos/{id}` | Obtener por ID |
| PUT    | `/api/productos/{id}` | Actualizar |
| DELETE | `/api/productos/{id}` | Eliminar |

---

## 🧪 Ejemplo JSON para crear producto

### POST `/api/productos`

```json
{
  "nombre": "Laptop Gamer",
  "descripcion": "Laptop potente para juegos",
  "precio": 15000,
  "cantidad": 10
}
```

---

Validaciones incluidas
  - Nombre obligatorio (mínimo 3 caracteres)
  - Descripción obligatoria
  - Precio obligatorio y positivo
  - Cantidad obligatoria y no negativa

 
Si algún campo falla, la API responde:
  - 400 Bad Request
  - JSON con errores por campo

---

⚙️ Configuración de Base de Datos
MySQL:

Crear base de datos:
```
    CREATE DATABASE productosdb;
```
Configurar:
```
    spring.datasource.url=jdbc:mysql://localhost:3306/productosdb?useSSL=false&serverTimezone=UTC
    spring.datasource.username=root
    spring.datasource.password=TU_PASSWORD
```

---

▶️ Cómo ejecutar el proyecto

1. Clonar el repositorio
```
git clone https://github.com/jmanuelvs/productos-api-springboot.git
cd TU_REPO
```
2. Ejecutar con Maven
```
mvn spring-boot:run
```

---

📌 Autor
Proyecto desarrollado por Juan Manuel Vazquez Santiago

📍 México 🇲🇽

💻 Backend Java / Spring Boot
