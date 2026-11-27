# CrediYa - Microservicio de Autenticación

Microservicio del reto **CrediYa** (Bootcamp Java). Por ahora tiene la **HU 1: Registrar usuarios en el sistema**.

## Tecnologías

- Java 21
- Spring Boot 4 con WebFlux (programación reactiva)
- Spring Data R2DBC
- H2 para desarrollo local y PostgreSQL con el perfil `postgres`
- Swagger (springdoc-openapi)
- JUnit 5, Mockito y StepVerifier para las pruebas

## Arquitectura hexagonal

```
src/main/java/co/com/crediya/autenticacion
├── domain                  -> el negocio, no depende de Spring
│   ├── model               -> Usuario
│   ├── exception           -> errores de negocio
│   └── port                -> UsuarioRepository (puerto de salida)
├── application
│   └── usecase             -> RegistrarUsuarioUseCase y ValidadorUsuario
└── infrastructure
    ├── entrypoint/rest     -> controlador, DTOs y manejo de errores
    ├── adapter/persistence -> adaptador R2DBC que implementa el puerto
    └── config              -> creación de beans y configuración de Swagger
```

El dominio y los casos de uso no conocen la base de datos ni HTTP. La infraestructura es la que se adapta al dominio.

## HU 1 - Registrar usuarios

`POST /api/v1/usuarios`

```json
{
  "nombres": "Laura",
  "apellidos": "Gomez Rios",
  "fecha_nacimiento": "1998-04-15",
  "direccion": "Calle 10 # 45-20, Medellin",
  "telefono": "3001234567",
  "correo_electronico": "laura.gomez@correo.com",
  "salario_base": 2500000
}
```

Reglas que se validan:

- `nombres`, `apellidos`, `correo_electronico` y `salario_base` son obligatorios.
- El correo debe tener formato válido y no puede estar registrado (se guarda en minúscula).
- El salario debe ser numérico y estar entre 0 y 15.000.000.
- El guardado es transaccional (`@Transactional`) y la tabla tiene el correo como `UNIQUE`.

Respuestas:

| Código | Cuándo |
|--------|--------|
| 201 | El usuario se registró |
| 400 | Faltan datos, el formato es incorrecto o el salario está fuera de rango |
| 404 / 405 | La ruta no existe o se usa otro método (por ejemplo GET) |
| 409 | El correo ya existe |
| 500 | Error inesperado (el usuario recibe un mensaje controlado) |

## Cómo ejecutarlo

```bash
./mvnw spring-boot:run
```

En Windows: `mvnw.cmd spring-boot:run`

- API: http://localhost:8080/api/v1/usuarios
- Swagger: http://localhost:8080/swagger-ui.html

Los datos quedan guardados en la carpeta `data/` (H2 en archivo).

Para usar PostgreSQL:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

Variables: `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`.

## Pruebas

```bash
./mvnw test
```

- `ValidadorUsuarioTest`: reglas de los campos.
- `RegistrarUsuarioUseCaseTest`: caso de uso con el repositorio simulado (Mockito).
- `UsuarioControllerTest`: el endpoint completo con base de datos en memoria.

## Ramas (gitflow)

- `main`: versión estable
- `develop`: integración
- `feature/HU-01-registrar-usuarios`: desarrollo de la HU 1
