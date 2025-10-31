# README · Microservicio Laboratories (CRUD)

## 📌 Descripción
Microservicio para **gestionar laboratorios** (crear, listar, ver, actualizar y eliminar). Basado en tu código:

- `@RequestMapping("/api/labs")` como **ruta base** del controlador.
- `LaboratoryRepository extends JpaRepository<Laboratory, Long>`.
- Entidad `Laboratory` con campos observados: **id, name, address**.

## 🧱 Stack
- Java 17 · Spring Boot 3.x
- Spring Web · Spring Data JPA
- SQLite (archivo `.db`) u otra JDBC según `application.properties`


## 📚 Endpoints (rutas reales del controlador)

> **Base URL:** `/api/labs`

| Método | Ruta                 | Body (JSON)              | Respuesta (JSON)         | Descripción                |
|-------:|----------------------|--------------------------|--------------------------|----------------------------|
| GET    | `/api/labs`          | —                        | `[Laboratory]`           | Listar laboratorios        |
| GET    | `/api/labs/{id}`     | —                        | `Laboratory`             | Obtener por id             |
| POST   | `/api/labs`          | `Laboratory`             | `Laboratory` (creado)    | Crear laboratorio          |
| PUT    | `/api/labs/{id}`     | `Laboratory`             | `Laboratory` (actualizado) | Actualizar laboratorio   |
| DELETE | `/api/labs/{id}`     | —                        | `204 No Content`         | Eliminar laboratorio       |

### Esquema `Laboratory` (ejemplo)
```json
{
  "id": 1,
  "name": "Laboratorio Central",
  "address": "Av. Siempre Viva 123"
}
```

## ▶️ Ejecutar
```bash
mvn clean spring-boot:run
# o
./gradlew bootRun
```

## 🧪 Probar en Postman / curl

### Crear
```bash
curl -X POST http://localhost:8080/api/labs   -H "Content-Type: application/json"   -d '{ "name": "Lab Norte", "address": "Calle 1 #234" }'
```

### Listar
```bash
curl http://localhost:8080/api/labs
```

### Obtener por id
```bash
curl http://localhost:8080/api/labs/1
```

### Actualizar
```bash
curl -X PUT http://localhost:8080/api/labs/1   -H "Content-Type: application/json"   -d '{ "id": 1, "name": "Lab Norte (actualizado)", "address": "Calle 1 #234" }'
```

### Eliminar
```bash
curl -X DELETE http://localhost:8080/api/labs/1
```
