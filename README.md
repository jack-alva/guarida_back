##  Levantar con Docker

```bash
# Construir e iniciar todos los servicios en segundo plano
docker compose up -d --build

# Solo la base de datos (para desarrollo local)
docker compose up -d mysql
```

Compose publica el backend en `http://localhost:8080` y MySQL en el puerto local `3307` (el servicio sigue escuchando en `3306` dentro de Docker). La base de datos se mantiene en un volumen aunque se detengan los contenedores.

Comprueba el estado y revisa los registros con:

```bash
docker compose ps
docker compose logs -f backend
```

MySQL debe aparecer como `healthy` y el backend como `Up`. Para apagar los servicios sin borrar los datos locales:

```bash
docker compose down
```

## Probar conexión, registro e inicio de sesión

Con los servicios levantados, abre `http://localhost:4200/test-conexion` en Angular y pulsa **Probar conexión**. También puedes consultar el backend directamente:

```bash
curl http://localhost:8080/api/test/conexion
```

La respuesta correcta incluye `"api":"conectada"` y `"baseDatos":"conectada"`. El endpoint ejecuta una consulta sencilla a MySQL, por lo que verifica ambos enlaces.

Para probar autenticación desde PowerShell, usa un correo nuevo:

```powershell
$correo = "prueba+$([guid]::NewGuid().ToString('N').Substring(0, 8))@ejemplo.test"
$registro = @{
  nombre = 'Prueba'
  apellido = 'Desarrollo'
  correo = $correo
  password = 'Prueba1234'
} | ConvertTo-Json

Invoke-RestMethod -Uri 'http://localhost:8080/api/auth/register' `
  -Method Post -ContentType 'application/json' -Body $registro

$login = @{ correo = $correo; password = 'Prueba1234' } | ConvertTo-Json
Invoke-RestMethod -Uri 'http://localhost:8080/api/auth/login' `
  -Method Post -ContentType 'application/json' -Body $login
```

Ambas respuestas deben incluir un token JWT y el rol `CLIENTE`. La cuenta de prueba queda guardada en la base local; puedes usar otro correo o borrarla desde MySQL cuando termines.

La tabla `usuario` guarda el resultado BCrypt de la contraseña, nunca la contraseña original. Para crear opcionalmente un administrador inicial, define `BOOTSTRAP_ADMIN_EMAIL` y `BOOTSTRAP_ADMIN_PASSWORD` en el entorno antes de iniciar Compose; deben definirse juntos.

## Compilar el backend sin Docker

El proyecto está configurado para Java 17. En una terminal con Java 17 y Maven disponibles, ejecuta desde esta carpeta:

```bash
mvn -DskipTests clean package
```

Para ejecutar Spring Boot directamente en el equipo mientras MySQL corre en Docker, inicia la base de datos y configura las variables de conexión desde PowerShell:

```powershell
docker compose up -d mysql
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://localhost:3307/repuestos_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true'
$env:SPRING_DATASOURCE_USERNAME = 'repuestos_user'
$env:SPRING_DATASOURCE_PASSWORD = 'repuestos_pass'
mvn spring-boot:run
```

Esta opción requiere Java 17 seleccionado en `JAVA_HOME`; el contenedor de Docker ya usa esa versión al compilar y ejecutar el backend.

## Levantar sin Docker (desarrollo local)

1. Tener MySQL corriendo en `localhost:3306`
2. Crear la base de datos: `CREATE DATABASE repuestos_db;`
3. Configurar credenciales en `application.properties`
4. Ejecutar:

```bash
./mvnw spring-boot:run
```

## Endpoints API

| Método | Endpoint | Acceso | Descripción |
|--------|----------|--------|-------------|
| POST | `/api/auth/login` | Público | Login |
| POST | `/api/auth/register` | Público | Registro |
| GET | `/api/productos` | Público | Listar productos |
| GET | `/api/categorias` | Público | Listar categorias |
| POST | `/api/productos` | TRABAJADOR/ADMIN | Crear producto |
| PUT | `/api/productos/{id}` | TRABAJADOR/ADMIN | Actualizar producto |
| DELETE | `/api/productos/{id}` | TRABAJADOR/ADMIN | Eliminar producto |
| GET | `/api/proformas` | Autenticado | Listar proformas |
| POST | `/api/proformas` | Autenticado | Crear proforma |
| PATCH | `/api/proformas/{id}/estado` | TRABAJADOR/ADMIN | Cambiar estado |
| GET | `/api/proveedores` | TRABAJADOR/ADMIN | Listar proveedores |

## Tecnologías

- Java 17
- Spring Boot 3.3
- Spring Security + JWT (JJWT 0.12.5)
- Spring Data JPA + Hibernate
- MySQL 8.0
- Lombok
- Docker + Docker Compose

## Roles de Usuario

- `ROLE_USUARIO` - Cliente que puede ver catálogo y gestionar sus proformas
- `ROLE_TRABAJADOR` - Empleado que gestiona productos, proveedores y proformas
- `ROLE_ADMIN` - Acceso total
