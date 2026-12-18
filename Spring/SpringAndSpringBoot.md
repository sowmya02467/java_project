# Spring Framework – IoC, DI and Spring Beans

## 1. What is Spring?

Spring is an open-source Java framework used to develop Java applications easily.

Spring helps developers to:
- Create and manage objects.
- Manage dependencies between objects.
- Reduce manual object creation.
- Build maintainable and scalable applications.

### Why do we need Spring?

Imagine an application contains 100 classes.

Some classes depend on other classes. If we manually create and connect all objects using `new`, managing them becomes difficult.

Spring helps us manage these objects and their dependencies through the Spring Container.

---

## 2. What is IoC (Inversion of Control)?

### Definition

Inversion of Control is a principle where the responsibility of creating and managing objects is transferred from the developer to the Spring Container.

### Telugu Explanation

సాధారణంగా Java లో objects ని మనమే `new` keyword ఉపయోగించి create చేసి manage చేస్తాము.

కానీ Spring లో ఈ object creation and management బాధ్యతను Spring Container తీసుకుంటుంది.

మన దగ్గర నుంచి Spring Container కి control మారడాన్నే **Inversion of Control (IoC)** అంటారు.

### Without Spring

```java
Teacher teacher = new Teacher();
Student student = new Student(teacher);
```

Here, the developer manually creates and connects the objects.

### With Spring

```text
       Spring Container
              |
       Creates Objects
              |
       Manages Objects
              |
     Connects Dependencies
```

The Spring Container manages registered Spring objects.

---

## 3. What is a Spring Bean?

### Definition

A Spring Bean is an object that is created, configured, and managed by the Spring IoC Container.

### Telugu Explanation

Spring Container create చేసి manage చేసే object ని **Spring Bean** అంటారు.

### Example

```java
class Teacher {
    void teach() {
        System.out.println("Teacher is teaching");
    }
}
```

If Spring Container creates and manages the Teacher object, that object is called a Spring Bean.

**Important:**

Not every Java object is a Spring Bean.

An object created manually using `new` is not automatically a Spring Bean.

---

## 4. What is Dependency?

### Definition

A dependency is an object that another class needs to perform its work.

### Example

```java
class Teacher {
    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class Student {
    Teacher teacher;
}
```

Here:

- Student is a class.
- Teacher is another class.
- Student needs a Teacher object.
- Therefore, Teacher is a dependency of Student.

---

## 5. What is Dependency Injection (DI)?

### Definition

Dependency Injection is a technique in which an object receives its required dependencies from outside instead of creating them internally.

### Telugu Explanation

ఒక class కి అవసరమైన object ని ఆ class లోనే `new` ఉపయోగించి create చేసుకోకుండా, బయట నుంచి అందించడాన్ని Dependency Injection అంటారు.

### Example Without Dependency Injection

```java
class Teacher {
    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class Student {

    Teacher teacher = new Teacher();

    void learn() {
        teacher.teach();
    }
}
```

Here, Student creates its own Teacher object using `new`.

This creates a direct dependency between Student and Teacher.

### Example With Constructor Dependency Injection

```java
class Teacher {
    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class Student {

    private Teacher teacher;

    Student(Teacher teacher) {
        this.teacher = teacher;
    }

    void learn() {
        teacher.teach();
    }
}

public class Main {

    public static void main(String[] args) {

        Teacher teacher = new Teacher();

        Student student = new Student(teacher);

        student.learn();
    }
}
```

### Code Explanation

1. `Teacher teacher = new Teacher();`

   Creates a Teacher object.

2. `Student student = new Student(teacher);`

   Passes the Teacher object to the Student constructor.

3. `this.teacher = teacher;`

   Stores the received Teacher object inside Student.

4. `student.learn();`

   Student uses the injected Teacher object.

**Important:** This example demonstrates Dependency Injection using plain Java. In a Spring application, the Spring Container can perform object creation and dependency injection automatically for registered beans.

---

## 6. Why is Dependency Injection useful?

Imagine a Student needs a Teacher.

Today, Ravi is the teacher. Tomorrow, Sita may become the teacher.

If Student receives the Teacher object from outside, we can provide a different Teacher object without changing the Student class itself, as long as the required type is compatible.

Benefits:

1. Loose Coupling – Reduces direct dependency between classes.
2. Maintainability – Makes code easier to maintain.
3. Reusability – Objects can be reused and supplied to different classes.
4. Testability – We can provide test objects while testing.
5. Flexibility – We can change dependencies without changing the dependent class.

---

## 7. Difference Between IoC, DI and Spring Bean

| Concept | Meaning |
|---|---|
| IoC | Principle of transferring object management control to the Spring Container. |
| Spring Bean | Object managed by the Spring Container. |
| DI | Technique of providing required dependencies from outside. |

### How are they connected?

```text
          Spring Framework
                  |
           Spring Container
                  |
             IoC Principle
                  |
       Creates and Manages Beans
                  |
        Dependency Injection
                  |
       Connects Required Objects
```

---

## 8. Interview Questions and Answers

### Q1. What is IoC?

IoC is a principle in which the responsibility of creating and managing objects is transferred from the developer to the Spring Container.

### Q2. What is a Spring Bean?

A Spring Bean is an object created and managed by the Spring IoC Container.

### Q3. What is Dependency Injection?

Dependency Injection is a technique in which a class receives its required dependencies from outside instead of creating them internally.

### Q4. Why do we use Dependency Injection?

We use Dependency Injection to reduce tight coupling, improve maintainability, increase flexibility, and make testing easier.

### Q5. What is the relationship between IoC and DI?

IoC is a principle, and Dependency Injection is one of the techniques used to implement IoC.

---

## 9. Quick Revision

- Spring = Java Framework.
- IoC = Control of object creation and management is transferred to Spring Container.
- Spring Container = Creates and manages Spring Beans.
- Spring Bean = Object managed by Spring.
- Dependency = An object required by another class.
- DI = Providing the required object from outside.

**Remember:**

IoC is the principle.  
DI is the technique.  
Spring Bean is the managed object.

