# Spring Boot Project Structure

## 1. Introduction

A Spring Boot project follows a standard folder structure to organize Java source code, configuration files, resources, and test cases.

This structure helps developers maintain, understand, and scale applications easily.

For example, in a Student Management Application, we need:
- Controllers to handle HTTP requests.
- Services to implement business logic.
- Repositories to communicate with databases.
- Entities to represent database tables.
- Configuration files to configure the application.
- Test classes to verify application functionality.

---

## 2. Standard Spring Boot Project Structure

```text
java_student_app/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   └── com/example/java_student_app/
│   │   │       ├── JavaStudentAppApplication.java
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       └── entity/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── target/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── HELP.md
└── .gitignore
```

---

## 3. Understanding the src Folder

`src` means Source.

It contains the source code and resources of our application.

It has two important folders:

1. `main`
2. `test`

### 3.1 src/main

This folder contains the actual application code and resources.

It has two important directories:

- `java`
- `resources`

### 3.2 src/test

This folder contains test code.

We write test cases to verify whether our application works correctly.

Example:
- Testing controller methods.
- Testing service methods.
- Testing repository operations.
- Testing API responses.

---

## 4. Understanding src/main/java

This folder contains the Java source code of our Spring Boot application.

Example:

```text
java/
└── com/example/java_student_app/
    ├── JavaStudentAppApplication.java
    ├── controller/
    ├── service/
    ├── repository/
    └── entity/
```

### Common Application Packages

| Package | Responsibility |
|---|---|
| controller | Handles HTTP requests and responses |
| service | Contains business logic |
| repository | Handles database operations |
| entity | Represents database entities |

These are common package names used in layered architecture. We create them as our application grows.

### 4.1 Controller Layer

The Controller layer receives HTTP requests from clients such as React, Postman, or a browser.

Example:

```java
@RestController
public class StudentController {

    @GetMapping("/students")
    public String getStudents() {
        return "Student List";
    }
}
```

Responsibility:
- Handles incoming HTTP requests.
- Maps URLs to Java methods.
- Returns HTTP responses.

### 4.2 Service Layer

The Service layer contains the business logic of the application.

Example:

```java
@Service
public class StudentService {

    public String getStudent() {
        return "Student Details";
    }
}
```

Responsibility:
- Implements business logic.
- Performs validations and calculations.
- Coordinates application operations.
- Communicates with repositories when needed.

### 4.3 Repository Layer

The Repository layer handles database communication.

Example:

```java
@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
```

Responsibility:
- Performs database operations.
- Saves records.
- Retrieves records.
- Updates records.
- Deletes records.

Note: This example uses Spring Data JPA.

### 4.4 Entity Layer

The Entity layer represents database entities.

Example:

```java
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;
}
```

Responsibility:
- Represents database tables when using JPA.
- Defines entity fields.
- Maps Java objects to database records.

---

## 5. Understanding src/main/resources

This folder contains application resources and configuration files.

It commonly contains:

```text
resources/
├── static/
├── templates/
└── application.properties
```

### 5.1 application.properties

This file is used to configure the Spring Boot application.

Examples of configuration:
- Application name.
- Server port.
- Database connection.
- Database username and password.
- Logging configuration.

Example:

```properties
spring.application.name=java_student_app

server.port=8081
```

By default, Spring Boot web applications use port 8080.

We can change the port using:

```properties
server.port=8081
```

### 5.2 static Folder

This folder stores static resources.

Examples:

```text
static/
├── css/
│   └── style.css
├── js/
│   └── app.js
└── images/
    └── logo.png
```

Spring Boot can serve these resources directly.

### 5.3 templates Folder

This folder stores server-side HTML templates.

Example:

```text
templates/
├── home.html
└── student.html
```

It is commonly used with template engines such as Thymeleaf.

Note: If we develop a separate React frontend and use Spring Boot only as a REST API backend, we generally do not need the templates folder.

---

## 6. Understanding src/test

This folder contains testing-related code and resources.

### 6.1 src/test/java

Contains Java test classes.

Example:

```text
test/
└── java/
    └── com/example/java_student_app/
        └── JavaStudentAppApplicationTests.java
```

We write unit and integration tests to verify application behavior.

### 6.2 src/test/resources

Contains resources needed specifically for testing.

Examples:
- Test configuration.
- Test data.
- SQL scripts used by tests.

---

## 7. Understanding Root-Level Files

### 7.1 pom.xml

POM stands for Project Object Model.

It is the main Maven configuration file.

It contains:
- Project information.
- Dependencies.
- Java version configuration.
- Build configuration.
- Maven plugins.

