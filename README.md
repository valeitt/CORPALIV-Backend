# CORPALIV Backend

Backend de CORPALIV construido con **Spring Boot** y **Docker Compose**. Expone una API REST con autenticación JWT para la aplicación Android del proyecto.

Repositorio: <https://github.com/valeitt/CORPALIV-Backend>

---

## 1. Arquitectura

| Servicio | Módulo fuente | Puerto | Responsabilidad |
|---|---|---:|---|
| `api-gateway` | `api-gateway` | 8080 | Punto de entrada, rutas y validación JWT |
| `ms-admin` | `auth-service` | 8081 | Registro, login y emisión de JWT |
| `ms-contenidos` | `cliente-service` | 8082 | Programas, productos y historias de impacto |
| `ms-vinculacion` | `compra-service` | 8083 | Contacto y solicitudes de colaboración |

MySQL **no está incluido en el Compose**: se reutiliza el contenedor local `corpaliv-mysql`.

---

## 2. Requisitos

- Docker Desktop
- Java 21 (funciona el JBR incluido en Android Studio)
- Maven Wrapper incluido en cada módulo (`mvnw.cmd`)
- MySQL 8 en el contenedor `corpaliv-mysql`

Si necesitas crear MySQL:

```powershell
docker run -d --name corpaliv-mysql `
  -e MYSQL_ROOT_PASSWORD=root `
  -p 3306:3306 mysql:8.0

docker exec corpaliv-mysql mysql -uroot -proot -e `
  "CREATE DATABASE IF NOT EXISTS bd_users; CREATE DATABASE IF NOT EXISTS bd_cliente; CREATE DATABASE IF NOT EXISTS bd_compra;"
```

Las bases de datos usadas son:

- `bd_users`
- `bd_cliente`
- `bd_compra`

Usuario MySQL: `root` / contraseña `root`.

---

## 3. Levantar el backend

Desde la raíz de este repositorio:

```powershell
docker compose up --build
```

Para verificar:

```powershell
docker compose ps
curl http://localhost:8080/api/programas
```

Los contenedores quedan en:

- `http://localhost:8080` → gateway
- `http://localhost:8081` → ms-admin
- `http://localhost:8082` → ms-contenidos
- `http://localhost:8083` → ms-vinculacion

Si se cambia código Java, reconstruir el JAR y recrear el contenedor correspondiente, por ejemplo:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
Push-Location auth-service
.\mvnw.cmd -B -q clean package -DskipTests
Pop-Location

