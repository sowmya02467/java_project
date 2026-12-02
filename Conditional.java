class conditional
{
    public static void main(String args[]){

//conditional statements 
//Exmple - 1
// int x = 18;

// if( x > 10 && x <= 20)       // except = 11-20
// // in java code this is how to use if() codition
// System.out.println("hello");
// else
//  System.out.println("bye");


//Example-2
//  int x = 8;
//  int y = 7;
//  int z = 10;

//  if(x<y)
//  {  // when u have condition to print or excute more than 1 ststements, uhave to use curley braces{} in if condition okay in java
//  System.out.println(x);
//   System.out.println("thank you");
//  }
//  else if (x > y)
// System.out.println(z);
//  else
//  System.out.println(y);


//Example-3

// int n= 4;
// int result = 0;
//  if(n%2 == 0)
//  result = 10;
//  else result = 20;
//   System.out.println(result);
//  this is checking the n id event or not 

// now we are using that ternary operator okay to check, syntax of ternary operator = ?:
//  result = n%2 == 0? 10: 20;  // ternary operator
//   System.out.println(result);











// int n = 2;

// if (n == 1)  //in if condition we can use else if, ansd else okay
//     System.out.println("Monday");
// else if (n == 2)
//     System.out.println("Tuesday");
// else if (n == 3)
//     System.out.println("Wednesday");
// else if (n == 4)
//     System.out.println("Thursday");
// else if (n == 5)
//     System.out.println("Friday");
// else if (n == 6)
//     System.out.println("Saturday");
// else 
//     System.out.println("Sunday");


// by using switch case statement
//in switch which case matches that will print okay
// switch(n){
//    case 1:
//     System.out.println("Monday");
//     break;  // this break will use, because, if case match, work, and come out the block okay
// case 2:
//     System.out.println("Tuesday");
//     break;
// case 3:
//     System.out.println("Wednesday");
//     break;
// case 4:
//     System.out.println("Thursday");
//     break;
// case 5:
//     System.out.println("Friday");
//         break;
// case 6:
//     System.out.println("Saturday");
//         break;
// case 7:
//     System.out.println("Sunday");
//         break;

//         default: // if the neither any  cases matches but input comes differe, so we will show default value in safe side or other inputes okay, 
//         System.out.println("Unknown")
// }




//for loop -is  repeat same thing multiple times
//lopps - while loop, do-while loop, for loop

//while loop --A while loop repeatedly executes a block of code as long as the given condition is true.
//First check the condition → then execute the code.
//stop

// Use cases of while
// Use while when you don't necessarily know how many times you need to execute something beforehand.

// Examples:
// - Keep asking for input until the user enters a valid value.
// - Keep processing data while data is available.
// - Keep running a task while a condition remains true.
// - Searching until an item is found.
// - Reading records until there are no more records.
// int i = 1; // iterator loop counter
// while(i<=4)  //i will print this
// {
    
// System.out.println("hii " +  i);
// int j = 1;
// while(j<=3){
//     System.out.println("Hello");
//     j++;
// }
// i++;
// }

// System.out.println("bye " + i);  // here u get output = bye5 , because the while loop is stop at false , and here five come, inte int i =1, declare 




// ===================================================================================================================================================================================

//do-while loop - A do-while loop executes a block of code at least once, and then repeatedly executes it while the condition is true.
//First execute the code → then check the condition.

// int i = 5; // iterator loop counter
//   //i will print this
// do
// {
// System.out.println("hii " +  i);
// i++;
// }while(i<=4);  
//===========================================================================================================================
//for loop -- A for loop is used to repeatedly execute a block of code when you generally know how many times you want the loop to run.

//Part	Meaning
// int i = 1	Initialization — where to start
// i <= 5	Condition — when to continue
// i++	Update — change the value after each iteration

for(int i=1; i<=4; i++)
{
System.out.println("hii " +  i);

} 


}

}





