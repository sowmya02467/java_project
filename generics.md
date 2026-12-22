Java Generics, Wrapper Classes, Autoboxing, Comparable & Comparator
Interview revision notes --- beginner-friendly explanations with
Telugu meaning, examples, real-time use cases, and interview
questions.

1. Generics in Java
Definition
Generics allow us to write classes, interfaces, and methods that
work with different data types while providing compile-time type safety.

In simple words: write the logic once and decide the data type when
using it.
Telugu explanation
Generics ante oka class/method ni different data types tho use
chesukovachu. Prathi sari separate class rayalsina avasaram undadu. Type
ni use chese appudu specify chestham.

Example: Box<String> means this box stores Strings. Box<Integer>
means this box stores Integers.
Without Generics
class Box {
    private Object value;

    public void setValue(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }
}

Box box = new Box();
box.setValue("Hello");

String result = (String) box.getValue(); // manual casting
Problem: We can accidentally store a different type and get a runtime
ClassCastException.
With Generics
class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

Box<String> nameBox = new Box<>();
nameBox.setValue("Sowmya");
String name = nameBox.getValue(); // no casting

Box<Integer> ageBox = new Box<>();
ageBox.setValue(26);
Integer age = ageBox.getValue();
T is a type parameter. It is a placeholder for the actual type
supplied when creating the object.
Why use Generics?
- Compile-time type safety.
- Avoids unnecessary type casting.
- Reusable classes and methods.
- Makes code easier to understand and maintain.
- Commonly used in Collections and Spring Data repositories.
Common type parameter letters
These are conventions, not compulsory names:

  Letter   Meaning
  T      Type
E      Element
K      Key
V      Value
N      Number

Example: List<String>, Set<Integer>, Map<Long, Student>.
2. Generic Classes
Definition
A generic class declares a type parameter at class level. Its fields
and methods can use that type.
Example: Generic Box
class Storage<T> {
    private T item;

    public void save(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }
}

public class Main {
    public static void main(String[] args) {
        Storage<String> nameStorage = new Storage<>();
        nameStorage.save("Ravi");
        System.out.println(nameStorage.get());

        Storage<Integer> marksStorage = new Storage<>();
        marksStorage.save(95);
        System.out.println(marksStorage.get());
    }
}
Telugu explanation
Storage<T> lo T anedi placeholder. Storage<String> create chesthe
T becomes String. Storage<Integer> create chesthe T becomes
Integer.
Real-time use case
Imagine an application stores different kinds of values: - Student
module stores Student. - Payment module stores Payment. - User
module stores User.

A reusable generic response wrapper can hold any response type:
class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public T getData() {
        return data;
    }
}
Usage:
ApiResponse<Student> studentResponse =
        new ApiResponse<>(true, "Student found", student);

ApiResponse<String> messageResponse =
        new ApiResponse<>(true, "Success", "Student created");
The same ApiResponse class can carry different data types.
3. Generic Methods
Definition
A generic method declares its own type parameter before the return
type. It can be inside a normal class or a generic class.
Example
class Printer {
    public <T> void print(T value) {
        System.out.println(value);
    }
}

public class Main {
    public static void main(String[] args) {
        Printer printer = new Printer();

        printer.print("Hello");
        printer.print(100);
        printer.print(25.5);
        printer.print(true);
    }
}
Understand the syntax
public <T> void print(T value)
- public --- access modifier.
- <T> --- declares the method's type parameter.
- void --- return type.
- print --- method name.
- T value --- parameter can receive the selected type.
Generic class vs Generic method
  Generic class                       Generic method
  Type parameter is declared after    Type parameter is declared before
class name.                         return type.

  class Box<T>                      <T> void print(T value)

  Type is available to instance       Type is limited to that method's
members of the class.               scope.
Useful when an object works with    Useful when only one operation
one chosen type.                    needs to accept different types.
4. Wrapper Classes
Definition
Wrapper classes convert Java primitive values into objects.

Java has eight primitive types and their corresponding wrapper classes:

  Primitive   Wrapper class   Example
  byte      Byte          Byte b = 10;
