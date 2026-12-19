# Apache Maven – Complete Notes

## 1. Introduction to Maven

### What is Maven?

Apache Maven is a build automation and project management tool used mainly for Java projects.

**తెలుగులో:**

Java application development లో dependencies manage చేయడం, code compile చేయడం, tests execute చేయడం, application package చేయడం వంటి పనులను automate చేయడానికి Maven ఉపయోగిస్తాం.

### Why do we use Maven?

- Dependency Management
- Build Automation
- Project Management
- Code Compilation
- Test Execution
- Application Packaging
- Standard Project Structure

### Maven vs Node.js npm

| Node.js | Java Maven |
|---|---|
| npm | Maven |
| package.json | pom.xml |
| node_modules | Local Maven Repository |
| npm install | mvn dependency resolution / mvn install |
| npm run build | Maven build lifecycle commands |

Note: Maven and npm have similar dependency-management purposes, but their build processes and lifecycle mechanisms are different.

---

## 2. Maven Project Structure

Maven follows a standard directory structure.

```text
student-app/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       └── Student.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       ├── java/
│       │   └── com/example/
│       │       └── StudentTest.java
│       │
│       └── resources/
│
├── target/
│
└── pom.xml
```

### Folder Explanation

| Folder/File | Purpose |
|---|---|
| src | Contains source code |
| src/main | Main application code |
| src/main/java | Java source files |
| src/main/resources | Configuration and resource files |
| src/test | Testing-related files |
| src/test/java | Test classes |
| src/test/resources | Test resources |
| target | Maven build output |
| pom.xml | Project configuration and dependencies |

### Important Points

- `src/main/java` contains application Java code.
- `src/main/resources` contains application resources and configuration.
- `src/test/java` contains test code.
- `target` is generated during the build process.
- `pom.xml` is the main Maven configuration file.

---

## 3. Understanding pom.xml

### What is POM?

POM stands for Project Object Model.

`pom.xml` is the main configuration file of a Maven project.

It contains:

- Project information
- Dependencies
- Project properties
- Build configuration
- Plugins

### Basic pom.xml Example

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>

    <artifactId>student-app</artifactId>

    <version>1.0.0</version>

    <packaging>jar</packaging>

    <properties>
        <maven.compiler.release>17</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>

        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.11.0</version>
            <scope>test</scope>
        </dependency>

    </dependencies>

</project>
```

### Important pom.xml Elements

#### 1. modelVersion

```xml
<modelVersion>4.0.0</modelVersion>
```

Specifies the POM model version used by Maven.

#### 2. groupId

```xml
<groupId>com.example</groupId>
```

Identifies the organization or project group.

#### 3. artifactId

```xml
<artifactId>student-app</artifactId>
```

Identifies the project name.

#### 4. version

```xml
<version>1.0.0</version>
```

Specifies the project version.

#### 5. packaging

```xml
<packaging>jar</packaging>
```

Specifies the packaging type.

Common types:

- JAR
- WAR

#### 6. properties

```xml
<properties>
    <maven.compiler.release>17</maven.compiler.release>
</properties>
```

Defines reusable project configuration values.

#### 7. dependencies

```xml
<dependencies>
    <!-- Required libraries -->
</dependencies>
```

Defines the external libraries required by the project.

---

## 4. Managing Project Dependencies

### What is a Dependency?

A dependency is an external library required by our project to perform specific functionality.

Examples:

| Dependency | Purpose |
|---|---|
| Spring Web | Web applications and REST APIs |
| MySQL Connector/J | MySQL database connectivity |
| JUnit | Testing |
| Spring Data JPA | Database access using JPA |

### How to Add a Dependency?

Example: Adding JUnit.

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
</dependency>
```

### Dependency Elements

| Element | Meaning |
|---|---|
| groupId | Library organization |
| artifactId | Library name |
| version | Library version |
| scope | Defines when the dependency is needed |

### How Maven Manages Dependencies

1. Developer adds dependency details to `pom.xml`.
2. Maven reads the `pom.xml`.
3. Maven checks the local repository.
4. If the dependency is unavailable locally, Maven downloads it from a configured remote repository.
5. Maven makes the dependency available to the project.

---

## 5. Maven Repositories

A Maven repository stores Java libraries and build artifacts.

### Types of Maven Repositories

#### 1. Local Repository

- Available on the developer's computer.
- Stores downloaded dependencies.
- Default Windows location:

```text
C:\Users\YourName\.m2\repository
```

#### 2. Central Repository

- Public remote repository.
- Provides many Java libraries.
- Maven can download required dependencies from Maven Central.

#### 3. Remote Repository

- A repository hosted by an organization or another provider.
- Can contain private or additional libraries.

---

## 6. Maven Dependency Scopes

Dependency scope defines where and when a dependency is available.

| Scope | Purpose |
|---|---|
| compile | Default scope; available during compilation and runtime |
| test | Available for test compilation and test execution |
| runtime | Available at runtime, not required for main source compilation |
| provided | Available for compilation and testing; expected from the runtime environment |

Example:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
</dependency>
```

Here, JUnit is used for testing.

---

## 7. Maven Build Lifecycle

Maven provides predefined build lifecycles.

Important default lifecycle phases:

1. validate
2. compile
3. test
4. package
5. verify
6. install
7. deploy

### Explanation

| Phase | Purpose |
|---|---|
| validate | Checks project information and structure |
| compile | Compiles main source code |
| test | Runs tests |
| package | Creates JAR or WAR |
| verify | Performs additional checks |
| install | Installs the artifact in the local repository |
| deploy | Publishes the artifact to a remote repository |

Important: Running a later lifecycle phase also executes its preceding phases in order.

---

## 8. Important Maven Commands

| Command | Purpose |
|---|---|
| `mvn clean` | Removes previous build output |
| `mvn compile` | Compiles main Java source code |
| `mvn test` | Compiles and runs tests |
| `mvn package` | Packages the application |
| `mvn install` | Installs the artifact into the local Maven repository |
| `mvn clean package` | Cleans and packages the application |
| `mvn dependency:tree` | Displays the dependency hierarchy |

### Example

```bash
mvn clean package
```

This command removes previous build output and executes the required lifecycle phases up to package.

---

## 9. Maven Plugins

Maven plugins provide the actual implementation of many build tasks.

Examples:

- Maven Compiler Plugin – Compiles Java source code.
- Maven Surefire Plugin – Executes unit tests.
- Maven JAR Plugin – Creates JAR files.

Plugins can be configured inside the `build` section of `pom.xml`.

---

## 10. Maven Output

After executing:

```bash
mvn package
```

Maven generates the build output inside the `target` directory.

Example:

```text
student-app