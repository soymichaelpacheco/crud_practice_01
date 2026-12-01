# Movie CRUD — Spring Boot

A Java web application for managing movies using Spring Boot, Spring Data JPA, MySQL and Thymeleaf. This practice demonstrates the Create, Read, Update and Delete (CRUD) operations using a layered MVC architecture.

## Prerequisites

- A Java JDK compatible with the project's Spring Boot version (check `pom.xml`).
- Maven or the included Maven Wrapper.
- MySQL (or the compatible local database server configured in your project).
- IntelliJ IDEA or another Java IDE.
- A running database server and access credentials.

## 1. Create the database

Run this SQL in MySQL Workbench, phpMyAdmin, or the MySQL command line:

```sql
CREATE DATABASE IF NOT EXISTS peliculas
    CHARACTER SET utf8mb4;

USE peliculas;

CREATE TABLE IF NOT EXISTS pelicula (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    director VARCHAR(100) NOT NULL,
    genero VARCHAR(50) NOT NULL,
    anio INT,
    duracion INT,
    calificacion DOUBLE
);
```

Optional sample records (run once):

```sql
INSERT INTO pelicula
(titulo, director, genero, anio, duracion, calificacion)
VALUES
('Interstellar', 'Christopher Nolan', 'Ciencia ficción', 2014, 169, 8.7),
('Inception', 'Christopher Nolan', 'Ciencia ficción', 2010, 148, 8.8),
('Titanic', 'James Cameron', 'Romance', 1997, 194, 7.9);

SELECT * FROM pelicula;
```

The `id` is generated automatically. Duration is measured in minutes and the example rating uses a 0–10 scale.

## 2. Maven dependencies

Use Maven and add these dependencies inside the `<dependencies>` section of `pom.xml`. Let your Spring Boot parent manage dependency versions.

```xml
<dependencies>
    <!-- Spring MVC: controllers and HTTP endpoints -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc</artifactId>
    </dependency>

    <!-- Spring Data JPA and Hibernate -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>

    <!-- MySQL database connection -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- HTML templates and forms -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
</dependencies>
```

For Spring Boot 3.x, use `spring-boot-starter-web` instead of `spring-boot-starter-webmvc`. The latter is appropriate for the Spring Boot 4.x setup used in this practice. Do not add both just to obtain MVC.

Optional: `spring-boot-starter-validation` for Bean Validation; DevTools for development restarts; Lombok for generated getters/setters. H2 is not required when using MySQL.

Reload the Maven project after changing the dependencies.

## 3. Configure the database connection

In `src/main/resources/application.properties`:

```properties
spring.application.name=crud_practice_01
spring.datasource.url=jdbc:mysql://localhost:3307/peliculas
spring.datasource.username=${DB_USER:root}
spring.datasource.password=${DB_PASSWORD:}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

The practice uses port 3307 for the database and port 8080 for the web application. Change the database port to 3306 if that is the port used by your local database server. Set the correct username and password via environment variables or your local run configuration; do not commit real passwords.

With `ddl-auto=update`, Hibernate can create or update table structures from the entities; the database itself should already exist. Avoid `create` or `create-drop` when you need to preserve records.

## 4. Recommended order for building a CRUD

| Step | Layer / task | Purpose |
|---|---|---|
| 1 | Database | Define the database, tables and primary keys. |
| 2 | Project and dependencies | Create the Spring Boot Maven project and install dependencies. |
| 3 | Configuration | Connect the application to MySQL. |
| 4 | Model / Entity | Map Java properties to database columns. |
| 5 | Repository | Extend JpaRepository for data access. |
| 6 | Service | Implement the application's CRUD methods and business logic. |
| 7 | Controller | Define HTTP endpoints and connect the service to the views. |
| 8 | View | Build the HTML list and form using Thymeleaf. |
| 9 | Testing | Run the application and verify each CRUD operation. |

### Model — Pelicula.java

Use `@Entity`, `@Table(name = "pelicula")`, `@Id` and `@GeneratedValue(strategy = GenerationType.IDENTITY)`. With Spring Boot 3+ import them from `jakarta.persistence`. Generate getters and setters and retain a no-argument constructor.

The fields are `Long id`, `String titulo`, `String director`, `String genero`, `Integer anio`, `Integer duracion` and `Double calificacion`.

### Repository — PeliculaRepository.java

```java
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
}
```

Spring Data JPA supplies these methods automatically:

| CRUD operation | Repository method |
|---|---|
| Create | save(pelicula) |
| Read | findAll(), findById(id) |
| Update | save(pelicula) with its existing ID |
| Delete | deleteById(id) |

### Service — PeliculaService.java

`@Service` identifies the service. The service calls the repository using methods such as `listarTodas()`, `guardar(pelicula)`, `obtenerPorid(id)` and `eliminar(id)`. These are custom method names: keep the same spelling in the controller.

### Controller — PeliculaController.java

`@Controller` returns Thymeleaf views. `@RequestMapping("/peliculas")` defines a common base path. The following endpoints describe the intended CRUD behavior:

| HTTP method | Path | Purpose |
|---|---|---|
| GET | / | Home page |
| GET | /peliculas | List movies |
| GET | /peliculas/nuevo | Show registration form |
| POST | /peliculas | Save or update a movie |
| GET | /peliculas/editar/{id} | Show the existing movie in the editing form |
| POST | /peliculas/eliminar/{id} | Delete a movie |

The delete method should use `@PostMapping("/eliminar/{id}")` to match the HTML form's `method="post"`. Using GET there causes a 405 error when the form sends POST.

Use `model.addAttribute("pelicula", ...)` for both new and edit forms. Preserve the existing ID in a hidden field when editing.

### View — Thymeleaf templates

Put `index.html`, `pelicula-list.html`, and `pelicula-form.html` in `src/main/resources/templates/`.

- `th:each`: iterate through the list of movies.
- `th:text`: display a property.
- `th:href`: generate a URL.
- `th:action`: define the destination of a form.
- `th:object` and `th:field`: bind HTML form values to the entity.

## 5. Expected project structure

```text
crud_practice_01/
├── pom.xml
└── src/main/
    ├── java/com/michaeldaniel/crud_practice_01/
    │   ├── CrudPractice01Application.java
    │   ├── model/Pelicula.java
    │   ├── repository/PeliculaRepository.java
    │   ├── service/PeliculaService.java
    │   └── controller/PeliculaController.java
    └── resources/
        ├── application.properties
        └── templates/
            ├── index.html
            ├── pelicula-list.html
            └── pelicula-form.html
```

## 6. Run and test the application

Start the database server and run the Spring Boot main class in IntelliJ IDEA, or use the Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080/peliculas in your browser. The home page, when configured, is available at http://localhost:8080/.

Test listing, registering, editing and deleting movies. Confirm that changes persist in MySQL.

## Troubleshooting

- **405 Method Not Allowed:** make sure the form HTTP method matches the controller mapping.
- **404 Not Found:** verify the URL, controller mapping and view location.
- **Access denied for user:** verify the database credentials.
- **Failed to parse host:port:** use a slash before the database name, e.g. `localhost:3307/peliculas`.
- **Unresolved Entity or JpaRepository:** install Spring Data JPA, reload Maven and use the correct imports.

## Author

Michael Pacheco — [GitHub](https://github.com/soymichaelpacheco)

Practice project for learning Spring Boot and preparing for a programming exam.