short     Short         Short s = 20;
int       Integer       Integer n = 100;
long      Long          Long id = 1000L;
float     Float         Float price = 10.5f;
double    Double        Double amount = 99.99;
char      Character     Character grade = 'A';
boolean   Boolean       Boolean active = true;
Telugu explanation
Primitive types (int, double, char...) simple values store
chestayi. Wrapper classes aa primitive values ni object form lo
represent chestayi.
Why do we need wrapper classes?
1. Java Collections such as ArrayList store objects, not primitive
   values.
2. A wrapper object can represent absence using null; a primitive
   cannot.
3. Wrapper classes provide useful methods such as parsing and
   conversion.
4. Generics use reference types, not primitive types.
Example:
// Not allowed:
ArrayList<int> marks = new ArrayList<>();

// Allowed:
ArrayList<Integer> marks = new ArrayList<>();
marks.add(90);
marks.add(85);
Useful wrapper methods
int number = Integer.parseInt("123");       // String -> int
Integer value = Integer.valueOf("123");    // String -> Integer
String text = Integer.toString(123);       // int -> String
double price = Double.parseDouble("99.50");
boolean active = Boolean.parseBoolean("true");
Note: parseInt() returns primitive int; valueOf() returns an
Integer object.
5. Autoboxing and Unboxing
Autoboxing
Automatic conversion from a primitive value to its corresponding wrapper
object.
int number = 10;
Integer objectNumber = number; // autoboxing
Telugu: Java automatic ga int value ni Integer object ga convert
chestundi.
Unboxing
Automatic conversion from a wrapper object to its primitive value.
Integer objectNumber = 20;
int number = objectNumber; // unboxing
Telugu: Java automatic ga Integer object nundi int value ni
teesukuntundi.
More examples
List<Integer> marks = new ArrayList<>();

int score = 95;
marks.add(score);       // autoboxing: int -> Integer

int firstMark = marks.get(0); // unboxing: Integer -> int
Important caution: null unboxing
Integer count = null;
int total = count; // NullPointerException
Why? Java tries to get a primitive int from a null reference. There
is no object/value to unbox.

Safer:
int total = (count == null) ? 0 : count;
Autoboxing vs Unboxing
  Autoboxing              Unboxing
  Primitive -> Wrapper   Wrapper -> Primitive
int -> Integer     Integer -> int
Integer n = 10;       int n = integerObject;
6. Comparable Interface
Definition
Comparable<T> is used to define the natural/default ordering of
objects of a class.

A class implements Comparable<T> and overrides:
public int compareTo(T other)
Telugu explanation
Comparable ante class ki default sorting rule maname define cheyyadam.
For example, Student objects ni default ga marks ascending order lo sort
cheyyali ani decide cheyyachu.
Example: Sort students by marks
import java.util.*;

class Student implements Comparable<Student> {
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ravi", 80));
        students.add(new Student("Anu", 95));
        students.add(new Student("Kiran", 70));

        Collections.sort(students);
        System.out.println(students);
    }
}
Output order: Kiran (70), Ravi (80), Anu (95).
How does compareTo work?
this.compareTo(other): - Negative number: this should come before
other. - Zero: both are equal for this sorting rule. - Positive
number: this should come after other.

Prefer Integer.compare(a, b) rather than a - b, because subtraction
can overflow for extreme integer values.
Real-time use cases
- Employee records sorted by employee ID as the default order.
- Products sorted by product price as their natural order.
- Students sorted by roll number or marks when that is the class's
  chosen default.
7. Comparator Interface
Definition
Comparator<T> defines an external/custom comparison rule. It is useful
when the same class needs multiple sorting options.

Its main method is:
int compare(T first, T second);
Telugu explanation
Comparator ante class lo default sorting rule ni change cheyyakunda,
outside nundi different sorting rules ivvadam.

Example: Student class default ga marks batti sort avvachu. Kaani konni
situations lo name batti, konni situations lo marks descending batti
sort cheyyali. Appudu Comparator use chestham.
Example: Sort students in different ways
import java.util.*;

