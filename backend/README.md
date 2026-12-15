# Backend — API de Eval Final

API REST construida con Java 21 y Spring Boot. El perfil predeterminado `mysql` está configurado en `src/main/resources/application.yml` y carga la conexión MySQL desde `src/main/resources/application-mysql.yml`.

## MySQL local con Docker Compose

Desde la carpeta raíz del proyecto, inicia el servidor de base de datos:

```powershell
docker compose up -d mysql
```

El servicio crea la base `eval_final` y el usuario local `eval_user`. El backend usa por defecto `jdbc:mysql://localhost:3306/eval_final`. La dependencia del driver `com.mysql:mysql-connector-j` está declarada con alcance runtime en `pom.xml`.

Luego, desde esta carpeta, inicia el API:

```powershell
mvn spring-boot:run
```

## Variables de entorno

Puedes reemplazar los valores de desarrollo antes de ejecutar Maven:

| Variable | Valor predeterminado | Uso |
| --- | --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/eval_final?... ` | URL JDBC de MySQL |
| `DB_USERNAME` | `eval_user` | Usuario de la base |
| `DB_PASSWORD` | `eval_password` | Contraseña de la base |
| `JWT_SECRET` | clave de desarrollo | Secreto JWT local |

En PowerShell, establece por ejemplo `$env:DB_URL`, `$env:DB_USERNAME` y `$env:DB_PASSWORD` antes de `mvn spring-boot:run`. Para activar otro perfil, define `SPRING_PROFILES_ACTIVE`; recuerda que ese perfil debe declarar su propia fuente de datos.

Hibernate mantiene las tablas de las entidades con `ddl-auto: update` al iniciar el backend. Esta configuración está pensada para desarrollo local.

## Consultar estudiante por ID

El endpoint protegido `GET /students/{id}` devuelve el estudiante solicitado. Si el identificador no existe, responde con HTTP 404. Envía el JWT en `Authorization: Bearer <token>`.

## Errores del API

Las validaciones, errores HTTP y conflictos de datos responden con JSON uniforme: fecha, estado HTTP, categoría, mensaje y, cuando corresponde, errores por campo. El frontend presenta los mensajes de validación al usuario.
