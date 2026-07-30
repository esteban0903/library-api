# Biblioteca Full Stack

Sistema de gestión bibliotecaria que permite administrar usuarios, libros, ejemplares y préstamos. Incluye un backend REST API desarrollado con Spring Boot y un frontend en React con interfaz moderna y responsive.

---

## Tecnologías utilizadas

### Backend
- Java 17
- Spring Boot 3.5.4
- Spring Data JPA
- Spring Validation
- SpringDoc OpenAPI
- Maven
- Lombok

### Frontend
- React 19
- Vite
- TypeScript
- Axios
- React Router DOM
- CSS Modules

### Base de datos
- PostgreSQL 17

### Docker
- Docker
- Docker Compose

## Características

- CRUD de usuarios.
- CRUD de libros.
- Gestión de ejemplares (agregar/eliminar por libro).
- Registro de préstamos con selección en dos pasos: libro → ejemplar.
- Devolución de préstamos.
- Búsqueda dinámica con autocompletado (SearchableSelect) en usuarios, libros y ejemplares.
- Fechas auto-calculadas: préstamo = hoy, devolución = hoy + 15 días (editables).
- Validaciones de backend y frontend (fechas futuras rechazadas, fechas de devolución > préstamo, etc.).
- Documentación Swagger.
- Frontend con componentes reutilizables.
- Docker.

---

## Arquitectura del proyecto

```
prueba/
├── pom.xml
├── Dockerfile
├── docker-compose.yml           # Backend + DB + Frontend
├── backend/
│   └── database/
│       └── library_backup.dump
├── src/
│   └── main/
│       ├── java/com/example/library/
│       │   ├── LibraryApplication.java
│       │   ├── config/
│       │   │   ├── OpenApiConfig.java
│       │   │   └── WebConfig.java
│       │   ├── controller/
│       │   │   ├── UsuarioController.java
│       │   │   ├── LibroController.java
│       │   │   └── PrestamoController.java
│       │   ├── domain/
│       │   │   ├── dto/
│       │   │   │   ├── CrearEjemplarRequest.java
│       │   │   │   ├── EjemplarResponse.java
│       │   │   │   ├── LibroRequest.java
│       │   │   │   ├── LibroResponse.java
│       │   │   │   ├── PrestamoRequest.java
│       │   │   │   ├── PrestamoResponse.java
│       │   │   │   ├── UsuarioRequest.java
│       │   │   │   └── UsuarioResponse.java
│       │   │   ├── entity/
│       │   │   │   ├── Ejemplar.java
│       │   │   │   ├── Libro.java
│       │   │   │   ├── Prestamo.java
│       │   │   │   └── Usuario.java
│       │   │   └── enums/
│       │   │       ├── EstadoEjemplar.java
│       │   │       └── EstadoPrestamo.java
│       │   ├── exception/
│       │   │   ├── ApiError.java
│       │   │   ├── BusinessException.java
│       │   │   ├── ResourceNotFoundException.java
│       │   │   └── GlobalExceptionHandler.java
│       │   ├── mapper/
│       │   │   ├── UsuarioMapper.java
│       │   │   ├── LibroMapper.java
│       │   │   └── PrestamoMapper.java
│       │   ├── repository/
│       │   │   ├── UsuarioRepository.java
│       │   │   ├── LibroRepository.java
│       │   │   ├── EjemplarRepository.java
│       │   │   └── PrestamoRepository.java
│       │   └── service/
│       │       ├── UsuarioService.java
│       │       ├── UsuarioServiceImpl.java
│       │       ├── LibroService.java
│       │       ├── LibroServiceImpl.java
│       │       ├── PrestamoService.java
│       │       └── PrestamoServiceImpl.java
│       └── resources/
│           └── application.yml
│
└── frontend/
    ├── package.json
    ├── vite.config.ts
    ├── tsconfig.json
    ├── index.html
    ├── Dockerfile
    ├── nginx.conf
    ├── .env.example
    └── src/
        ├── main.tsx
        ├── App.tsx
        ├── index.css
        ├── api/
        │   └── apiClient.ts
        ├── types/
        │   ├── Usuario.ts
        │   ├── Libro.ts
        │   ├── Ejemplar.ts
        │   └── Prestamo.ts
        ├── services/
        │   ├── usuarioService.ts
        │   ├── libroService.ts
        │   └── prestamoService.ts
        ├── components/
        │   ├── Navbar.tsx
        │   ├── Navbar.module.css
        │   ├── Layout.tsx
        │   ├── Layout.module.css
        │   ├── Table.tsx
        │   ├── Table.module.css
        │   ├── Button.tsx
        │   ├── Button.module.css
        │   ├── Modal.tsx
        │   ├── Modal.module.css
        │   ├── Input.tsx
        │   ├── Input.module.css
        │   ├── ConfirmDialog.tsx
        │   ├── ConfirmDialog.module.css
        │   ├── SearchableSelect.tsx
        │   ├── SearchableSelect.module.css
        │   ├── EjemplaresModal.tsx
        │   ├── EjemplaresModal.module.css
        │   ├── Loading.tsx
        │   └── Loading.module.css
        └── pages/
            ├── UsuariosPage.tsx
            ├── UsuariosPage.module.css
            ├── UsuariosForm.tsx
            ├── LibrosPage.tsx
            ├── LibrosPage.module.css
            ├── LibrosForm.tsx
            ├── PrestamosPage.tsx
            └── PrestamosPage.module.css
```

