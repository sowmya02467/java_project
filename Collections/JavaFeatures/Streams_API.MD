Java Streams API and Important Stream Methods
Interview preparation notes --- simple explanations, Telugu meaning,
syntax, examples, real-time use cases, and interview questions.

1. What is the Stream API?
Definition
The Java Stream API (introduced in Java 8) is used to process data
from collections and other data sources in a declarative way.

With streams, we can perform operations such as: - Filtering data -
Transforming data - Sorting data - Finding matching elements -
Calculating totals and averages - Grouping and collecting data

A stream does not store data. It processes elements from a source, such
as a List.
Telugu explanation
Stream ante data ni one by one process cheyyadaniki use chese approach.

Example: Mana daggara 100 students list undi. Andulo pass ayina students
matrame kavali ante, normal for loop rayachu. Leda Stream use chesi
filter() tho condition apply cheyyachu.

Important: Stream anedi Collection kaadu. Collection data ni store
chestundi; Stream aa data ni process chestundi.
Basic example
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
               .filter(number -> number > 25)
               .forEach(System.out::println);
    }
}
Output:
30
40
50
Understand the flow
List source
    |
    v
stream()
    |
    v
filter(number > 25)
    |
    v
forEach(print)
    |
    v
30, 40, 50
2. Why do we use Streams?
1. Less repetitive code for common data-processing tasks.
2. Makes filtering, mapping, sorting, and grouping readable.
3. Supports functional-style programming with lambda expressions.
4. Supports sequential and parallel processing.
5. Can combine multiple operations into a pipeline.
Traditional loop vs Stream
Using a for loop:
List<Integer> numbers = List.of(10, 20, 30, 40, 50);
List<Integer> result = new ArrayList<>();

for (Integer number : numbers) {
    if (number > 25) {
        result.add(number);
    }
}

System.out.println(result);
Using a Stream:
List<Integer> numbers = List.of(10, 20, 30, 40, 50);

List<Integer> result = numbers.stream()
        .filter(number -> number > 25)
        .toList();

System.out.println(result);
Both produce [30, 40, 50].

Telugu: For loop lo list create chesi, condition check chesi, result add
chestham. Stream lo filter() condition ni apply chestundi, toList()
result ni list ga istundi.
3. How does a Stream pipeline work?
A Stream pipeline normally has three parts:
1. Source --- where data comes from, such as a List or Set.
2. Intermediate operations --- transform or filter the stream; they
   return another Stream.
3. Terminal operation --- produces a result or side effect and
   finishes the pipeline.
Example:
List<String> names = List.of("Anu", "Ravi", "Arun", "Kiran");

List<String> result = names.stream()             // source
        .filter(name -> name.startsWith("A"))    // intermediate
        .map(String::toUpperCase)                // intermediate
        .toList();                               // terminal

System.out.println(result);
Output:
[ANU, ARUN]
Telugu explanation
- Source: data ekkada nundi vastundi?
- Intermediate: data meeda filtering or transformation chestham.
- Terminal: final result ni collect/print/count chestham.
Important: Intermediate operations are lazy. They generally do not
process elements until a terminal operation is called.
4. Main Stream Methods
A. stream()
Purpose
Creates a sequential stream from a Collection.
Syntax
collection.stream()
Example
List<String> names = List.of("Anu", "Ravi", "Kiran");

names.stream()
     .forEach(System.out::println);
Telugu: List data ni Stream processing ki ready chestundi.
B. filter()
Purpose
Selects only the elements that satisfy a condition.
Syntax
stream.filter(element -> condition)
Example
List<Integer> numbers = List.of(10, 15, 20, 25, 30);

List<Integer> evenNumbers = numbers.stream()
        .filter(number -> number % 2 == 0)
        .toList();

System.out.println(evenNumbers);
Output:
[10, 20, 30]
Telugu: Condition true ayina elements matrame select chestundi.

Real-time use cases: - Find employees whose salary is above ₹50,000. -
Find active users. - Find students who passed. - Find products whose
price is below a given amount.
C. map()
Purpose
Transforms each element into another value.
Syntax
stream.map(element -> transformedValue)
Example
List<String> names = List.of("anu", "ravi", "kiran");

List<String> upperNames = names.stream()
        .map(name -> name.toUpperCase())
        .toList();

System.out.println(upperNames);
Output:
[ANU, RAVI, KIRAN]
Telugu: Prathi element ni vere form/value ga convert chestundi. Number
ni square cheyyadam, name ni uppercase cheyyadam, Student object nundi
student name matrame extract cheyyadam.

Real-time example --- extract student names:
List<Student> students = getStudents();

