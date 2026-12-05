class Methods {
//java methods = javascript functions, write one call where ever u want and , multiple times

// myfirst method 
// syntax of methods  
// accessModifier static returnType methodName(parameters) {
//     // method body
// } 
static void greet()
{
    System.out.println("hoeelo sowmya");
}


//assignment okay 
static void welcome()
{
    System.out.println("Welcome to Java Learning");
}


//method with name paramaters
static void nameDisplay( String name){
    System.out.println("my name is "+ name);
}


//assignment 2
static void add(int num1, int num2){
    System.out.println(num1 + num2);
}
//here num1, num2 are parameters
static void multiplay(int num1, int num2){
    System.out.println(num1 * num2);
}

// Methods with Return Values

static int  subtract(int c, int d){
    return c - d;
}






// Java Method Overloading
// 1. What is Method Overloading?
// Method Overloading means creating multiple methods with the same name but different parameters in the same class.
//use case - We use it when we want to perform similar operations with different inputs.

static int  multiply(int a, int b){
    return a * b;
}

static int multiply(int a, int b, int c){
    return a * b * c;
}

static double multiply(double a, double b){
    return a * b ;
}


//Java Constructors
// 1. What is a Constructor?
// A constructor is a special block in Java that is used to initialize an object.

// Whenever we create an object using new, its constructor is called automatically.

// Think of it this way:
// - Method → Performs an operation.
// - Constructor → Initializes an object.
//Student() {
//     System.out.println("Student object created");
// }
// 5. Important rules
// 1. Constructor name must match the class name.
// 2. A constructor has no return type.
// 3. A constructor is called automatically when an object is created.
// 4. Constructors can have parameters.
// 5. Constructors can be overloaded.
// 6. If you don't write any constructor, Java provides a default constructor automatically.

// Methods(){
//     System.out.println("Employee object created");
// }

//now Parameterized Constructor in Java
// 1. What is a Parameterized Constructor?
// A constructor that accepts parameters is called a Parameterized Constructor.

// We use it to initialize an object with different values when creating it.

// 5. Important rules
// 1. Constructor name must match the class name.
// 2. Constructor must not have a return type.
// 3. Parameters must have data types in Java.
// 4. Arguments must match the parameter types.
// 5. Constructor executes automatically when an object is created.

// Methods(String name, int age , String course){
//     System.out.println(name);
//      System.out.println(age);
//       System.out.println(course);

// }
// Constructor Overloading in Java
// 1. What is Constructor Overloading?
// Constructor overloading means creating multiple constructors in the same class with different parameters.

// Just like Method Overloading, but here we overload constructors.


// Methods(String name){
//     System.out.println(name);
// }
// Methods(String name, int age){
//         System.out.println(name);
//             System.out.println(age);
// }

// this Keyword in Java
// 1. What is this?
// The this keyword refers to the current object.

// String name;
// int age;
// Methods(String name, int age){
//     this.name = name; // this.name = instance variable belonging to the current object
//     this.age = age;
// }



//Constructor Chaining using this()
// 1. What is Constructor Chaining?
// Constructor chaining means calling one constructor from another constructor in the same class.

// Methods() {
//         this("Sowmya");
//         System.out.println("Default constructor");
//     }

//     Methods(String name) {
//         System.out.println(name);
//     }


























 public static void main(String[] args){

//constructor channing with this 
   Methods s1 = new Methods();
















// greet();
// welcome();

// welcome();
// nameDisplay("sowmya");
// multiplay(5, 4); // arguments



// int result = subtract(50, 20);
// System.out.println(result);


//printing the the out put of method verloading
// System.out.println(multiply(2, 10));
// System.out.println(multiply(2, 10, 3));
// System.out.println(multiply(1.0, 10.0));





//constructors

// Methods m1 = new Methods("lipika");

//this method
// Methods e1 = new Methods("architha", 24);
// System.out.println(e1.name);
// System.out.println(e1.age);


//constructor chaining 

    }
}