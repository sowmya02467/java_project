# Spring Framework & Spring Boot – Complete Revision Notes

## PART 1: SPRING FRAMEWORK BASICS

### 1. What is Spring Framework?

**Definition:**

Spring is an open-source Java framework used to develop enterprise-level applications.

**Why do we use Spring?**

- Simplifies Java application development.
- Supports Dependency Injection.
- Provides loose coupling.
- Makes applications easier to maintain and test.
- Supports database integration and web development.

### 2. Class and Object

**Class:** A blueprint used to create objects.

**Object:** An instance of a class.

Example:

```java
class Student {
    String name;
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
    }
}
```

- `Student` – Class.
- `s1` – Reference variable.
- `new` – Creates an object.
- `Student()` – Constructor call.

### 3. What is Dependency?

A dependency is an object that another class needs to perform its work.

Example:

```java
class Teacher {
    void teach() {
        System.out.println("Teaching");
    }
}

class Student {
    Teacher teacher = new Teacher();
}
```

Here, Student depends on Teacher.

### 4. What is Dependency Injection (DI)?

**Definition:**

Dependency Injection is a design technique in which an object receives its required dependencies from outside instead of creating them internally.

Without DI:

```java
class Student {
    Teacher teacher = new Teacher();
}
```

With Constructor Injection:

```java
class Student {
    private Teacher teacher;

    Student(Teacher teacher) {
        this.teacher = teacher;
    }
}
```

Benefits:

- Loose Coupling
- Easy Testing
- Maintainability
- Flexibility
- Reusability

### 5. Types of Dependency Injection

1. Constructor Injection
2. Setter Injection
3. Field Injection

**Constructor Injection:**

Dependency is supplied through the constructor.

```java
Student(Teacher teacher) {
    this.teacher = teacher;
}
```

**Setter Injection:**

Dependency is supplied through a setter method.

```java
void setTeacher(Teacher teacher) {
    this.teacher = teacher;
}
```

**Field Injection:**

Dependency is injected directly into a field, commonly using `@Autowired`.

```java
@Autowired
private Teacher teacher;
```

Constructor injection is generally preferred because it makes required dependencies explicit and supports immutable fields.

### 6. What is IoC (Inversion of Control)?

**Definition:**

IoC is a principle in which the responsibility of creating and managing objects is transferred from the application code to a container or framework.

**Without IoC:**

Developer creates and manages objects manually using `new`.

**With IoC:**

Spring IoC Container creates and manages registered objects.

### 7. What is Spring Bean?

**Definition:**

A Spring Bean is an object that is created, configured and managed by the Spring IoC Container.

Important points:

- Spring creates the bean.
- Spring manages its lifecycle.
- Spring can inject its dependencies.
- Not every Java object is a Spring Bean.

### 8. What is IoC Container?

The IoC Container is responsible for creating, configuring and managing Spring Beans.

Its responsibilities include:

- Creating objects.
- Managing bean definitions.
- Injecting dependencies.
- Managing bean lifecycle.

### 9. BeanFactory

`BeanFactory` is a core Spring IoC container interface.

It provides basic functionality for managing Spring Beans.

### 10. ApplicationContext

`ApplicationContext` is an important Spring IoC container interface that extends BeanFactory functionality and provides additional application-level features.

Example:

```java
ApplicationContext context =
    new AnnotationConfigApplicationContext(AppConfig.class);

Student student = context.getBean(Student.class);
```

Important:

- `ApplicationContext` is an interface.
- `AnnotationConfigApplicationContext` is an implementation.
- `getBean()` retrieves an object managed by Spring.

### 11. Component Scanning

Component Scanning allows Spring to detect classes marked with Spring component annotations and register them as beans.

Example:

```java
@Component
class Teacher {
}
```

Spring can discover this class through component scanning and register it as a bean.

### 12. Important Spring Annotations

| Annotation | Purpose |
|---|---|
| `@Component` | Marks a class as a Spring component |
| `@Service` | Marks a service-layer class |
| `@Repository` | Marks a repository/data-access class |
| `@Controller` | Marks an MVC controller |
| `@Autowired` | Requests dependency injection |
| `@Primary` | Gives a preferred bean when multiple candidates exist |
| `@Qualifier` | Selects a particular bean |
| `@Configuration` | Marks a configuration class |
| `@Bean` | Declares a bean through a configuration method |

Example:

```java
@Component
class Teacher {
}

@Service
class StudentService {

    private final Teacher teacher;

    @Autowired
    StudentService(Teacher teacher) {
        this.teacher = teacher;
    }
}
```

Note: A single constructor does not require `@Autowired` in modern Spring.

### 13. Loose Coupling

Loose Coupling means reducing direct dependency between classes.

It makes applications easier to change, test and maintain.

Example:

A Student class should receive a Teacher dependency rather than tightly creating a particular Teacher object internally.