List<String> studentNames = students.stream()
        .map(Student::getName)
        .toList();
D. flatMap()
Purpose
Transforms each element into a stream and then flattens all resulting
streams into one stream.
Telugu explanation
List lopala multiple lists unnayi anukondi. flatMap() vatini oka
single stream ga combine chestundi.
Example
List<List<String>> departments = List.of(
        List.of("Anu", "Ravi"),
        List.of("Kiran", "Meena")
);

List<String> allNames = departments.stream()
        .flatMap(List::stream)
        .toList();

System.out.println(allNames);
Output:
[Anu, Ravi, Kiran, Meena]
Real-time use cases: - Get all products from multiple orders. - Get all
skills from a list of employees. - Get all students from multiple
classrooms.
map() vs flatMap()
  map()                             flatMap()
  One input element becomes one       One input element can produce
output element.                     multiple output elements.

  Does not flatten nested streams.    Flattens the resulting streams.
Example: Student -> student name.  Example: Department -> all
employees in departments.
E. distinct()
Purpose
Removes duplicate elements according to their equality.
List<Integer> numbers = List.of(10, 20, 10, 30, 20);

List<Integer> uniqueNumbers = numbers.stream()
        .distinct()
        .toList();

System.out.println(uniqueNumbers);
Output:
[10, 20, 30]
Telugu: Duplicate values remove chesi unique values matrame istundi.

For custom objects, distinct() uses equals() and hashCode() to
determine duplicates. Make sure those methods represent the equality you
need.
F. sorted()
Purpose
Sorts stream elements.
Natural order example
List<Integer> numbers = List.of(40, 10, 30, 20);

List<Integer> sortedNumbers = numbers.stream()
        .sorted()
        .toList();

System.out.println(sortedNumbers);
Output:
[10, 20, 30, 40]
Custom order example
List<Integer> descending = numbers.stream()
        .sorted(Comparator.reverseOrder())
        .toList();

System.out.println(descending);
Output:
[40, 30, 20, 10]
Sort objects by a field
List<Student> sortedStudents = students.stream()
        .sorted(Comparator.comparing(Student::getName))
        .toList();
Telugu: sorted() default order lo sort chestundi. Custom sorting kosam
Comparator pass cheyyachu.
G. limit()
Purpose
Keeps only the first N elements.
List<Integer> numbers = List.of(10, 20, 30, 40, 50);

List<Integer> firstThree = numbers.stream()
        .limit(3)
        .toList();

System.out.println(firstThree);
Output: [10, 20, 30]

Use case: Show the first 5 newest products after sorting by date.
H. skip()
Purpose
Skips the first N elements.
List<Integer> numbers = List.of(10, 20, 30, 40, 50);

List<Integer> remaining = numbers.stream()
        .skip(2)
        .toList();

System.out.println(remaining);
Output: [30, 40, 50]

Use case: Basic pagination. For large databases, use database pagination
through Spring Data rather than loading every row and skipping in
memory.
I. forEach()
Purpose
Performs an action for each element. It is a terminal operation.
List<String> names = List.of("Anu", "Ravi", "Kiran");

names.stream()
     .forEach(name -> System.out.println(name));
Short form:
names.stream().forEach(System.out::println);
Telugu: Prathi element meeda oka action perform chestundi, example print
cheyyadam.

Note: Avoid modifying shared external state inside stream operations.
Prefer collecting a result.
J. toList()
Purpose
Collects stream elements into an unmodifiable List (Java 16+).
List<String> names = List.of("anu", "ravi");

List<String> upperNames = names.stream()
        .map(String::toUpperCase)
        .toList();
Important: The returned list is unmodifiable. Calling add() or
remove() on it throws UnsupportedOperationException.

For a mutable list:
List<String> mutableNames = names.stream()
        .map(String::toUpperCase)
        .collect(Collectors.toCollection(ArrayList::new));
K. collect()
Purpose
Collects stream elements into a result container or summary using a
Collector.
Example: collect into a List
List<String> result = names.stream()
        .filter(name -> name.startsWith("A"))
        .collect(Collectors.toList());
Example: collect into a Set
Set<String> uniqueNames = names.stream()
        .collect(Collectors.toSet());
Example: join strings
String joined = names.stream()
        .collect(Collectors.joining(", "));

System.out.println(joined);
collect() is useful for building lists, sets, maps, grouped results,
and joined strings.
L. count()
Purpose
Returns the number of elements in the stream. It is a terminal operation
and returns long.
long count = numbers.stream()
        .filter(number -> number > 20)
        .count();