---

## Variables de entorno

Antes de ejecutar, copiar los archivos de ejemplo y ajustar si es necesario:

```bash
# Backend / Docker
cp .env.example .env

# Frontend
cp frontend/.env.example frontend/.env
```

> Los archivos `.env` están en `.gitignore` y **no** se suben al repositorio.  
> El `.env.example` contiene los valores por defecto para desarrollo local.

### Backend (`application.yml`)

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `SERVER_PORT` | `8080` | Puerto del servidor |
| `DB_URI` | `jdbc:postgresql://localhost:5432/library_db` | URI de conexión a PostgreSQL |
| `DB_USER` | `admin` | Usuario de base de datos |
| `DB_PASSWORD` | `admin` | Contraseña de base de datos |
| `DB_DRIVER` | `org.postgresql.Driver` | Clase del driver JDBC |
| `JPA_DDL_AUTO` | `update` | Estrategia DDL de Hibernate |
| `JPA_SHOW_SQL` | `false` | Mostrar SQL en consola |

### Frontend (`frontend/.env`)

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `VITE_API_URL` | `http://localhost:8080` | URL base de la API REST |

---

## Cómo ejecutar el proyecto

### Requisitos

- Docker y Docker Compose

### Pasos

```bash
# 1. Clonar ambos repositorios
git clone https://github.com/esteban0903/library-api.git
cd library-api
git clone https://github.com/esteban0903/library-frontend.git frontend

# 2. Configurar variables de entorno
cp .env.example .env
cp frontend/.env.example frontend/.env

# 3. Levantar todo el proyecto (PostgreSQL + Backend + Frontend)
docker compose up --build

# 4. Abrir en el navegador
#     Frontend: http://localhost
#     API:      http://localhost:8080
#     Swagger:  http://localhost:8080/swagger-ui/index.html
```

> Si se desea ejecutar sin Docker, iniciar PostgreSQL con `docker compose up -d db`, luego `mvn spring-boot:run` para el backend y `cd frontend && npm install && npm run dev` para el frontend.

---

## Docker

El proyecto se levanta con un solo comando gracias al `docker-compose.yml` principal que incluye tres servicios:

```yaml
services:
  db:         # PostgreSQL 17
  app:        # Backend Spring Boot
  frontend:   # Frontend React con nginx
```

```bash
# Construir y levantar
docker compose up --build

# Ejecutar en segundo plano
docker compose up -d --build

# Ver logs
docker compose logs -f

# Detener
docker compose down
```

---

## API REST

Documentación interactiva disponible en:

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

