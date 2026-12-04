class Strings
{
    public static void main(String args[])
{
        String name = "sowmya";
        String city = "hyderabad";
        String programmingLnguage = "javascript";

        String firstName = "sowmya";
        String lastName = "sri";
        String fullName = firstName + " "+ lastName; // this is string 
        // System.out.println(fullName);
        // System.out.println(name);
        //  System.out.println(city);
        //   System.out.println(programmingLnguage);
//string methods okay 
//Basic methods 
// String nameIs = "sowmya sri";
// System.out.println(nameIs.length());   //output = 10, count the characters

// String nameIs = "";
// System.out.println(nameIs.isEmpty());  // output = true, check the nameis value is empty or not 

// String nameIs = " ";
// System.out.println(nameIs.isBlank());  // output = true, check the nameis value is empty or not 

// String nameIs = "sowmya";
// System.out.println(nameIs.charAt(1));  // output = o ,chec the character of the name by using index, okay index start from 0

// String nameIs = "sowmya";
// System.out.println(nameIs.toUpperCase());  // output = SOWMYA ,its do the variable value to capitals 


// String nameIs = "SOWMYA";
// System.out.println(nameIs.toLowerCase());  // output = sowmya,its do the variable value to small, if its capital means 


// String nameIs = "SOWMYA  ";
// System.out.println(nameIs.trim());  // output = sowmya, 	Removes leading and trailing basic whitespace


// String nameIs = "SOWMYA   ";
// System.out.println(nameIs.strip());  // output = sowmya,  Removes leading and trailing Unicode whitespace


//searching methods 

// String nameIs = "Java Programming";
// System.out.println(nameIs.contains("Java"));  // output = true , Checks whether text exists


// String nameIs = "Java Programming";
// System.out.println(nameIs.startsWith("Java"));  // output = true , Checks beginning the text java exist or not


// String nameIs = "Java Programming";
// System.out.println(nameIs.endsWith("ing"));  // output = true , Checks ending


// String nameIs = "Java Programming";
// System.out.println(nameIs.indexOf("a"));  // output = 1 ,Finds first occurrence, and if absence return in output = -1 okay

// String nameIs = "Java";
// System.out.println(nameIs.lastIndexOf("a"));  // output = 3 ,Finds first occurrence, and if absence return in output = -1 okay

// String nameIs = "123456";
// System.out.println(nameIs.matches("[0-9]+"));  // output = true, Checks entire String against a pattern


//comparison methods
// String nameIs = "Java";
// System.out.println(nameIs.equals("Java"));  // output = true ,Finds first occurrence, and if absence return in output = -1 okay

// String nameIs = "Java";
// System.out.println(nameIs.equalsIgnoreCase("Java"));  // output = true ,Compares ignoring case-- compares string content without considering uppercase or lowercase.

// String nameIs = "A";
// System.out.println(nameIs.compareTo("B"));  // output = -1 , compares, if not find its return -1, okay-	Compares lexicographically

// String nameIs = "Java";
// System.out.println(nameIs.compareToIgnoreCase("Java"));  // output = -1 , compares, if not find its return -1, okay-	Compares lexicographically

// String nameIs = "Java";
// System.out.println(nameIs.contentEquals("Java"));  // output = true , compares, if not find its return -1, okay-	Compares lexicographically

// Extracting and Replacing

// String nameIs = "Java";
// System.out.println(nameIs.substring(1, 3));  // output = av , 	Extracts part of String


// String nameIs = "Java";
// System.out.println(nameIs.subSequence(1, 3));  // output = av , 	Extracts character sequence

// String nameIs = "Hello";
// System.out.println(nameIs.concat(" java"));  // output = av , 		Joins Strings


// String nameIs = "Java";
// System.out.println(nameIs.replace('a', 'o'));  // output = Joba , replace a = o


// String nameIs = "Java";
// System.out.println(nameIs.replace('a', 'o'));  // output = Joba , replace a = o



// String str = "one one";
// System.out.println(str.replaceFirst("one","two"));  //output: one with two- two one 



// String str = "a1b2";
// System.out.println(str.replaceAll("[0-9]",""));  // Replaces all regex matches
// i have to complete remaining strings okay 

// Java StringBuilder

// //1. What is StringBuilder?
// StringBuilder is a Java class used to create and modify strings without creating a new object every time we change the content.


// Important difference:
// - String is immutable (cannot be modified after creation).
// - StringBuilder is mutable (can be modified).


// Syntax


// StringBuilder variableName = new StringBuilder("value");


//  StringBuilder nameIt = new StringBuilder("Java");

//         System.out.println(nameIt);



//StringBuilder methods – Cheat sheet
// Method	Purpose
// append()	Adds content at the end
// insert()	Adds content at a specified index -- variableName.insert(index, value);
// replace()	Replaces characters   --- variableName.replace(startIndex, endIndex, newText);
// delete()	Deletes characters   ---variableName.delete(startIndex, endIndex);
// deleteCharAt()	Deletes one character    ---variableName.deleteCharAt(index);
// reverse()	Reverses the content  ---variableName.reverse();
// length()	Returns the number of characters
// capacity()	Returns the current storage capacity
// charAt()	Returns a character at an index    --variableName.charAt(index);
// setCharAt()	Changes a character at an index   ---variableName.setCharAt(index, newCharacter);  Replaces a character at a specified index with a new character.
// toString()	Converts StringBuilder into String  ------ String variableName = stringBuilderName.toString();


StringBuilder nameIt = new StringBuilder("Java");


// nameIt.append(" programming");  // output - Java prigramming
// nameIt.insert(2, "script");  // output - jascriptva
// nameIt.replace(6, 10, "World"); //output - Java pWorldamming
//   nameIt.delete(5,10);  //output = java, its delete the world okay from index 5 - 10 characters okay
// nameIt.deleteCharAt(2);  //output = java to jaa becase index of v = 2= we delete the character of index =2
// nameIt.reverse();  //output = avaj = we are doing the reverse the string builder method
// nameIt.length(); // output = 4 = we find the length of characters okay = 4=java
// nameIt.capacity(); //output = 20, =  Default capacity is 16. , and 16 + string length. the capacity of java
// nameIt.charAt(2); // output = v, the index of 2 = v , index start wit 0 to n , and if no value match -1 in output
// nameIt.setCharAt(1, 'k');   //output = Jkva = the set character change that index value with another character okay
//  String result = nameIt.toString();  //output = java = its return the two string okay

        System.out.println(result); 







//now Java StringBuffer  -- same methods of string builder kay
// 1. What is StringBuffer?
// StringBuffer is a Java class used to create and modify strings.

// Like StringBuilder, it is mutable, meaning its content can be changed without creating a new object every time.

// Difference:
// String	                               StringBuilder	         StringBuffer
// Immutable	                           Mutable	                 Mutable
// Cannot modify existing content	       Can modify content	     Can modify content
// Not synchronized	                       Not synchronized	          Synchronized
// Thread-safe for its immutable value	   Not thread-safe	          Thread-safe







}}
