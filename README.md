# Eval Final — Gestión de estudiantes UNCP

Primera versión del proyecto de la práctica final de Desarrollo de Aplicaciones Web. Incluye backend en Java con Spring Boot, Spring Security/JWT, Spring Data JPA y MySQL; y frontend con React, Vite y Axios. La pantalla de acceso permite mostrar u ocultar la contraseña. La tabla permite abrir la ficha de cada estudiante. También puedes buscar y filtrar por carrera, ordenar las columnas, editar, eliminar, recorrer los resultados en páginas de 10, 25 o 50 registros y exportar a CSV todos los resultados filtrados.

## Requisitos

- Java 21
- Maven 3.6.3 o posterior
- Node.js 22.12 o posterior y npm
- Docker Desktop para iniciar MySQL con el comando incluido, o una instancia MySQL 8 compatible

## Ejecutar en VS Code

1. Abre la carpeta raíz **Eval-Final** en VS Code.
2. En una terminal de VS Code ejecuta `docker compose up -d` para iniciar MySQL.
3. En otra terminal: `cd backend` y luego `mvn spring-boot:run`. El API estará en http://localhost:8080.
4. En otra terminal: `cd frontend`, `npm install` y `npm run dev`. Abre http://localhost:5173.
5. Crea tu cuenta desde la pantalla inicial. Al registrarte, el frontend guarda el JWT en LocalStorage y lo envía al API en las siguientes peticiones.

La conexión MySQL del backend está definida en `backend/src/main/resources/application-mysql.yml`; el perfil `mysql` se activa por defecto. Puedes sustituir `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` con variables de entorno. El detalle está en `backend/README.md`. Para cambiar el secreto JWT local, define `JWT_SECRET` con al menos 32 caracteres.

## Perfil de estudiante precargado

El formulario Nuevo estudiante inicia con los datos solicitados para Renzo Sebastián Hinojosa Yaranga, código 2022200419L, DNI 74137785, correo e_2022200419L@uncp.edu.pe y carrera Ingeniería de sistemas. Puedes modificarlos antes de registrar el estudiante. La base de datos empieza vacía.

## API disponible

| Método | Ruta | Acceso |
| --- | --- | --- |
| POST | /register | Público |
| POST | /login | Público |
| GET | /students | JWT |
| GET | /students/{id} | JWT |
| POST | /students | JWT |
| PUT | /students/{id} | JWT |
| DELETE | /students/{id} | JWT |

El API devuelve errores uniformes y detalla validaciones por campo. Las contraseñas se guardan con BCrypt. Código, DNI y correo del estudiante son únicos. Los cambios del esquema se aplican con Hibernate al iniciar.

## Estructura

- `backend/` — API Spring Boot y entidades JPA.
- `frontend/` — aplicación React/Vite, con exportación CSV de los resultados filtrados.
- `docker-compose.yml` — MySQL local con volumen persistente.

## Siguiente versión

Cada mejora puede guardarse como un commit independiente. En VS Code usa el panel Source Control o, desde la raíz del proyecto, `git add .` y `git commit -m "feat: descripción del cambio"`. El proyecto se prepara para el repositorio indicado por el autor; los cambios no se publican automáticamente.


