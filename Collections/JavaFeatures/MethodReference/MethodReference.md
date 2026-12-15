
Continued from your past chat
se, in method reference, use the all types and explain with example breafly okay the 4 methods
Sure, frd! ❤️ In Java 8, Method References have 4 types. Let's understand all four briefly with syntax, examples, and output.

Java 8 – Four Types of Method References
Definition: Method Reference is a shorthand way of writing a Lambda Expression by referring to an already existing method.

Telugu: Lambda expression లో method ని మళ్ళీ రాయకుండా, already existing method ని direct గా refer చేయడాన్ని Method Reference అంటారు.

Operator: ::

1. Reference to a Static Method
Syntax:

ClassName::staticMethodName

Example:

import java.util.function.Function;

class StaticReference {
    public static void main(String[] args) {

        Function<String, Integer> convert = Integer::parseInt;

        System.out.println(convert.apply("100"));
    }
}

Output:

100
Explanation:

Integer.parseInt() is a static method.

It converts String into Integer.

Integer::parseInt refers to that existing method.

Telugu: Static method ని class name ద్వారా reference చేస్తాము.

2. Reference to an Instance Method of a Particular Object
Syntax:

objectName::methodName

Example:

import java.util.function.Consumer;

class InstanceReference {
    public static void main(String[] args) {

        Consumer<String> print = System.out::println;

        print.accept("Hello Java");
    }
}

Output:

Hello Java
Explanation:

System.out is an existing object.

println() is its instance method.

System.out::println refers to that method.

Telugu: Already create అయిన object ద్వారా instance method ని reference చేస్తాము.

3. Reference to an Instance Method of an Arbitrary Object of a Particular Type
Syntax:

ClassName::instanceMethodName

Example:

import java.util.function.Function;

class ArbitraryReference {
    public static void main(String[] args) {

        Function<String, String> upper = String::toUpperCase;

        System.out.println(upper.apply("hello"));
    }
}

Output:

HELLO
Explanation:

String::toUpperCase refers to the String class's instance method.

The input String becomes the object on which the method is called.

Here, "hello" becomes "HELLO".

Telugu: మనం ముందుగా object create చేయము. Input గా వచ్చిన object మీద method execute అవుతుంది.

4. Constructor Reference
Syntax:

ClassName::new

Example:

import java.util.function.Supplier;
import java.util.ArrayList;

class ConstructorReference {
    public static void main(String[] args) {

        Supplier<ArrayList<String>> createList = ArrayList::new;

        ArrayList<String> names = createList.get();

        names.add("Sowmya");

        System.out.println(names);
    }
}

Output:

[Sowmya]
Explanation:

ArrayList::new refers to the ArrayList constructor.

get() creates a new ArrayList object.

Telugu: Constructor ని direct గా call చేయకుండా, constructor reference ద్వారా కొత్త object create చేస్తాము.

Quick revision – All four types
Type

Syntax

Example

Static method

ClassName::staticMethod

Integer::parseInt

Particular object

object::method

System.out::println

Arbitrary object

ClassName::method

String::toUpperCase

Constructor

ClassName::new

ArrayList::new

Easy trick to remember:

Static → Class name

Particular instance → Object name

Arbitrary instance → Class name

Constructor → new

Interview question
Q: What is the difference between the 2nd and 3rd types?

2nd type: We already have an object. Example: System.out::println.

3rd type: The input object is used to call the method. Example: String::toUpperCase.

Frd, remember one important point: All method references must match the abstract method signature of their target Functional Interface.

Next, we can practise writing all four types yourself with small Java programs. ❤️

see, i want method reference contect syntax, example, and types , and use cases , and interview question okay , i want to save in md file okay in my repo
Absolutely, frd! ❤️ I've prepared complete Java Method References notes in Markdown format, ready for your GitHub Java repository.

MD file created
What's included?
Definition – English and Telugu explanation

Syntax

Lambda Expression vs Method Reference

All 4 types with Java examples and outputs

Real-time use cases

Method References with Stream API

Important rules

10 interview questions with answers

Practice questions

Quick revision table

Java_Method_References.md

Markdown · Java 8 · Complete notes

Download Java Method References Notes⁠

Add it to your GitHub repository
Save the downloaded file inside your project:

java_project/
└── java-8/
    └── MethodReferences/
        └── Java_Method_References.md
Then commit it:

git add .
git commit -m "Add Java method references notes"
git push

Keep this notes format for your upcoming Java topics too. We'll build your Java revision repository step by step! ❤️


Java_Method_References.md
Document




Java 8 – Method References
1. Definition
A Method Reference is a shorthand way of writing a Lambda Expression when the lambda simply calls an already existing method.

It lets us refer to a method without calling it immediately.

Telugu explanation: Lambda expression లో already ఉన్న method ని మళ్ళీ రాయకుండా, ఆ method ని direct గా refer చేయడాన్ని Method Reference అంటారు.

Introduced in Java 8.
Uses the :: operator.
Commonly used with Functional Interfaces and Stream API.
The referenced method must be compatible with the functional interface's abstract method.
2. Syntax
ClassName::staticMethodName
objectName::instanceMethodName
ClassName::instanceMethodName
ClassName::new
The exact syntax depends on which type of method reference is being used.

3. Lambda Expression vs Method Reference
Lambda expression:

Consumer<String> printer = name -> System.out.println(name);
Method reference:

Consumer<String> printer = System.out::println;
Both perform the same operation. The method reference is shorter because println() already exists.

4. Four Types of Method References
Type 1: Reference to a Static Method
Syntax

ClassName::staticMethodName
Example

import java.util.function.Function;

class StaticMethodReference {
    public static void main(String[] args) {
        Function<String, Integer> convert = Integer::parseInt;

        System.out.println(convert.apply("123"));
    }
}
Output

