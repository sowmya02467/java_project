Java LinkedList methods
First, remember this syntax:

import java.util.LinkedList;

LinkedList<String> tasks = new LinkedList<>();

1. Adding elements
Method	               Purpose      	                        Example
add(value)	          Adds an element at the end	   tasks.add("Login")
add(index, value)	  Adds at a particular index	   tasks.add(1, "Register")
addFirst(value)	      Adds at the beginning	           tasks.addFirst("Start")
addLast(value)	      Adds at the end	               tasks.addLast("Logout")


2. Accessing elements
Method	            Purpose	                                             Example
get(index)	      Retrieves an element by index	                         tasks.get(0)
getFirst()	      Retrieves the first element	                         tasks.getFirst()
getLast()	      Retrieves the last element	                         tasks.getLast()
peek()	          Retrieves the first element without removing it	     tasks.peek()
peekFirst()	      Retrieves the first element without removing it	     tasks.peekFirst()
peekLast()	      Retrieves the last element without removing it	     tasks.peekLast()



3. Removing elements
Method	                  Purpose	                                 Example
remove()	              Removes the first element	                 tasks.remove()
remove(index)	          Removes an element by index	             tasks.remove(1)
removeFirst()	          Removes the first element	                 tasks.removeFirst()
removeLast()	          Removes the last element	                 tasks.removeLast()
poll()	                  Retrieves and removes the first element; returns null if empty	                                                            tasks.poll()
pollFirst()	              Retrieves and removes the first element	tasks.pollFirst()
pollLast()	              Retrieves and removes the last element	tasks.pollLast()


Important difference:
- removeFirst() throws an exception if the list is empty.
- pollFirst() returns null if the list is empty.



4. Searching and checking
Method	             Purpose	                             Example
contains(value)	     Checks whether an element exists	      tasks.contains("Login")
indexOf(value)	     Returns the first matching index	      tasks.indexOf("Login")
lastIndexOf(value)	 Returns the last matching index	      tasks.lastIndexOf("Login")
isEmpty()	         Checks whether the list is empty	      tasks.isEmpty()



5. Updating and other methods
Method	                  Purpose	                                         Example
set(index, value)	      Updates an element	                        tasks.set(0, "Dashboard")
size()	                  Returns the number of elements	                    tasks.size()
clear() 	              Removes all elements	                                tasks.clear()
offer(value)	          Adds an element to the end as a queue operation	    tasks.offer("Payment")
offerFirst(value)	Adds an element at the beginning	                tasks.offerFirst("Start")
offerLast(value)	Adds an element at the end	                        tasks.offerLast("End")





7. Most important methods to remember
For now, focus on these 12 methods:
Operation	       Methods
Add	                add(), addFirst(), addLast()
Access	            get(), getFirst(), getLast()
Remove	            remove(), removeFirst(), removeLast()
Update	            set()
Check	            contains(), isEmpty()
Size	            size()