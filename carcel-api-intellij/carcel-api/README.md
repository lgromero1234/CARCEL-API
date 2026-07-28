# API REST - Sistema de Gestión Carcelaria

Proyecto académico desarrollado con Spring Boot, MySQL y Spring Data JPA.

## Requisitos

- Java 17
- IntelliJ IDEA
- MySQL 8+
- Maven (IntelliJ puede usar Maven Wrapper si se agrega)

## Abrir el proyecto

1. Descargar y descomprimir el ZIP.
2. Abrir IntelliJ IDEA.
3. Seleccionar **Open** y elegir la carpeta `carcel-api`.
4. Esperar a que Maven descargue las dependencias.
5. Configurar MySQL.
6. Crear la base de datos:
   `CREATE DATABASE carcel_db;`
7. Abrir `src/main/resources/application.properties`.
8. Cambiar `TU_PASSWORD` por la contraseña de MySQL.
9. Ejecutar `CarcelApiApplication`.

## Arquitectura

- Controller: endpoints REST.
- Service: lógica de negocio.
- Repository: acceso a datos mediante JPA.
- Model: entidades `Pabellon` e `Interno`.
- DTO: objetos de entrada y salida.
- Exception: manejo global de errores.

## Relación

Un pabellón puede tener muchos internos:

`Pabellon 1 ---- N Internos`

## Endpoints

### Pabellones

- GET `http://localhost:8080/api/pabellones`
- GET `http://localhost:8080/api/pabellones/{id}`
- POST `http://localhost:8080/api/pabellones`
- PUT `http://localhost:8080/api/pabellones/{id}`
- DELETE `http://localhost:8080/api/pabellones/{id}`

### Internos

- GET `http://localhost:8080/api/internos`
- GET `http://localhost:8080/api/internos/{id}`
- POST `http://localhost:8080/api/internos`
- PUT `http://localhost:8080/api/internos/{id}`
- DELETE `http://localhost:8080/api/internos/{id}`

## JSON para POST de Pabellón

```json
{
  "nombre": "Pabellón D",
  "capacidad": 120,
  "tipo": "Seguridad Media"
}
```

## JSON para POST de Interno

```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "documento": "1000123456",
  "delito": "Hurto calificado",
  "fechaIngreso": "2026-07-28",
  "estado": "ACTIVO",
  "pabellonId": 1
}
```

## JSON para PUT de Interno

```json
{
  "nombre": "Juan Carlos",
  "apellido": "Pérez",
  "documento": "1000123456",
  "delito": "Hurto agravado",
  "fechaIngreso": "2026-07-28",
  "estado": "TRASLADADO",
  "pabellonId": 2
}
```

## Pruebas Postman

Usar `Content-Type: application/json`.

Probar:
1. POST para crear.
2. GET para listar.
3. GET /{id} para consultar uno.
4. PUT /{id} para actualizar.
5. DELETE /{id} para eliminar.

## Base de datos

La aplicación utiliza `spring.jpa.hibernate.ddl-auto=update`, por lo que JPA crea/actualiza las tablas automáticamente al iniciar.

El archivo `database/carcel_db.sql` contiene datos iniciales opcionales. Ejecutarlo después de crear la base de datos y después de que Hibernate haya creado las tablas.

## Nota

Antes de ejecutar la aplicación, es obligatorio configurar la contraseña de MySQL en `application.properties`.