System.out.println(count);
Telugu: Condition satisfy ayina elements enni unnayo count chestundi.
M. min() and max()
Purpose
Finds the minimum or maximum element using natural ordering or a
Comparator. Both return Optional<T>.
List<Integer> numbers = List.of(40, 10, 30, 20);

Optional<Integer> min = numbers.stream().min(Integer::compareTo);
Optional<Integer> max = numbers.stream().max(Integer::compareTo);

System.out.println(min.orElse(0)); // 10
System.out.println(max.orElse(0)); // 40
For objects:
Optional<Student> topStudent = students.stream()
        .max(Comparator.comparingInt(Student::getMarks));
Why Optional? The stream may be empty, so there may be no minimum or
maximum value.
N. findFirst() and findAny()
findFirst()
Returns the first element in the stream encounter order, if present.
Optional<Integer> first = numbers.stream().findFirst();
findAny()
Returns some element, if present. It is especially useful when working
with parallel streams, where the selected element may not be
predictable.
Optional<Integer> any = numbers.stream().findAny();
Both return Optional<T>.
O. anyMatch(), allMatch(), and noneMatch()
These methods check whether elements satisfy a condition. They return
boolean and are short-circuiting terminal operations.
List<Integer> numbers = List.of(10, 20, 30, 40);

boolean hasEven = numbers.stream()
        .anyMatch(number -> number % 2 == 0);

boolean allPositive = numbers.stream()
        .allMatch(number -> number > 0);

boolean noNegative = numbers.stream()
        .noneMatch(number -> number < 0);
- anyMatch() --- at least one element matches.
- allMatch() --- every element matches.
- noneMatch() --- no element matches.
Telugu: - anyMatch: Okkati match ayina chaalu. - allMatch: Anni match
avvali. - noneMatch: Okka element kuda match avvakudadhu.
P. reduce()
Purpose
Combines stream elements into one result.

Example: sum all numbers.
List<Integer> numbers = List.of(10, 20, 30, 40);

int sum = numbers.stream()
        .reduce(0, (total, number) -> total + number);

System.out.println(sum); // 100
Here: - 0 is the identity/starting value. - total is the accumulated
result. - number is the current element.

Short form for numeric streams:
int sum = numbers.stream()
        .mapToInt(Integer::intValue)
        .sum();
Telugu: Multiple values ni combine chesi oka single value create
chestundi, example total sum.
Q. peek()
Purpose
Allows you to observe elements as they pass through a pipeline, commonly
for debugging.
List<Integer> result = numbers.stream()
        .filter(number -> number > 10)
        .peek(number -> System.out.println("After filter: " + number))
        .toList();
Do not use peek() as the main place for business logic or required
side effects. Stream execution is lazy, and optimizations may affect
whether an intermediate action runs.
R. mapToInt(), mapToLong(), and mapToDouble()
These convert an object stream into a primitive stream.
List<Integer> numbers = List.of(10, 20, 30);

int sum = numbers.stream()
        .mapToInt(Integer::intValue)
        .sum();

double average = numbers.stream()
        .mapToInt(Integer::intValue)
        .average()
        .orElse(0.0);
Primitive streams provide numeric methods such as sum(), average(),
min(), and max().
5. Intermediate vs Terminal Operations
Intermediate operations
They return another stream and are generally lazy.

Common examples: - filter() - map() - flatMap() - distinct() -
sorted() - limit() - skip() - peek()
Terminal operations
They produce a result, perform a final action, or finish the pipeline.

Common examples: - forEach() - toList() - collect() - count() -
reduce() - min() - max() - findFirst() - findAny() -
anyMatch() - allMatch() - noneMatch()
  Intermediate                        Terminal
  Returns a Stream (or a specialized  Returns a result or performs a
stream).                            final action.

  Lazy in normal stream pipelines.    Triggers pipeline execution.
Example: filter()                 Example: count()
Remember: A stream can have only one terminal operation. After a
terminal operation consumes it, do not reuse that same stream.
6. Optional --- why do Stream methods return it?
Methods such as findFirst(), findAny(), min(), and max() return
Optional<T> because a stream may be empty.

Example:
Optional<Integer> result = List.<Integer>of()
        .stream()
        .findFirst();

int value = result.orElse(0);
Useful Optional methods: - isPresent() --- checks whether a value
exists. - ifPresent() --- runs an action if a value exists. -
orElse(defaultValue) --- returns the value or a default. -
orElseGet(supplier) --- calculates a default only when needed. -
orElseThrow() --- returns the value or throws an exception.

