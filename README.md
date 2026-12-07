# Garage API

Autor/a: Ivan Kosolovskyy Fetsyk · 2º DAW · DWES · Proyecto 1

## Tema
API REST de un foro de amantes de los coches donde las personas registradas pueden publicar sus vehículos. El recurso principal son los **usuarios** (`User`) y el recurso secundario son los **coches** (`Car`); cada coche pertenece a un usuario a través de su `userId`.

## Cómo arrancarla
./mvnw spring-boot:run   (en PowerShell: .\mvnw.cmd spring-boot:run)
La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar (5 usuarios y 8 coches).

## Endpoints
| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | `/api/v1/users` | Lista todos los usuarios | 200 |
| GET | `/api/v1/users/{id}` | Obtiene un usuario por id | 200 · 404 |
| POST | `/api/v1/users` | Crea un usuario | 201 + `Location` · 409 |
| PUT | `/api/v1/users/{id}` | Reemplaza todos los datos de un usuario | 200 · 404 · 409 |
| DELETE | `/api/v1/users/{id}` | Borra un usuario | 204 · 404 · 409 |
| GET | `/api/v1/users/{id}/cars` | Lista los coches de un usuario | 200 · 404 |
| GET | `/api/v1/cars` | Lista todos los coches (filtro opcional `?category=SPORTS`) | 200 |
| GET | `/api/v1/cars/{id}` | Obtiene un coche por id | 200 · 404 |
| POST | `/api/v1/cars` | Publica un coche asignado a un usuario (`userId` en el cuerpo) | 201 + `Location` · 404 · 400 |
| DELETE | `/api/v1/cars/{id}` | Borra un coche | 204 · 404 |

## Reglas de negocio
- 404 cuando se consulta, modifica o borra un usuario o coche que no existe, o al crear un coche con un `userId` inexistente.
- 409 cuando se crea un usuario con un `username` que ya existe, cuando se modifica un usuario poniéndole el `username` de otro usuario, o cuando se intenta borrar un usuario que todavía tiene coches publicados.
- 400 cuando se crea un coche cuyo año (`year`) no está entre 1900 y 2026.

## Ampliaciones hechas
- Ninguna

## Decisiones
- Los modelos (`User` y `Car`) son `record` inmutables y los identificadores (`Long`) los generan los repositorios con `AtomicLong` y `ConcurrentHashMap` para que sean seguros frente a peticiones simultáneas y no se repitan al borrar.
- `CarResponse` incluye el campo `username` del propietario (que no existe en el modelo `Car`) para que el cliente no tenga que hacer una segunda petición a `/api/v1/users/{id}` y demostrar el uso de DTOs y mappers.
- En los datos de ejemplo, el usuario 5 (`diego_rally`) no tiene coches para poder probar directamente `DELETE /api/v1/users/5` con respuesta `204`.