class Student {
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ravi", 80));
        students.add(new Student("Anu", 95));
        students.add(new Student("Kiran", 70));

        // Name ascending
        students.sort(Comparator.comparing(Student::getName));
        System.out.println("By name: " + students);

        // Marks descending
        students.sort(Comparator.comparingInt(Student::getMarks).reversed());
        System.out.println("By marks descending: " + students);
    }
}
Comparator with lambda
students.sort((s1, s2) ->
        Integer.compare(s1.getMarks(), s2.getMarks()));
Real-time use cases
- E-commerce: sort products by price, rating, or newest first.
- Employee application: sort employees by salary, name, or joining
  date.
- Student application: sort by marks, name, or roll number.
- Job portal: sort jobs by posted date, salary, or relevance.
8. Comparable vs Comparator
  Comparable                          Comparator
  Defines natural/default ordering.   Defines custom ordering.

  Package: java.lang.               Package: java.util.

  Class implements Comparable<T>.   Separate comparator object, lambda, or
method reference.

  Method: compareTo(T other).       Method: compare(T a, T b).

  Usually one natural ordering.       Many different sorting rules can be
created.
Collections.sort(list) can use    list.sort(comparator) or
it.                                 Collections.sort(list, comparator).
Interview one-line answer: Comparable defines the natural ordering
inside the class; Comparator defines external custom ordering and
supports multiple sorting strategies.
9. Primitive Types, Wrapper Classes, and Generics --- Comparison
  Feature                 Primitive               Wrapper
  Example                 int                   Integer

  Stores                  A primitive value       An object reference to
a wrapper object

  Can be null?          No                      Yes

  Can be used as a        No                      Yes
generic type argument?                          

  Has wrapper utility     No                      Yes
methods?                                        
Example collection      Not allowed as          ArrayList<Integer>
ArrayList<int>
Important points for all eight types
- byte uses Byte.
- short uses Short.
- int uses Integer.
- long uses Long.
- float uses Float.
- double uses Double.
- char uses Character.
- boolean uses Boolean.
Generics accept reference types. Therefore, use wrapper classes such as
Integer, not primitive types such as int.
Small practical example
List<Integer> scores = new ArrayList<>();
scores.add(90); // autoboxing

int score = scores.get(0); // unboxing
System.out.println(score);
10. How these concepts connect in a real application
Imagine a Student Management System:
1. Student is a class with fields such as id, name, and marks.
2. List<Student> uses generics so the list stores Student objects
   only.
3. Integer can represent a nullable student ID or marks value; int
   cannot be null.
4. When adding an int to List<Integer>, Java performs autoboxing.
5. When reading an Integer into an int, Java performs unboxing.
6. Comparable<Student> can define the default student sorting order.
7. Comparator<Student> can sort the same students by name, marks, or
   ID depending on the screen or requirement.
Example:
List<Student> students = new ArrayList<>();

// Add students...

// Custom sort by marks, highest first
students.sort(
    Comparator.comparingInt(Student::getMarks).reversed()
);
Spring Boot connection
Spring Data JPA repositories commonly use generics:
public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
- Student tells the repository which entity it manages.
- Long tells it the type of the entity's primary key.
- The repository can then provide type-safe methods such as
  findById(Long id) and save(Student student).