Avoid calling get() without checking whether a value is present.
7. Real-time example --- Student Management System
Assume the Student class has: - id - name - marks - place
Find students who passed
List<Student> passedStudents = students.stream()
        .filter(student -> student.getMarks() >= 35)
        .toList();
Get only student names
List<String> names = students.stream()
        .map(Student::getName)
        .toList();
Sort students by marks, highest first
List<Student> sortedByMarks = students.stream()
        .sorted(Comparator.comparingInt(Student::getMarks).reversed())
        .toList();
Find the highest marks
Optional<Student> topper = students.stream()
        .max(Comparator.comparingInt(Student::getMarks));
Count students who passed
long passCount = students.stream()
        .filter(student -> student.getMarks() >= 35)
        .count();
Check whether any student failed
boolean hasFailed = students.stream()
        .anyMatch(student -> student.getMarks() < 35);
Group students by place
Map<String, List<Student>> studentsByPlace = students.stream()
        .collect(Collectors.groupingBy(Student::getPlace));
Calculate average marks
double averageMarks = students.stream()
        .mapToInt(Student::getMarks)
        .average()
        .orElse(0.0);
These examples show how the same Student list can be filtered,
transformed, sorted, counted, checked, grouped, and summarised.
8. Stream API in Spring Boot
Suppose your service gets students from a repository:
List<Student> students = studentRepository.findAll();
You can process the returned list using streams:
public List<String> getPassedStudentNames() {
    return studentRepository.findAll()
            .stream()
            .filter(student -> student.getMarks() >= 35)
            .map(Student::getName)
            .toList();
}
Flow:
Controller
    |
    v
StudentService
    |
    v
StudentRepository.findAll()
    |
    v
List<Student>
    |
    v
stream()
    |
    v
filter() -> map() -> toList()
    |
    v
List<String>
Important: findAll() fetches records from the database first. The
Stream operations above run in Java on the returned collection. For very
large datasets, consider filtering, sorting, aggregation, or pagination
in the database using repository queries instead of loading everything
into memory.
9. Sequential Stream vs Parallel Stream
Sequential stream
numbers.stream()
       .filter(number -> number > 10)
       .toList();
Processes using a sequential stream.
Parallel stream
numbers.parallelStream()
       .filter(number -> number > 10)
       .toList();
Allows processing elements in parallel using the Fork/Join common pool
by default.
Difference
  Sequential stream                   Parallel stream
  Processes sequentially.             Can process elements concurrently.

  Usually simpler to reason about.    Needs care with shared state and
ordering.
Often suitable for small or         May help for large, CPU-heavy
ordinary tasks.                     independent tasks after
measurement.
Do not assume parallel streams are always faster. They can add overhead,
use shared worker resources, and be unsuitable for blocking I/O or tasks
with shared mutable state. Measure before choosing them.
10. Important Stream Rules and Common Mistakes
1. A Stream does not store data; it processes data from a source.
2. Intermediate operations are lazy until a terminal operation runs.
3. A stream should not be reused after a terminal operation.
4. map() transforms; filter() selects.
5. flatMap() transforms and flattens nested streams.
6. toList() returns an unmodifiable list in modern Java.
7. findFirst(), findAny(), min(), and max() return Optional.
8. count() returns long, not int.
9. Avoid changing shared variables or collections inside stream
   operations.
10. For large database datasets, prefer database filtering and
    pagination where appropriate.