123
Explanation

parseInt() is a static method of the Integer class.
Integer::parseInt refers to that existing static method.
Function<String, Integer> accepts a String and returns an Integer.
Use cases

Reusing static utility methods.
Converting values, such as Integer::parseInt.
Calling helper methods such as Math::abs.
Type 2: Reference to an Instance Method of a Particular Object
Syntax

objectName::instanceMethodName
Example

import java.util.function.Consumer;

class ParticularObjectReference {
    public static void main(String[] args) {
        Consumer<String> printer = System.out::println;

        printer.accept("Hello Java");
    }
}
Output

Hello Java
Explanation

System.out is an existing object.
println() is an instance method of that object.
System.out::println refers to that method.
Use cases

Printing values using System.out::println.
Calling a method on an already-created service or helper object.
Reusing an existing object's method as a callback.
Type 3: Reference to an Instance Method of an Arbitrary Object of a Particular Type
Syntax

ClassName::instanceMethodName
Example

import java.util.function.Function;

class ArbitraryObjectReference {
    public static void main(String[] args) {
        Function<String, String> upperCase = String::toUpperCase;

        System.out.println(upperCase.apply("hello java"));
    }
}
Output

HELLO JAVA
Explanation

toUpperCase() is an instance method of String.
No particular String object is specified before ::.
The input passed to apply() becomes the object on which toUpperCase() is called.
This is equivalent to:

Function<String, String> upperCase = text -> text.toUpperCase();
Use cases

Transforming values in a Stream pipeline.
Calling methods on each element in a collection.
Examples: String::toUpperCase, String::trim, String::length.
Type 4: Constructor Reference
Syntax

ClassName::new
Example

import java.util.ArrayList;
import java.util.function.Supplier;

class ConstructorReference {
    public static void main(String[] args) {
        Supplier<ArrayList<String>> createList = ArrayList::new;

        ArrayList<String> names = createList.get();
        names.add("Sowmya");

        System.out.println(names);
    }
}
Output

[Sowmya]
Explanation

ArrayList::new refers to the ArrayList constructor.
Supplier has no input and returns a value.
Calling get() creates and returns a new ArrayList.
Use cases

Creating objects through functional interfaces.
Creating objects while processing streams.
Example: Person::new, ArrayList::new.
5. Quick Revision Table
Type	Syntax	Example
Static method reference	ClassName::staticMethod	Integer::parseInt
Particular object's instance method	object::instanceMethod	System.out::println
Arbitrary object's instance method	ClassName::instanceMethod	String::toUpperCase
Constructor reference	ClassName::new	ArrayList::new
Memory trick

Static method → Class name.
Particular object → Object name.
Arbitrary object → Class name, with an instance method.
Constructor → new.
6. Method References with Stream API
Method references are often used to make Stream pipelines shorter and clearer.

import java.util.Arrays;
import java.util.List;

class StreamMethodReference {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("sowmya", "ravi", "priya");

        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);
    }
}
Output

SOWMYA
RAVI
PRIYA
Here:

names.stream() creates a Stream from the list.
map(String::toUpperCase) transforms each name to uppercase.
forEach(System.out::println) prints each result.
7. Important Rules
Method references use the :: operator.
They are a shorthand for suitable lambda expressions; they do not execute the method at the point where the reference is written.
A method reference needs a target type, commonly a Functional Interface.
The referenced method's parameter and return types must be compatible with the functional interface's abstract method.
A method reference can refer to static methods, instance methods, and constructors.
A Stream can use method references in operations such as map() and forEach().
8. Interview Questions and Answers
Q1. What is a Method Reference in Java?
A Method Reference is a shorthand form of a Lambda Expression that refers to an existing method instead of writing the method call inside the lambda.

Q2. Which operator is used for Method References?
The double-colon operator: ::.

Q3. How many types of Method References are there?
There are four commonly taught types:

Reference to a static method.
Reference to an instance method of a particular object.
Reference to an instance method of an arbitrary object of a particular type.
Constructor reference.
Q4. What is the difference between the second and third types?
Second type: The object is already specified. Example: System.out::println.
Third type: The object is supplied as the input to the functional interface method. Example: String::toUpperCase.
Q5. What is a Constructor Reference?
A Constructor Reference refers to a class constructor using ClassName::new. It can be used with a compatible functional interface to create objects.

Q6. Can we use Method References with Stream API?
Yes. For example:

names.stream()
     .map(String::toUpperCase)
     .forEach(System.out::println);
Q7. Is a Method Reference executed immediately?
No. It provides a reference to a method. The method is invoked later when the functional interface's abstract method is called.

Q8. What is the relationship between Lambda Expressions and Method References?
A Method Reference is a shorter alternative to a lambda expression when the lambda only calls an existing compatible method.

Q9. Can every Lambda Expression be converted into a Method Reference?
No. A method reference is possible only when the lambda's behavior matches an existing method or constructor with a compatible signature.

Q10. Which functional interface is used in the constructor reference example?
Supplier<ArrayList<String>>, because Supplier<T> takes no input and returns a value of type T.

9. Practice Questions
Write a static method reference using Integer::parseInt.

Write a particular-object method reference using System.out::println.

Convert this lambda into a method reference:

Function<String, String> result = name -> name.toUpperCase();
Create an ArrayList<String> using a constructor reference.

Use map() and forEach() with method references to print a list of names in uppercase.

10. Final Summary
Method Reference = Shorter way to refer to an existing method.

Remember the four patterns:

Integer::parseInt       // Static method
System.out::println     // Particular object's instance method
String::toUpperCase     // Arbitrary object's instance method
ArrayList::new          // Constructor reference
