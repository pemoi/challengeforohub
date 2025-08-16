# Foro Hub — API REST (Spring Boot 3 + JWT)

API de un **foro** centrada en *tópicos* con CRUD, seguridad **JWT**, persistencia con **JPA/Hibernate** y perfiles para **H2** (dev) y **PostgreSQL** (docker).  
Incluye migraciones **Flyway** y documentación **OpenAPI/Swagger**.

---

## 📦 Stack
- Java 21, Maven
- Spring Boot 3.3 (Web, Security, Validation, Data JPA)
- JWT (jjwt)
- H2 (dev) y PostgreSQL (prod)
- Flyway (migraciones SQL para prod)
- Springdoc OpenAPI (Swagger UI)

---

## ✅ Requisitos previos
- **Java 21** (`java -version`)
- **Maven 3.9+** (`mvn -version`)
- **Docker** (solo si deseas correr PostgreSQL con docker-compose)

---

## 🚀 Ejecutar en desarrollo (perfil por defecto, H2 en memoria)
```bash
mvn spring-boot:run
```
- **API**: http://localhost:8080  
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html  
- **H2 Console**: http://localhost:8080/h2-console  
  - JDBC URL: `jdbc:h2:mem:forohub`  
  - User: `sa` | Password: *(vacío)*

> Se cargan datos semilla al iniciar:  
> Usuario admin → **email**: `admin@foro.com`, **password**: `admin123`  
> Cursos: “Java y Spring”, “HTTP en la web”.

---

## 🐘 Ejecutar con PostgreSQL (docker) + Flyway
1) Levanta la base de datos:
```bash
docker compose up -d
```
2) Inicia la app con el perfil `postgres`:
```bash
SPRING_PROFILES_ACTIVE=postgres mvn spring-boot:run
```
- JDBC: `jdbc:postgresql://localhost:5432/forohub` (user: `forouser`, pass: `foropass`)  
- **Flyway** aplicará la migración `V1__init.sql` automáticamente.

> Cambia la **clave JWT** y tiempos de expiración en `src/main/resources/application*.yml` (`app.jwt.secret` en base64).

---

## 🔐 Autenticación y autorización (JWT)
- Endpoint de login: `POST /auth/login`
- Debes enviar `email` y `password`. La respuesta incluye `token` y `type="Bearer"`.
- Para las rutas protegidas, agrega el encabezado:
  - `Authorization: Bearer <token>`

### Ejemplo (login)
```bash
curl -X POST http://localhost:8080/auth/login   -H "Content-Type: application/json"   -d '{"email":"admin@foro.com","password":"admin123"}'
```

Respuesta:
```json
{ "token": "<jwt>", "type": "Bearer" }
```

---

## 🧩 Endpoints principales

### 1) Listar tópicos (público)
```
GET /topicos?page=0&size=10&sort=createdAt,desc
```

### 2) Ver detalle (público)
```
GET /topicos/{id}
```

### 3) Crear tópico (requiere JWT)
```
POST /topicos
Content-Type: application/json
Authorization: Bearer <token>

{
  "idUsuario": 1,
  "titulo": "Error validación HTTP",
  "mensaje": "Error al ejecutar una requisición",
  "nombreCurso": "HTTP en la web"
}
```
- Respuesta `201 Created` con el tópico creado.

### 4) Actualizar tópico (requiere JWT)
```
PUT /topicos/{id}
Content-Type: application/json
Authorization: Bearer <token>

{
  "titulo": "Nuevo título (opcional)",
  "mensaje": "Nuevo mensaje (opcional)",
  "status": "CLOSED",                // OPEN | CLOSED | ARCHIVED
  "nombreCurso": "Java y Spring"     // opcional
}
```

### 5) Eliminar tópico (borrado lógico, requiere JWT)
```
DELETE /topicos/{id}
Authorization: Bearer <token>
```

---

## 🧪 Probar con cURL (atajos)

**Crear** (tras login)
```bash
curl -X POST http://localhost:8080/topicos   -H "Authorization: Bearer $TOKEN"   -H "Content-Type: application/json"   -d '{"idUsuario":1,"titulo":"Error validación HTTP","mensaje":"Error al ejecutar una requisición","nombreCurso":"HTTP en la web"}'
```

**Listar**
```bash
curl http://localhost:8080/topicos
```

**Detalle**
```bash
curl http://localhost:8080/topicos/1
```

**Actualizar**
```bash
curl -X PUT http://localhost:8080/topicos/1   -H "Authorization: Bearer $TOKEN"   -H "Content-Type: application/json"   -d '{"status":"CLOSED"}'
```

**Eliminar**
```bash
curl -X DELETE http://localhost:8080/topicos/1   -H "Authorization: Bearer $TOKEN"
```

---

## 🗂️ Estructura relevante
```
src/main/java/com/alura/forohub
├── api
│   ├── AuthController.java
│   ├── TopicController.java
│   └── dto/ (DTOs de requests/responses)
├── config/ (seguridad, seed, UserDetailsService)
├── domain/
│   ├── topic/ (entidad, repo, servicio, enum status)
│   ├── user/ (entidad, repo, enum role)
│   └── course/ (entidad, repo)
└── security/jwt/ (servicio y filtro JWT)
src/main/resources
├── application.yml (H2)
├── application-postgres.yml (PostgreSQL + Flyway)
└── db/migration/V1__init.sql
```

---

## 🧱 Errores comunes
- **403 Forbidden** al crear/actualizar/eliminar → falta `Authorization: Bearer <token>` o token inválido.
- **401 Unauthorized** → credenciales de login incorrectas.
- **400 Bad Request** → validación de campos (`@NotBlank`, etc.).
- **404 Not Found** → id inexistente o tópico eliminado lógicamente.
- **Clave JWT inválida** → cambia `app.jwt.secret` por una base64 de 256 bits.

---

## 🛠️ Build & empaquetado
```bash
mvn -DskipTests package
java -jar target/foro-hub-0.0.1-SNAPSHOT.jar
```

---

## 📜 Licencia
MIT — Haz locuras, pero con responsabilidad 😉