---

## PART 2: SPRING ARCHITECTURE

### 14. What is Spring Architecture?

Spring Architecture describes the different modules of the Spring Framework and how they work together.

Main modules:

1. Core Container
2. AOP
3. Data Access / Integration
4. Web
5. Test

### 15. Core Container

Core Container is the fundamental part of Spring. It provides the infrastructure for IoC, Dependency Injection, bean management and configuration.

Its main modules:

**1. Core**

Provides fundamental utilities and IoC-related infrastructure.

**2. Beans**

Provides infrastructure for bean definitions, creation, configuration and management.

**3. Context**

Provides ApplicationContext and application-level functionality.

**4. SpEL**

Spring Expression Language allows expressions to access and evaluate object properties and values.

### 16. AOP (Aspect-Oriented Programming)

AOP helps separate cross-cutting concerns from business logic.

Examples:

- Logging
- Security
- Transaction management

### 17. Data Access / Integration

This part provides support for working with databases and data-access technologies.

Important areas:

- JDBC
- ORM
- Transaction Management
- Database Integration

### 18. Web Module

Spring Web supports web application development.

Spring MVC provides a framework for developing web applications and REST APIs.

Important concepts:

- DispatcherServlet
- Controllers
- Request Handling
- Response Handling

### 19. Test Module

Spring provides testing support for Java applications.

Important areas:

- Unit Testing
- Integration Testing
- Spring Test Support

---

## PART 3: SPRING BOOT

### 20. What is Spring Boot?

**Definition:**

Spring Boot is a Java-based framework built on top of the Spring Framework. It simplifies the development of stand-alone, production-ready Spring applications with minimal configuration.

Why Spring Boot?

- Reduces manual configuration.
- Speeds up application development.
- Provides starter dependencies.
- Supports embedded servers.
- Provides production-ready features.

### 21. Auto Configuration

Spring Boot automatically configures an application based on the available dependencies and application settings.

Example:

When we add the Web starter dependency, Spring Boot can configure the required web application infrastructure.

### 22. Starter Dependencies

Starter Dependencies are predefined groups of libraries required for a particular type of application.

Example:

`spring-boot-starter-web`

Provides dependencies commonly needed for web development, including Spring MVC, embedded Tomcat and JSON support.

### 23. Embedded Server

Spring Boot supports embedded servers such as Tomcat.

The server can start along with the application.

We generally do not need to install and configure an external Tomcat server separately.

### 24. Production-Ready Features

Spring Boot Actuator provides production-related monitoring features.

Examples:

- Health Checks
- Metrics
- Application Monitoring

Example endpoint:

```text
/actuator/health
```

### 25. Standalone Application

Spring Boot applications can be packaged as executable JAR files.

Example:

```bash
java -jar myapp.jar
```

### 26. @SpringBootApplication

This is the main annotation used in a Spring Boot application.

It combines:

1. `@SpringBootConfiguration`
2. `@EnableAutoConfiguration`
3. `@ComponentScan`

Example:

```java
@SpringBootApplication
public class MyApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```

Explanation:

- `@SpringBootApplication` marks the main configuration class.
- `main()` is the Java entry point.
- `SpringApplication.run()` starts the Spring Boot application and initializes the Spring context.

---

## PART 4: SPRING FRAMEWORK VS SPRING BOOT

| Spring Framework | Spring Boot |
|---|---|
| Provides the foundation for Java applications. | Built on top of Spring Framework. |
| More manual configuration may be needed. | Reduces manual configuration. |
| Provides IoC and DI infrastructure. | Uses Spring IoC and DI. |
| Server setup may require additional work. | Supports embedded servers. |
| Dependencies can be configured individually. | Provides starter dependencies. |

**Remember:** Spring Boot does not replace Spring Framework. It simplifies the development and configuration of Spring applications.

---

## FINAL QUICK REVISION

1. What is Spring Framework?
2. What is a Class and Object?
3. What is Dependency?
4. What is Dependency Injection?
5. What are the types of DI?
6. What is IoC?
7. What is a Spring Bean?
8. What is IoC Container?
9. What is BeanFactory?
10. What is ApplicationContext?
11. What is Component Scanning?
12. What are `@Component`, `@Service` and `@Repository`?
13. What is `@Autowired`?
14. What are `@Primary` and `@Qualifier`?
15. What is Loose Coupling?
16. What is Spring Architecture?
17. What are the four parts of Core Container?
18. What is AOP?
19. What is Data Access / Integration?
20. What is Spring Web?
21. What is Spring Test?
22. What is Spring Boot?
23. What is Auto Configuration?
24. What are Starter Dependencies?
25. What is an Embedded Server?
26. What is Spring Boot Actuator?
27. What is a Standalone Application?
28. What is `@SpringBootApplication`?
29. Difference between Spring Framework and Spring Boot.