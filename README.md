# API Películas

Esta es una API REST desarrollada con Spring Boot para gestionar películas, usuarios, comentarios y valoraciones. Utiliza MongoDB como base de datos documental.

## Tecnologías Utilizadas

- **Java**: Versión 21
- **Spring Boot**: Versión 3.2.3
- **MongoDB**: Base de datos NoSQL
- **Lombok**: Para reducir código boilerplate
- **Maven**: Gestión de dependencias y construcción del proyecto

## Configuración

La aplicación se ejecuta en el puerto 8080 y se conecta a una base de datos MongoDB local en `mongodb://localhost:27017/peliculasdb`.

### Requisitos Previos

- Java 21 instalado
- MongoDB corriendo en localhost:27017
- Maven instalado

### Instalación y Ejecución

1. Clona o descarga el proyecto.
2. Navega al directorio raíz del proyecto.
3. Ejecuta el comando para compilar y ejecutar:

   ```bash
   mvn spring-boot:run
   ```

   O usando el wrapper de Maven:

   ```bash
   ./mvnw spring-boot:run
   ```

   En Windows:

   ```cmd
   mvnw.cmd spring-boot:run
   ```

## Estructura del Proyecto

- **controllers/**: Controladores REST para manejar las peticiones HTTP.
- **services/**: Lógica de negocio.
- **repositories/**: Interfaces para acceder a la base de datos.
- **model/**: Entidades del dominio (Pelicula, Usuario, Comentario, Valoracion).
- **dto/**: Objetos de Transferencia de Datos para las respuestas y peticiones.

## Endpoints de la API

### Películas (`/api/peliculas`)

- **GET /api/peliculas**: Lista todas las películas.
- **GET /api/peliculas/{id}**: Obtiene una película por su ID.
- **POST /api/peliculas**: Crea una nueva película. Requiere un `PeliculaCreateDTO` en el body.
- **PUT /api/peliculas/{id}**: Actualiza una película existente. Requiere un `PeliculaCreateDTO` en el body.
- **DELETE /api/peliculas/{id}**: Elimina una película por su ID.
- **POST /api/peliculas/{id}/comentarios**: Añade un comentario a una película. Requiere un `ComentarioDTO` en el body.
- **POST /api/peliculas/{id}/valoraciones**: Añade una valoración a una película. Requiere un `ValoracionDTO` en el body.
- **GET /api/peliculas/{id}/media**: Obtiene la media de las valoraciones de una película.

### Usuarios (`/api/usuarios`)

- **GET /api/usuarios**: Lista todos los usuarios.
- **GET /api/usuarios/{id}**: Obtiene un usuario por su ID.
- **POST /api/usuarios**: Crea un nuevo usuario. Requiere un `UsuarioCreateDTO` en el body.
- **PUT /api/usuarios/{id}**: Actualiza un usuario existente. Requiere un `UsuarioCreateDTO` en el body.
- **DELETE /api/usuarios/{id}**: Elimina un usuario por su ID.

## Modelos de Datos

### Pelicula
- `id`: String (ID único)
- `titulo`: String
- `genero`: String
- `comentarios`: Lista de `Comentario`
- `valoraciones`: Lista de `Valoracion`

### Usuario
- `id`: String (ID único)
- `nombre`: String
- `email`: String
- `password`: String
- `fechaRegistro`: String
- `favoritas`: Lista de IDs de películas favoritas

### Comentario
- `usuarioId`: String (ID del usuario que comenta)
- `texto`: String

### Valoracion
- `usuarioId`: String (ID del usuario que valora)
- `puntuacion`: int (1-5, por ejemplo)

## DTOs

Los DTOs se utilizan para transferir datos entre el cliente y el servidor, asegurando que solo se envíen los campos necesarios.

- `PeliculaDTO`: Para respuestas de películas.
- `PeliculaCreateDTO`: Para crear/actualizar películas.
- `UsuarioDTO`: Para respuestas de usuarios.
- `UsuarioCreateDTO`: Para crear/actualizar usuarios.
- `ComentarioDTO`: Para añadir comentarios.
- `ValoracionDTO`: Para añadir valoraciones.

## Pruebas

El proyecto incluye pruebas unitarias en el directorio `test/`. Para ejecutar las pruebas:

```bash
mvn test
```

## Contribución

Este proyecto es una tarea académica. Para contribuciones, por favor contacta al autor.

## Autor

Desarrollado por María del Carmen Álvarez como parte de la Unidad 4: Bases de Datos Documentales en el módulo de Acceso a Datos (DAM).
