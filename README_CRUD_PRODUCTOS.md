# LevelUp Gaming - CRUD inicial de productos

## Requisitos
- Java 21
- Maven Wrapper incluido
- Variable de entorno `MONGODB_URI` configurada con una URI de MongoDB Atlas que incluya `/levelup_productos` como base de datos.

No guardes credenciales en `application.properties` ni compartas la URI completa.

## Ejecutar en PowerShell
```powershell
$env:MONGODB_URI = 'TU_URI_DE_ATLAS_CON_LA_BASE_LEVELUP_PRODUCTOS'
.\mvnw.cmd spring-boot:run
```

## Endpoints
- `GET    /api/productos`
- `GET    /api/productos/{id}`
- `POST   /api/productos`
- `PUT    /api/productos/{id}`
- `DELETE /api/productos/{id}`
- `GET    /api/productos/stock-critico` (stock <= 3)

Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Ejemplo de producto (POST)
```json
{
  "nombre": "RTX Gaming Pro",
  "descripcion": "Tarjeta gráfica de alto rendimiento.",
  "precio": 599990,
  "imagen": "https://ejemplo.com/rtx.jpg",
  "detalle": "Potencia gráfica para jugar con gran calidad de imagen.",
  "categoria": "Hardware PC",
  "marca": "NVIDIA",
  "stock": 5
}
```

## Bases de datos separadas
Esta primera entrega utiliza exclusivamente `levelup_productos`. Las bases `levelup_usuarios` y `levelup_blogs` se incorporarán en sus respectivos módulos, con configuración independiente de acceso a MongoDB.

## Seguridad
La configuración de seguridad de esta primera etapa deja los endpoints abiertos para poder probar el CRUD. Es una configuración solo de desarrollo: antes de integrar el panel administrativo o publicar la aplicación debe reemplazarse por autenticación JWT y autorización por roles.

## Verificación
El entorno de ejecución de esta entrega no pudo descargar Maven 3.10.1 desde Maven Central, por lo que no fue posible ejecutar la compilación aquí. Ejecuta `.mvnw.cmd test` (sin el carácter de escape; usa `.mvnw.cmd test`) en tu equipo para validar con el Maven Wrapper.
