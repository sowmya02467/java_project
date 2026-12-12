# Java Set Collection – Complete Notes

## 1. What is Set in Java?

**Definition:**

A Set is an interface in the Java Collections Framework that stores unique elements. It does not allow duplicate elements.

**Explanation:**

- Set does not allow duplicate values.
- Different Set implementations have different ordering behaviours.
- Set is useful when we need to store unique data.

### Syntax

```java
Set<String> names = new HashSet<>();
```

### Example

```java
import java.util.HashSet;
import java.util.Set;

class SetPractice {
    public static void main(String[] args) {

        Set<String> employees = new HashSet<>();

        employees.add("Sowmya");
        employees.add("Ravi");
        employees.add("Priya");
        employees.add("Sowmya");

        System.out.println(employees);
        System.out.println(employees.size());
    }
}
```

**Possible Output:**

```text
[Ravi, Sowmya, Priya]
3
```

Note: HashSet does not guarantee insertion order. Output order can vary.

---

## 2. Types of Set in Java

Java provides three commonly used Set implementations:

| Type | Duplicates | Ordering |
|---|---|---|
| HashSet | Not allowed | No guaranteed order |
| LinkedHashSet | Not allowed | Insertion order |
| TreeSet | Not allowed | Sorted order |

---

# 3. HashSet

## Definition

HashSet is a class in Java that implements the Set interface. It stores unique elements and does not guarantee insertion order.

## Internal Working

- Internally uses a hash table.
- Uses `hashCode()` to determine the hash bucket.
- Uses `equals()` to check equality and identify duplicates.
- Average add, remove and search operations are O(1), assuming good hash distribution.

## Syntax

```java
HashSet<String> employees = new HashSet<>();
```

## Example

```java
import java.util.HashSet;

class HashSetPractice {
    public static void main(String[] args) {

        HashSet<String> employees = new HashSet<>();

        employees.add("Sowmya");
        employees.add("Ravi");
        employees.add("Priya");
        employees.add("Sowmya");

        System.out.println(employees);
        System.out.println(employees.size());
    }
}
```

**Possible Output:**

```text
[Ravi, Sowmya, Priya]
3
```

## Important Points

- Does not allow duplicates.
- Does not maintain insertion order.
- Allows one null element.
- Does not provide sorting.
- Not synchronized by default.
- Average time complexity for add, remove and contains is O(1).

## Real-Time Usage

- Removing duplicate email addresses.
- Maintaining unique employee IDs.
- Storing unique customer IDs.
- Checking whether a permission already exists.

---

# 4. LinkedHashSet

## Definition

LinkedHashSet is a class in Java that implements the Set interface. It stores unique elements and maintains insertion order.

## Internal Working

LinkedHashSet internally uses:

- Hash table to identify duplicates.
- Doubly linked structure to maintain insertion order.

## Syntax

```java
LinkedHashSet<String> employees = new LinkedHashSet<>();
```

## Example

```java
import java.util.LinkedHashSet;

class LinkedHashSetPractice {
    public static void main(String[] args) {

        LinkedHashSet<String> employees = new LinkedHashSet<>();

        employees.add("Sowmya");
        employees.add("Ravi");
        employees.add("Priya");
        employees.add("Sowmya");

        System.out.println(employees);
        System.out.println(employees.size());
    }
}
```

**Output:**

```text
[Sowmya, Ravi, Priya]
3
```

## Important Points

- Does not allow duplicates.
- Maintains insertion order.
- Allows one null element.
- Uses hashing and linked ordering.
- Average add, remove and contains operations are O(1).

## Real-Time Usage

- Removing duplicate email addresses while preserving their original order.
- Maintaining unique user permissions in insertion order.
- Storing unique tags in the order they were added.

---

# 5. TreeSet

## Definition

TreeSet is a class in Java that implements the NavigableSet interface. It stores unique elements in sorted order using a Red-Black Tree.

## Internal Working

- Uses a self-balancing Red-Black Tree.
- Automatically sorts elements.
- Does not allow duplicates.
- Add, remove and search operations take O(log n) time.

## Syntax

```java
TreeSet<Integer> numbers = new TreeSet<>();
```

## Example

```java
import java.util.TreeSet;

class TreeSetPractice {
    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);

        System.out.println(numbers);
    }
}
```

**Output:**

```text
[10, 20, 30, 40, 50]
```

## Important Points

- Does not allow duplicates.
- Maintains sorted order.
- Uses a Red-Black Tree.
- Does not normally allow null elements.
- Default sorting is ascending order.
- Supports custom sorting using Comparator.
- Add, remove and contains operations take O(log n).

## Real-Time Usage

- Maintaining unique sorted product prices.
- Maintaining sorted unique priority values.
- Finding the highest and lowest values.
- Finding the nearest higher or lower value.

Note: TreeSet is useful for unique values. If multiple employees can have the same salary, use a collection that preserves employee records instead of storing only salaries in a TreeSet.

---

# 6. Important Set Methods

All three implementations support the main Set methods because they implement the Set interface.

## Adding Elements

| Method | Purpose | Example |
|---|---|---|
| `add(value)` | Adds an element if it is not already present | `set.add("Java")` |
| `addAll(collection)` | Adds all unique elements from another collection | `set.addAll(otherSet)` |

