# Módulo de Blogs - LevelUp Gaming

## Base de datos
Se utiliza una conexión MongoDB independiente a la base `levelup_blogs`, colección `blogs`. Configura `MONGODB_URI` igual que para los otros módulos; no se necesita una nueva variable.

## Endpoints
- `GET /api/blogs`: lista artículos publicados (público).
- `GET /api/blogs/{id}`: obtiene un artículo publicado (público).
- `GET /api/blogs/admin`: lista todos los artículos, incluidos borradores (solo ADMIN).
- `POST /api/blogs`: crea (solo ADMIN).
- `PUT /api/blogs/{id}`: actualiza (solo ADMIN).
- `DELETE /api/blogs/{id}`: elimina (solo ADMIN).

Los cuerpos de POST/PUT contienen `titulo`, `resumen`, `imagen` (URL HTTP/HTTPS), `contenido` y `publicado` (boolean).

## Artículos iniciales
Al arrancar, `BlogBootstrap` inserta los dos artículos de muestra si no encuentra ya un documento con el mismo título. Es idempotente por título; no borra ni sobrescribe contenido existente.

## Seguridad
Los endpoints públicos solo devuelven documentos publicados. Todas las operaciones administrativas, incluida la lista `/admin`, requieren JWT con rol ADMIN.