This is one of the most useful real-world places where generics appear
in Spring Boot.
Interview Questions and Answers
Beginner-level questions
1. What are Generics in Java?
Generics allow classes, interfaces, and methods to work with different
data types while providing compile-time type safety and reducing
casting.
2. Why do we use Generics?
To write reusable, type-safe code and avoid unnecessary casting and
runtime type errors.
3. What is a type parameter?
A type parameter is a placeholder such as T, E, K, or V that
represents a type supplied when using a generic class or method.
4. What is a generic class?
A class that declares a type parameter, for example class Box<T>.
5. What is a generic method?
A method that declares its own type parameter, for example
public <T> void print(T value).
6. Can we use primitive types in Generics?
No. Generic type arguments must be reference types. Use wrapper classes
such as Integer instead of int.
7. What are Wrapper Classes?
Wrapper classes represent primitive values as objects. For example,
Integer wraps an int, and Double wraps a double.
8. What is Autoboxing?
Automatic conversion from a primitive value to its corresponding wrapper
object, such as int to Integer.
9. What is Unboxing?
Automatic conversion from a wrapper object to its corresponding
primitive value, such as Integer to int.
10. What happens if we unbox a null wrapper?
A NullPointerException occurs because Java cannot extract a primitive
value from null.
Intermediate-level questions
11. What is the difference between a generic class and a generic method?
A generic class declares its type parameter at class level; a generic
method declares its own type parameter at method level.
12. What is Comparable?
An interface used by a class to define its natural ordering through
compareTo().
13. What is Comparator?
An interface used to define custom ordering through compare().
14. What is the difference between Comparable and Comparator?
Comparable defines the class's natural ordering, usually one default
rule. Comparator defines external sorting rules and allows multiple
sorting strategies.
15. What does compareTo() return?
A negative number if the current object comes before the other, zero if
equal for the ordering, and a positive number if it comes after.
16. Can we sort objects without implementing Comparable?
Yes. Use a Comparator, for example
students.sort(Comparator.comparing(Student::getName)).
17. Why does ArrayList use wrapper classes?
Java Collections work with objects and generic type parameters, not
primitive types. So we use ArrayList<Integer>, not ArrayList<int>.
18. Where do you see Generics in Spring Boot?
In Spring Data JPA, for example JpaRepository<Student, Long>. The
first type is the entity and the second is its primary-key type.
19. What is the benefit of Integer.compare(a, b)?
It safely compares two integers without the overflow risk that can occur
with a - b.
20. Can one class have both Comparable and Comparator sorting?
Yes. The class can implement Comparable for its natural order, while
callers can provide different Comparator rules for particular use cases.
Scenario-based interview questions
21. You have a Student list. The default sorting is by roll number, but one screen needs marks descending. What will you use?
Implement Comparable<Student> for the default roll-number ordering and
use a Comparator<Student> for marks descending.
22. You need one reusable response class for Student, Employee, and Product APIs. What will you use?
A generic class such as ApiResponse<T>, with T data.
23. Why can List<Integer> store 10 even though 10 is a primitive integer?
Java autoboxes the primitive int value into an Integer object when
adding it to the list.
24. A wrapper variable is null and your code assigns it to an int. What happens?
Unboxing throws NullPointerException. Check for null or provide a
default value first.
25. Your product screen needs sorting by price, rating, and newest date. Should you write three product classes?
No. Keep one Product class and provide different Comparator rules for
each sorting requirement.
Practice Tasks
Try these yourself before looking up solutions:
1. Create Box<T> and store a String.
2. Use the same Box<T> class to store an Integer.
3. Write a generic method that prints an array of any reference type.
4. Create List<Integer> and add primitive int values.
5. Demonstrate autoboxing and unboxing.
6. Create a Student class and implement Comparable to sort by marks
   ascending.
7. Use Comparator to sort the same students by name ascending.
8. Use Comparator to sort marks descending.
9. Create ApiResponse<T> and store a Student object in it.
10. Explain how JpaRepository<Student, Long> uses generics.
Quick revision --- remember these
- Generics = reusable code + compile-time type safety.
- Generic class = class Box<T>.
- Generic method = public <T> void print(T value).
- Wrapper = primitive represented as an object.
- Autoboxing = primitive to wrapper.
- Unboxing = wrapper to primitive.
- Comparable = natural/default ordering, compareTo().
- Comparator = custom/external ordering, compare().
- List<Integer> is valid; List<int> is invalid.
- JpaRepository<Student, Long> is a real Spring Data JPA use of
  generics.
Interview preparation tip: Don't just memorize the definitions.
Practise writing the Student sorting example without copying, explain
why you chose Comparable or Comparator, and connect
JpaRepository<Student, Long> to your Spring Boot Student project.