### Usuarios — `/usuarios`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/usuarios` | Crear un nuevo usuario |
| `GET` | `/usuarios` | Listar todos los usuarios |
| `GET` | `/usuarios/{id}` | Buscar usuario por ID |
| `PUT` | `/usuarios/{id}` | Actualizar un usuario existente |
| `DELETE` | `/usuarios/{id}` | Eliminar un usuario |

### Libros — `/libros`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/libros` | Crear un nuevo libro |
| `GET` | `/libros` | Listar todos los libros |
| `GET` | `/libros/{id}` | Buscar libro por ID |
| `PUT` | `/libros/{id}` | Actualizar un libro existente |
| `DELETE` | `/libros/{id}` | Eliminar un libro |
| `GET` | `/libros/isbn/{isbn}/disponibles` | Cantidad de ejemplares disponibles |
| `GET` | `/libros/isbn/{isbn}/ejemplares` | Listar ejemplares disponibles por ISBN |
| `GET` | `/libros/ejemplares/disponibles` | Listar todos los ejemplares disponibles |
| `GET` | `/libros/{id}/ejemplares` | Listar todos los ejemplares de un libro |
| `POST` | `/libros/{id}/ejemplares` | Agregar un nuevo ejemplar a un libro |
| `DELETE` | `/libros/ejemplares/{ejemplarId}` | Eliminar un ejemplar (solo si está DISPONIBLE) |

### Préstamos — `/prestamos`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/prestamos` | Registrar un nuevo préstamo |
| `PUT` | `/prestamos/{id}/devolver` | Devolver un préstamo activo |
| `GET` | `/prestamos/usuario/{usuarioId}` | Listar préstamos de un usuario |
| `GET` | `/prestamos/libro/{isbn}` | Listar préstamos de un libro |

### Códigos de respuesta

| Código | Significado |
|--------|-------------|
| `200` | Éxito |
| `201` | Recurso creado |
| `204` | Eliminado exitosamente |
| `400` | Error de validación o regla de negocio |
| `404` | Recurso no encontrado |
| `409` | Conflicto (registros asociados) |
| `500` | Error interno del servidor |

---

## Reglas de negocio

1. **Préstamo único por libro:** Un usuario no puede tener dos préstamos activos del mismo libro.
2. **Vencimiento automático:** Al consultar préstamos, si uno está `ACTIVO` y su fecha de devolución ya pasó, cambia automáticamente a `VENCIDO`.
3. **Disponibilidad:** Un préstamo solo puede registrarse sobre un ejemplar `DISPONIBLE`. Al crearlo, el ejemplar pasa a `PRESTADO`. Al devolverlo, vuelve a `DISPONIBLE`.
4. **Email único:** No pueden existir dos usuarios con el mismo email.
5. **ISBN único:** No pueden existir dos libros con el mismo ISBN.
6. **Fechas no futuras:** La fecha de nacimiento del usuario, la fecha de publicación del libro y la fecha de préstamo no pueden ser posteriores a la fecha actual.
7. **Devolución posterior:** La fecha de devolución debe ser posterior a la fecha de préstamo.
8. **Ejemplar prestado no se elimina:** No se puede eliminar un ejemplar que está en estado `PRESTADO`.

---

## Datos de prueba

El archivo de respaldo se encuentra en:

```
backend/database/library_backup.dump
```

Para restaurar los datos de prueba:

```bash
docker exec -i library-db psql -U admin -d library_db < backend/database/library_backup.dump
```

Para generar un nuevo dump:

```bash
docker exec library-db pg_dump -U admin -d library_db > backend/database/library_backup.dump
```

---

## Notas

- Todas las configuraciones se manejan mediante variables de entorno para facilitar el despliegue.
- El frontend incluye un `nginx.conf` con soporte para SPA routing.
- La documentación OpenAPI se genera automáticamente con SpringDoc.
- El esquema de la base de datos se crea automáticamente mediante `ddl-auto: update`.
- Un solo comando (`docker compose up --build`) levanta PostgreSQL, el backend y el frontend.
- La interfaz usa `SearchableSelect` en formularios de préstamos y búsquedas: escribís y filtra dinámicamente.
- En la gestión de libros, desde el botón **Ejemplares** podés agregar o eliminar copias por libro.
