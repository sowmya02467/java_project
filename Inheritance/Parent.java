
// class Parent{
  

// //   Inheritance in Java (వారసత్వం)
// // 1. Inheritance అంటే ఏమిటి?
// // Inheritance అంటే ఒక class లో ఉన్న properties (variables), methods ని మరొక class ఉపయోగించుకోవడం.

// // సింపుల్‌గా చెప్పాలంటే:

// // Parent class లో ఉన్న code ని Child class మళ్లీ రాయకుండా reuse చేసుకోవచ్చు.
// // Real-time example
// // ఒక Employee Management System తీసుకుందాం.
// // - Employee → Parent class
// // - Developer → Child class
// // ప్రతి Employee కి పేరు ఉంటుంది, పని చేసే method ఉంటుంది.

// // Developer కూడా Employee కాబట్టి, ఆ properties మరియు methods ని తిరిగి ఉపయోగించుకోవచ్చు.


// // Syntax --
// // class Parent {
// //     // variables
// //     // methods
// // }

// // class Child extends Parent {
// //     // additional variables
// //     // additional methods
// // }

// //types of inheritance
// // 1.single Inheritance 
// // example :-one parent class -> one Child class
// // 2. Multilevel Inheritance
// // example :- one gradeparent -> one parent -> onechild , its extend okay
// // 3. Hierarchical Inheritance
// // example: ఒక Parent class → Multiple Child classes.
// // Important interview point:

// // Java లో Classes ద్వారా Multiple Inheritance నేరుగా support చేయదు. కానీ Interfaces ద్వారా multiple inheritance సాధ్యమవుతుంది.










//     String name = "Sowmya";  // instance variable

//     void work() {  //method = functions 
//         System.out.println("Employee is working");
//     }
// }

// class Developer extends Parent {

//     void coding() {
//         System.out.println("Developer is coding");
//     }

//     public static void main(String[] args) {

//         Developer d1 = new Developer();

//         System.out.println(d1.name);

//         d1.work();

//         d1.coding();
//     }

// }

//types of inheritance


//single inheritance
// Remember: One Parent → One Child.
// class Employee {

//     void work() {  // method= function
//         System.out.println("Employee is working");
//     }
// }

// class Developer extends Employee {

//     void coding() {
//         System.out.println("Developer is coding");
//     }

//     public static void main(String[] args) {

//         Developer d1 = new Developer();

//         d1.work();
//         d1.coding();
//     }
// }

//output = 
// // Employee is working
// Developer is coding




//multiple inheritance 
// Remember: Grandparent → Parent → Child.
//class Person {

//     void displayName() {
//         System.out.println("Person details");
//     }
// }

// class Employee extends Person {

//     void work() {
//         System.out.println("Employee is working");
//     }
// }

// class Developer extends Employee {

//     void coding() {
//         System.out.println("Developer is coding");
//     }

//     public static void main(String[] args) {

//         Developer d1 = new Developer();

//         d1.displayName();
//         d1.work();
//         d1.coding();
//     }
// }

// 3. Hierarchical Inheritance
// Meaning: Multiple Child classes inherit from one Parent class.
// class Employee {

//     void work() {
//         System.out.println("Employee is working");
//     }
// }

// class Developer extends Employee {

//     void coding() {
//         System.out.println("Developer is coding");
//     }
// }

// class Tester extends Employee {

//     void testing() {
//         System.out.println("Tester is testing");
//     }

//     public static void main(String[] args) {

//         Developer d1 = new Developer();
//         Tester t1 = new Tester();

//         d1.work();
//         d1.coding();

//         t1.work();
//         t1.testing();
//     }
// }



4. Multiple Inheritance
Not supported through Java classes
Multiple inheritance means one Child class inherits from two Parent classes.
class A {
}

class B {
}

// Not allowed in Java
// class C extends A, B {
// }
// will learn interfaces later.

// 5. Quick Revision Cheat Sheet
// Type	Structure
// Single	A → B
// Multilevel	A → B → C
// Hierarchical	A → B and A → C
// Multiple	A + B → C (not supported through classes)