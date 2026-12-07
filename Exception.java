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
         int balance = 10000;
        int withdraw = 0;

        int result = balance / withdraw;

        System.out.println(result);
        System.out.println("Transaction completed");


//we get this error Exception in thread "main" java.lang.ArithmeticException: / by zero
        // at Exception.main(Exception.java:26)

//         Why do we need Exception Handling?
// We don't want our application to crash unexpectedly. We want to handle errors gracefully and continue where possible.

// Term	Meaning
// Error	A problem that may prevent normal program execution
// Exception	An unexpected event during execution
// Exception Handling	Managing exceptions so the application can respond properly
    }
}