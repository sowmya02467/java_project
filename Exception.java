class Exception{

    // this we will learn in exception okay 
//     Java Exception Handling – Roadmap
// 1. What is an Exception?
// 2. Types of Errors and Exceptions
// 3. try and catch
// 4. Multiple catch blocks
// 5. finally
// 6. throw keyword
// 7. throws keyword
// 8. Checked vs Unchecked Exceptions
// 9. Custom Exceptions
// 10. Exception Handling in real-time projects



// Topic 1: What is an Exception?
// An exception is an unexpected problem that occurs while a program is running and interrupts its normal execution.


    public static void main(String[] args){
        //  int balance = 10000;
        // int withdraw = 0;

        // int result = balance / withdraw;

        // System.out.println(result);
        // System.out.println("Transaction completed");


//we get this error Exception in thread "main" java.lang.ArithmeticException: / by zero
        // at Exception.main(Exception.java:26)

//         Why do we need Exception Handling?
// We don't want our application to crash unexpectedly. We want to handle errors gracefully and continue where possible.

// Term	Meaning
// Error	A problem that may prevent normal program execution
// Exception	An unexpected event during execution
// Exception Handling	Managing exceptions so the application can respond properly,
// Topic 2: Types of Exceptions in Java
// Java exceptions are broadly divided into two categories:
// 1. Checked Exceptions

// These are checked by the compiler at compile time. You must handle them or declare them using throws.

// Example: IOException, SQLException, FileNotFoundException.

// 2. Unchecked Exceptions

// These occur at runtime. The compiler does not force you to handle them.

// Example: ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException.
// Unchecked exception:
// example:
// int a = 10;
// int b = 0;

// System.out.println(a / b);
// Checked exception:

// import java.io.FileReader;

// public class Main {
//     public static void main(String[] args) throws Exception {
//         FileReader file = new FileReader("data.txt");
//     }
// }


//3. Exception Handling
// Meaning: Managing exceptions so the application can respond properly.
//Instead of allowing an exception to terminate our program unexpectedly, we can handle it using
//  try and catch.
// example :

//         int a = 10;
//         int b = 0;

//         try {
//             int result = a / b;
//             System.out.println(result);
//         }
//         catch (ArithmeticException e) {
//             System.out.println("Cannot divide by zero");
//         }

//         System.out.println("Program continues...");
//     }


// Topic 4: Multiple catch blocks
// Sometimes one try block can produce different types of exceptions.

// We can use multiple catch blocks to handle each exception separately.


// try{
//     int a = 10;
//     int b =0;
//      int result = a/b;

//      int[] numbers = {10, 20, 30};
//      System.out.println(numbers[5]);
// }catch(ArithmeticException e){
//      System.out.println("Cannot divide by zero");

// }catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println("Invalid array index");
//         }

//         System.out.println("Program completed");   
// //output =  Cannot divide by zero
// Program completed





// Topic 5: finally block
// Now let's learn another important keyword: finally.

// // The finally block generally executes whether an exception occurs or not.


//  try {
//             int a = 10;
//             int b = 0;

//             System.out.println(a / b);
//         }
//         catch (ArithmeticException e) {
//             System.out.println("Cannot divide by zero");
//         }
//         finally {
//             System.out.println("Transaction process completed");
//         }



// //output = Cannot divide by zero
// // Transaction process completed




// Topic 6: throw keyword in Java
// The throw keyword is used to manually create and throw an exception when a particular condition occurs.

// In simple words, instead of waiting for Java to generate an exception, we can generate one ourselves.
//its same like in javascript findOne, throw auth error like that in same java okay

        int balance = 10000;
        int withdraw = 15000;

        if (withdraw > balance) {
            throw new RuntimeException("Insufficient balance");
        }

        balance = balance - withdraw;

        System.out.println("Remaining balance: " + balance);


    }
}