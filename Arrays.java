
   import java.util.Scanner;


class Arrays
{
    public static void main(String[] args)
    {
        // Here we are learning arrays

        // 1. What is an Array?
        // An array is a collection of multiple values
        // of the same data type stored under one variable name.
// this is declaration of array --- int[] marks;
// this is initialization of array marks = new int[5]; ----Initialization with memory allocation:
//int[] marks = {85, 55, 44, 36, 67}; -- this is both Declaration and initialization with values together:
//         int[] marks = {85, 55, 44, 36, 67};
// //array syntax -- dataType[] arrayName;
//         // Printing the array
//            marks[2] = 100;  // update the java array of index=2 as 100 value okay
//       System.out.println(java.util.Arrays.toString(marks));
//       System.out.println(marks[0]);  //in java the index are 0 to so on okay, and length starts from 1 to so on okay
//      System.out.println(marks.length);  // to find the length of array in java




//concept - 2
// Array Traversal
//Array traversal means visiting each element of an array one by one to perform an operation.

  //  int[] numbers = {10,20,30, 40, 50};

  //  for(int i=0; i<numbers.length; i++){
  //   System.out.println(numbers[i]);
  //  };
   
   
  //  Enhanced for loop - the below is 
   
  //  for (int value : numbers){
  //   System.out.println(value);
  //  }
   
   // Reverse Array Traversal

  //  for( int i =numbers.length -1; i >=0; i--){
  //   system.println(numbers[i]);
  //  }
   
   

   //assignment -1
//    Your VS Code assignment
// Try this yourself:
// 1. Ask the user to enter the array size.
// 2. Create an integer array using that size.
// 3. Accept all array elements using a for loop.
// 4. Print all elements using an enhanced for loop.

// int[] numbers = new int[5];
// int[] numbers = {1,2,3,4,5};

// // for(int i = 0; i < numbers.length; i++){
// // System.out.println(numbers[i]);
    
// // }
   
   
//    for( int values : numbers){
//     System.out.println(values);
//    }
   
   
   
   // array scanner for to read input

//  Scanner sc = new Scanner(System.in);

//         System.out.print("Enter array size: ");
//         int size = sc.nextInt();

//         int[] numbers = new int[size];

//         System.out.println("Enter array elements:");

//         for (int i = 0; i < numbers.length; i++) {
//             numbers[i] = sc.nextInt();
//         }

//         System.out.println("Array elements:");

//         for (int value : numbers) {
//             System.out.println(value);
//         }

//         sc.close();
   
//now two dimentionalarrays okay
// int [][] ---- first one is row, second one is column okay , like metrix 
int[][] numbers = {
  {1, 2, 3},
  {10, 20, 30}
};
System.out.println(numbers[0][0]);
   System.out.println(numbers[1][2]);




   
    }
}