## Removing Elements

| Method | Purpose | Example |
|---|---|---|
| `remove(value)` | Removes a particular element | `set.remove("Java")` |
| `removeAll(collection)` | Removes elements also present in another collection | `set.removeAll(otherSet)` |
| `retainAll(collection)` | Keeps only common elements | `set.retainAll(otherSet)` |
| `clear()` | Removes all elements | `set.clear()` |

## Searching and Checking

| Method | Purpose | Example |
|---|---|---|
| `contains(value)` | Checks whether an element exists | `set.contains("Java")` |
| `containsAll(collection)` | Checks whether all specified elements exist | `set.containsAll(otherSet)` |
| `isEmpty()` | Checks whether Set is empty | `set.isEmpty()` |
| `size()` | Returns number of unique elements | `set.size()` |

## Iteration

| Method | Purpose | Example |
|---|---|---|
| `iterator()` | Returns an Iterator to traverse elements | `set.iterator()` |
| `forEach()` | Performs an action for each element | `set.forEach(System.out::println)` |

---

# 7. TreeSet Special Methods

These methods are available because TreeSet implements NavigableSet.

| Method | Purpose | Example |
|---|---|---|
| `first()` | Returns smallest element | `set.first()` |
| `last()` | Returns largest element | `set.last()` |
| `higher(value)` | Returns smallest element strictly greater than value | `set.higher(20)` |
| `lower(value)` | Returns largest element strictly less than value | `set.lower(40)` |
| `ceiling(value)` | Returns smallest element greater than or equal to value | `set.ceiling(25)` |
| `floor(value)` | Returns largest element less than or equal to value | `set.floor(25)` |
| `pollFirst()` | Retrieves and removes smallest element | `set.pollFirst()` |
| `pollLast()` | Retrieves and removes largest element | `set.pollLast()` |
| `descendingSet()` | Returns a reverse-order view | `set.descendingSet()` |

### Example

```java
import java.util.TreeSet;

class TreeSetMethods {
    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println(numbers.first());      // 10
        System.out.println(numbers.last());       // 50
        System.out.println(numbers.higher(20));   // 30
        System.out.println(numbers.lower(40));    // 30
        System.out.println(numbers.ceiling(25));  // 30
        System.out.println(numbers.floor(25));    // 20
    }
}
```

**Output:**

```text
10
50
30
30
30
20
```

---

# 8. Difference Between HashSet, LinkedHashSet and TreeSet

| Feature | HashSet | LinkedHashSet | TreeSet |
|---|---|---|---|
| Duplicates | No | No | No |
| Insertion order | No guarantee | Maintained | Not maintained |
| Sorted order | No | No | Yes |
| Internal structure | Hash table | Hash table + linked ordering | Red-Black Tree |
| Average/basic operations | O(1) | O(1) | O(log n) |
| Null support | One null | One null | Normally no null |
| Synchronized | No | No | No |

---

# 9. List vs Set

| Feature | List | Set |
|---|---|---|
| Duplicates | Allowed | Not allowed |
| Index-based access | Yes | No |
| Insertion order | Maintained by List implementations | Depends on implementation |
| Examples | ArrayList, LinkedList | HashSet, LinkedHashSet, TreeSet |
| Main purpose | Store ordered elements | Store unique elements |

---

# 10. Java Set vs JavaScript Set

### Java

```java
Set<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(10);

System.out.println(numbers);
```

### JavaScript

```javascript
let numbers = new Set();

numbers.add(10);
numbers.add(20);
numbers.add(10);

console.log(numbers);
```

Both prevent duplicate primitive values.

Important difference:

- JavaScript Set preserves insertion order.
- Java HashSet does not guarantee insertion order.
- Java LinkedHashSet preserves insertion order.
- Java TreeSet maintains sorted order.

---

# 11. How to Choose a Set Implementation?

| Requirement | Choose |
|---|---|
| Need unique elements, order does not matter | HashSet |
| Need unique elements and insertion order | LinkedHashSet |
| Need unique elements in sorted order | TreeSet |

---

# 12. Important Interview Questions

1. What is Set in Java?
2. What is the difference between List and Set?
3. What are the different Set implementations?
4. What is the difference between HashSet and LinkedHashSet?
5. What is the difference between LinkedHashSet and TreeSet?
6. How does HashSet work internally?
7. How does HashSet identify duplicate objects?
8. What is the role of `hashCode()` and `equals()`?
9. Why does TreeSet use a Red-Black Tree?
10. What is the time complexity of HashSet and TreeSet?
11. Can HashSet store null?
12. Can TreeSet store null?
13. How do you remove duplicates from an ArrayList using Set?
14. How do you maintain insertion order while removing duplicates?
15. When would you use TreeSet in a real-time application?

---

# 13. Quick Revision – Remember This

| Collection | Main Feature |
|---|---|
| HashSet | Unique values |
| LinkedHashSet | Unique + Insertion order |
| TreeSet | Unique + Sorted order |

**Remember:**

- HashSet → Uniqueness.
- LinkedHashSet → Uniqueness + Order.
- TreeSet → Uniqueness + Sorting.

**End of Set Collection Notes.**