11. Interview Questions and Answers
Beginner-level
1. What is the Stream API in Java?
The Stream API, introduced in Java 8, processes data from sources such
as collections using operations like filtering, mapping, sorting, and
reducing.
2. Is Stream a Collection?
No. A Collection stores data; a Stream processes data from a source.
3. What are the three parts of a Stream pipeline?
Source, intermediate operations, and terminal operation.
4. What is an intermediate operation?
An operation that transforms or filters a stream and returns another
stream, such as filter() or map().
5. What is a terminal operation?
An operation that produces a result or final action and triggers
pipeline processing, such as collect(), count(), or forEach().
6. What is lazy evaluation in Streams?
Intermediate operations are not executed immediately. Processing starts
when a terminal operation is invoked.
7. What is filter()?
It selects elements that satisfy a given condition.
8. What is map()?
It transforms each stream element into another value.
9. What is flatMap()?
It transforms each element into a stream and flattens the resulting
streams into one stream.
10. What is the difference between map() and flatMap()?
map() transforms each element; flatMap() transforms and flattens
nested streams.
Intermediate-level
11. What is the difference between findFirst() and findAny()?
findFirst() returns the first element in encounter order. findAny()
returns any available element and may be useful with parallel streams.
12. What is the difference between anyMatch(), allMatch(), and noneMatch()?
anyMatch() checks whether at least one element matches; allMatch()
checks whether all match; noneMatch() checks whether no element
matches.
13. What does reduce() do?
It combines stream elements into one result, such as calculating a sum.
14. What is collect() used for?
It gathers stream elements into a collection or another result, such as
a List, Set, Map, grouped result, or joined String.
15. What is the difference between toList() and collect(Collectors.toList())?
Stream.toList() returns an unmodifiable list.
collect(Collectors.toList()) does not guarantee a particular
mutability or implementation; use
Collectors.toCollection(ArrayList::new) when you specifically need a
mutable ArrayList.
16. Can we reuse a Stream?
No. Once a terminal operation has consumed a stream, it should not be
reused. Create a new stream from the source.
17. What is distinct()?
It removes duplicate elements according to their equality.
18. What does sorted() do?
It sorts elements using natural order or a supplied Comparator.
19. Why does findFirst() return Optional?
Because the stream may be empty and there may be no element to return.
20. What is peek() used for?
It is mainly useful for observing elements during pipeline processing,
often for debugging. It should not be used for essential business logic.
Scenario-based questions
21. You have 1,000 students and need only students who passed. Which method will you use?
Use filter() with the pass condition.
students.stream()
        .filter(student -> student.getMarks() >= 35)
        .toList();
22. You need only student names from a list of Student objects. Which method will you use?
Use map() to transform each Student into its name.
students.stream()
        .map(Student::getName)
        .toList();
23. You have a list of orders, and every order contains multiple products. You need one list of all products. Which method will you use?
Use flatMap() to flatten the product streams from all orders.
24. You need the highest-paid employee. Which methods will you use?
Use max() with a Comparator.
employees.stream()
        .max(Comparator.comparing(Employee::getSalary));
25. You need to know whether every student passed. Which method will you use?
Use allMatch().
students.stream()
        .allMatch(student -> student.getMarks() >= 35);
26. You need the total of all product prices. Which method can you use?
Use mapToDouble() followed by sum().
double total = products.stream()
        .mapToDouble(Product::getPrice)
        .sum();
27. You need to group employees by department. Which method will you use?
Use collect(Collectors.groupingBy(Employee::getDepartment)).
28. Does a Stream change the original List?
Intermediate stream operations such as filter() and map() do not
modify the source list by themselves. However, side effects in
user-provided operations can modify external or source state, so avoid
them.
29. Are parallel streams always faster?
No. Parallel processing has overhead and depends on data size, task
cost, hardware, ordering needs, and shared resources. Measure
performance before using it.
30. Where have you used Streams in a Spring Boot application?
A good example is processing the list returned by
studentRepository.findAll() to filter passed students, extract names,
sort by marks, or calculate an average. For large datasets, database
queries and pagination are often more efficient.
12. Practice Tasks
Try to write these without copying the examples:
1. Given [10, 15, 20, 25, 30], filter only even numbers.
2. Convert a list of names to uppercase using map().
3. Remove duplicate numbers using distinct().
4. Sort numbers in ascending and descending order.
5. Get the first three elements using limit().
6. Skip the first two elements using skip().
7. Count numbers greater than 20.
8. Find the maximum and minimum number.
9. Check whether any number is negative.
10. Check whether all numbers are positive.
11. Calculate the sum and average of numbers.
12. Given a list of students, get only their names.
13. Find students who passed.
14. Sort students by marks descending.
15. Find the topper.
16. Group students by place.
17. Given nested lists of names, use flatMap() to create one list.
18. Write a Spring Boot service method that returns the names of passed
    students.
Quick Revision
  Method                        Main purpose
  stream()                    Create a stream from a collection
filter()                    Select matching elements
map()                       Transform elements
flatMap()                   Transform and flatten nested streams
distinct()                  Remove duplicates
sorted()                    Sort elements
limit()                     Keep first N elements
skip()                      Skip first N elements
forEach()                   Perform an action for each element
toList()                    Produce an unmodifiable List
collect()                   Gather elements into a result
count()                     Count elements
min() / max()             Find minimum / maximum
findFirst() / findAny()   Find an element
anyMatch()                  At least one matches
allMatch()                  All match
noneMatch()                 None match
reduce()                    Combine elements into one result
peek()                      Observe elements, often for debugging
mapToInt()                  Convert to an IntStream
mapToLong()                 Convert to a LongStream
mapToDouble()               Convert to a DoubleStream

Interview tip: Be ready to explain filter(), map(), flatMap(),
collect(), reduce(), and Optional with a Student Management System
example. Practise writing each one yourself and explain the input type
and output type.