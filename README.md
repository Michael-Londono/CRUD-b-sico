# Primer Proyecto Spring Boot - CRUD Usuarios

Proyecto listo para **crear, listar, actualizar y eliminar** (CRUD) usuarios con base de datos **MySQL**.

## Requisitos
- Java 17+
- Maven 3.9+
- MySQL 8.x

## Configuración de la BD
1. En MySQL, ejecuta `db/create_database.sql` (opcional; crea la BD y otorga permisos).
2. Ajusta tus credenciales en `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/primerproyecto?createDatabaseIfNotExist=true&serverTimezone=UTC
       username: root
       password: password
   ```

## Ejecutar
```bash
mvn spring-boot:run
```

## Endpoints
- `GET    /api/usuarios` — lista todos
- `GET    /api/usuarios/{id}` — obtiene uno
- `POST   /api/usuarios` — crea (body JSON con nombre, apellido, correo, clave)
- `PUT    /api/usuarios/{id}` — actualiza todos los campos
- `DELETE /api/usuarios/{id}` — elimina

### Ejemplos (curl)
```bash
curl -X POST http://localhost:8080/api/usuarios   -H "Content-Type: application/json"   -d '{"nombre":"Ana","apellido":"Ruiz","correo":"ana@correo.com","clave":"1234"}'

curl http://localhost:8080/api/usuarios

curl -X PUT http://localhost:8080/api/usuarios/1   -H "Content-Type: application/json"   -d '{"nombre":"Ana Maria","apellido":"Ruiz","correo":"ana@correo.com","clave":"abcd"}'

curl -X DELETE http://localhost:8080/api/usuarios/1
```

## Notas
- `ddl-auto: update` crea/actualiza las tablas automáticamente.
- La columna `correo` es única, con validación y restricción en la base de datos.