Node.js comparison:

`package.json` in Node.js is roughly equivalent to `pom.xml` in a Maven project.

### 7.2 mvnw

Maven Wrapper script for Linux and macOS.

### 7.3 mvnw.cmd

Maven Wrapper script for Windows.

It allows us to run Maven without requiring a separate global Maven installation. It uses the Maven version configured for the project.

Example:

```powershell
.\mvnw.cmd spring-boot:run
```

### 7.4 .mvn Folder

Contains Maven Wrapper configuration and supporting files.

### 7.5 .gitignore

Specifies files and directories that Git should ignore.

For example:

```text
target/
.idea/
*.log
```

### 7.6 HELP.md

Contains generated help information about the project.

### 7.7 target Folder

Maven generates this folder during the build process.

Example:

```text
target/
├── classes/
├── test-classes/
└── java_student_app-0.0.1-SNAPSHOT.jar
```

It may contain:
- Compiled Java classes.
- Processed resources.
- Compiled test classes.
- Packaged JAR files.

We should not manually write our application source code inside `target`.

---

## 8. Spring Boot Application Request Flow

In a typical layered backend application, the request flows through these layers:

```text
       React Frontend / Postman
                  |
                  |
             HTTP Request
                  |
                  v
             Controller
                  |
                  v
              Service
                  |
                  v
             Repository
                  |
                  v
                MySQL
```

### Explanation

1. Client sends an HTTP request.
2. Controller receives the request.
3. Service executes business logic.
4. Repository communicates with the database.
5. Database returns the requested information.
6. Service processes the result.
7. Controller sends the HTTP response to the client.

This is a common layered architecture.

---

## 9. Node.js vs Spring Boot Project Structure

| Node.js / Express | Spring Boot |
|---|---|
| package.json | pom.xml |
| node_modules | Maven local repository |
| routes | controller |
| services | service |
| models | entity / domain model |
| database access modules | repository |
| .env / config files | application.properties |
| npm run dev | mvnw spring-boot:run |
| nodemon | Spring Boot DevTools (similar development convenience) |

Note: These are conceptual comparisons, not exact equivalents.

---

## 10. Important Maven Commands

### Run Spring Boot application

```powershell
.\mvnw.cmd spring-boot:run
```

### Clean previous build output

```powershell
.\mvnw.cmd clean
```

### Compile Java code

```powershell
.\mvnw.cmd compile
```

### Run tests

```powershell
.\mvnw.cmd test
```

### Package the application

```powershell
.\mvnw.cmd package
```

### Clean and package

```powershell
.\mvnw.cmd clean package
```

---

## 11. Important Interview Questions

**Q1. What is the purpose of the src/main/java folder?**

It contains the Java source code of our Spring Boot application.

**Q2. What is the purpose of application.properties?**

It is used to configure application settings such as server port, database connection, and logging.

**Q3. What is the difference between src/main and src/test?**

`src/main` contains production application code, whereas `src/test` contains testing code.

**Q4. What is the target folder?**

Maven generates compiled classes, test output, and packaged application artifacts inside the target folder.

**Q5. What is pom.xml?**

It is the Maven Project Object Model file that defines project information, dependencies, build configuration, and plugins.

**Q6. What is the purpose of the Controller layer?**

It handles incoming HTTP requests and sends HTTP responses.

**Q7. What is the purpose of the Service layer?**

It contains the business logic of the application.

**Q8. What is the purpose of the Repository layer?**

It handles database access and data persistence operations.

**Q9. What is the purpose of the Entity layer?**

It represents database entities and maps Java objects to database tables when using JPA.

**Q10. What is Maven Wrapper?**

Maven Wrapper allows developers to execute Maven commands using the project's configured Maven version without separately installing Maven globally.

---

## 12. Quick Revision

| Folder / File | Remember |
|---|---|
| src/main/java | Java source code |
| src/main/resources | Application resources and configuration |
| src/test/java | Test classes |
| src/test/resources | Test resources |
| controller | HTTP requests and responses |
| service | Business logic |
| repository | Database communication |
| entity | Database entity representation |
| application.properties | Application configuration |
| pom.xml | Maven configuration |
| mvnw.cmd | Windows Maven Wrapper |
| target | Generated build output |

## Final Understanding

Spring Boot project structure organizes application code into separate folders and packages.

This separation improves:
- Code readability.
- Maintainability.
- Reusability.
- Testability.
- Scalability.

**Remember:** Controller handles requests, Service handles business logic, Repository handles database operations, and Entity represents database data.
