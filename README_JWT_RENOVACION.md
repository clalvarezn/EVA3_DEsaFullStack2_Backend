# Renovación segura de JWT - LevelUp Gaming

## Duraciones

- JWT de acceso: 900 segundos (15 minutos).
- Duración máxima de la sesión: 28.800 segundos (8 horas desde el inicio de sesión).
- El token de renovación se rota en cada renovación y su valor en claro nunca se almacena en MongoDB; solo se almacena su hash SHA-256.

## Endpoints

### Iniciar sesión
`POST /api/auth/login`

```json
{"correo":"admin@ejemplo.cl","password":"..."}
```

Devuelve `token`, `refreshToken`, `correo`, `rol`, `expiresIn`, `sessionExpiresIn` y `sessionExpiresAt`.

### Renovar acceso
`POST /api/auth/refresh`

```json
{"refreshToken":"<token de renovación vigente>"}
```

Devuelve un nuevo JWT de acceso y un nuevo token de renovación. El token de renovación anterior queda invalidado. La hora límite original de la sesión no se extiende; la sesión finaliza como máximo ocho horas después del login.

### Cerrar sesión
`POST /api/auth/logout`

```json
{"refreshToken":"<token de renovación vigente>"}
```

Revoca el token de renovación almacenado. Devuelve HTTP 204.

## Variables de configuración

```properties
app.jwt.expiration-seconds=900
app.auth.session-duration-seconds=28800
```

Se conserva `JWT_SECRET` como variable de entorno (mínimo 32 bytes). No se debe guardar el secreto ni los tokens en el repositorio.

## Consideraciones

- Los endpoints `/refresh` y `/logout` no requieren JWT de acceso porque se autentican mediante el token de renovación opaco.
- Los endpoints protegidos continúan exigiendo el JWT de acceso en `Authorization: Bearer ...`.
- Se almacena un único token de renovación activo por usuario; un nuevo inicio de sesión invalida el anterior.
- Si el usuario está inactivo, la renovación es rechazada.