docker compose up -d --build ms-admin
```

---

## 4. Autenticación

Algoritmo: **HS256**. Clave secreta compartida por gateway y servicios:

```text
esta_es_mi_compleja_clave_secreta
```

Duración del token: **1 hora**.

### Registrar usuario

```http
POST /auth/register
Content-Type: application/json
```

```json
{
  "email": "persona@corpaliv.cl",
  "password": "Clave123!"
}
```

Los usuarios nuevos se crean con rol `USER`.

### Iniciar sesión

```http
POST /auth/login
Content-Type: application/json
```

```json
{
  "email": "admin@corpaliv.cl",
  "password": "Admin123!"
}
```

Respuesta:

```json
{
  "status": "ok",
  "token": "<JWT>",
  "role": "ADMIN"
}
```

El JWT incluye:

```json
{
  "sub": "admin@corpaliv.cl",
  "role": "ADMIN",
  "iat": 1795753957,
  "exp": 1795757557
}
```

Para llamar a un endpoint protegido:

```http
Authorization: Bearer <JWT>
```

---

## 5. Endpoints principales

Todos se acceden por el gateway en el puerto `8080`.

| Método | Ruta | Autenticación | Descripción |
|---|---|---|---|
| `POST` | `/auth/register` | Pública | Crear usuario |
| `POST` | `/auth/login` | Pública | Obtener JWT y rol |
| `GET` | `/api/programas` | Pública | Listar programas; filtro `?q=` |
| `POST/PUT/DELETE` | `/api/programas/**` | JWT | Administrar programas |
| `GET` | `/api/productos` | Pública | Listar productos; filtro `?q=` |
| `POST/PUT/DELETE` | `/api/productos/**` | JWT | Administrar productos |
| `GET` | `/api/historias` | Pública | Listar historias; filtro `?q=` |
| `POST/PUT/DELETE` | `/api/historias/**` | JWT | Administrar historias |
| `POST` | `/api/contacto` | Pública | Enviar mensaje de contacto |
| `GET` | `/api/contacto` | JWT | Listar mensajes |
| `POST` | `/api/solicitudes` | Pública | Crear solicitud de colaboración |
| `GET` | `/api/solicitudes` | JWT | Listar solicitudes |
| `PATCH` | `/api/solicitudes/{id}/estado` | JWT | Cambiar estado |

Ejemplo de cambio de estado:

```http
PATCH /api/solicitudes/2/estado
Authorization: Bearer <JWT>
Content-Type: application/json
```

```json
{
  "estado": "EN_REVISION"
}
```

Flujo válido:

```text
RECIBIDA → EN_REVISION → ACEPTADA
RECIBIDA → DESCARTADO
EN_REVISION → DESCARTADO
```

---

## 6. Datos de prueba e inicialización

El usuario administrador es:

```text
admin@corpaliv.cl / Admin123!
```

En una instalación nueva las tablas se crean solas, pero **los datos no**. Si clonas solo este repositorio, levanta el backend una vez y ejecuta este SQL:

```sql
USE bd_users;
INSERT IGNORE INTO users (email, password, role) VALUES
('admin@corpaliv.cl', '664819d8c5343676c9225b5ed00a5cdc6f3a1ff3', 'ADMIN');

USE bd_cliente;
INSERT INTO programas (titulo, descripcion, categoria, imagen_url) VALUES
('Escuela Especial Jan Van Dijk', 'Educación inclusiva para niños y jóvenes con discapacidad múltiple.', 'Educación', NULL),
('Red de Inclusión Sociolaboral Alba Lab', 'Formación y empleo inclusivo.', 'Trabajo', NULL);

INSERT INTO productos_catalogo (nombre, descripcion, categoria, precio, imagen_url) VALUES
('Taller de inclusión', 'Taller formativo para personas con discapacidad.', 'Taller', 0, NULL),
('Apoyo sociolaboral', 'Acompañamiento para inserción laboral.', 'Apoyo', 0, NULL);

INSERT INTO historias_impacto (titulo, persona, descripcion, imagen_url, fecha) VALUES
('Una historia de inclusión', 'Estudiante de la Escuela Jan Van Dijk', 'Avance en su aprendizaje.', NULL, '2026-11-27'),
('Primer empleo inclusivo', 'Participante de Alba Lab', 'Inserción laboral lograda.', NULL, '2026-11-27');

USE bd_compra;
INSERT INTO contactos (nombre, email, asunto, mensaje, fecha) VALUES
('Valentina', 'vale@corpaliv.cl', 'Consulta', 'Quisiera saber más sobre CORPALIV.', '2026-11-27');

INSERT INTO solicitudes_colaboracion (nombre, email, telefono, organizacion, tipo, mensaje, estado, fecha) VALUES
('Diego', 'diego@corpaliv.cl', '123456789', 'Corporación', 'Donación', 'Quiero colaborar.', 'RECIBIDA', '2026-11-27');
```

El script `INICIAR.bat` del repositorio `CORPALIV-App` hace esto automáticamente usando su archivo `semilla.sql`.

Para consultar el rol en MySQL:

```powershell
docker exec corpaliv-mysql mysql -uroot -proot -D bd_users -e "SELECT id, email, role FROM users;"
```

---

## 7. Pruebas

Ejecutar pruebas unitarias de los cambios principales:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'

Push-Location auth-service
.\mvnw.cmd -B test -Dtest=JwtServiceTest
Pop-Location

Push-Location compra-service
.\mvnw.cmd -B test -Dtest=SolicitudColaboracionServiceTest
Pop-Location

Push-Location cliente-service
.\mvnw.cmd -B test -Dtest=ProgramaServiceTest
Pop-Location
```

Qué cubren:

- `JwtServiceTest`: `sub`, claim `role`, rol por defecto y token inválido.
- `SolicitudColaboracionServiceTest`: estado inicial, transiciones válidas e inválidas.
- `ProgramaServiceTest`: búsqueda por título, descripción y categoría.

---

## 8. Notas

- El proyecto funciona **solo en local**; no usa AWS.
- La app Android se conecta desde el emulador usando `http://localhost:8080` con `adb reverse tcp:8080 tcp:8080`.
- Los módulos de ejemplo del template original fueron retirados; el flujo CORPALIV usa únicamente los cuatro servicios descritos arriba.
