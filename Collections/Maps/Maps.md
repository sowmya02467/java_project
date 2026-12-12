# Java Map – Complete Notes

## 1. What is Map in Java?

Map is an interface in the Java Collections Framework that stores data in key-value pairs.

- Each key must be unique.
- Values can be duplicated.
- Each key maps to one value.
- We use keys to retrieve corresponding values.

### Example

| Key (Employee ID) | Value (Employee Name) |
|---|---|
| 101 | Sowmya |
| 102 | Ravi |
| 103 | Priya |

### Syntax

```java
Map<Integer, String> employees = new HashMap<>();
```

| Part | Purpose |
|---|---|
| `Map` | Interface |
| `Integer` | Key data type |
| `String` | Value data type |
| `HashMap` | Implementation class |

**Important:** Map is part of the Java Collections Framework, but it does not extend the `Collection` interface.

---

## 2. Types of Map in Java

The four important Map implementations are:

1. HashMap
2. LinkedHashMap
3. TreeMap
4. Hashtable

---

## 3. HashMap

### Definition

HashMap is a Map implementation that stores key-value pairs. It does not guarantee insertion order.

### Important Points

- Stores data in key-value pairs.
- Duplicate keys are not allowed.
- Duplicate values are allowed.
- Does not guarantee insertion order.
- Allows one null key.
- Allows multiple null values.
- Not synchronized (not thread-safe by default).
- Uses hashing internally.
- Average time complexity for `put()`, `get()`, and `remove()` is O(1).

### Syntax

```java
import java.util.HashMap;
import java.util.Map;

Map<Integer, String> employees = new HashMap<>();
```

### Example

```java
import java.util.HashMap;
import java.util.Map;

class HashMapExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new HashMap<>();

        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");
        employees.put(103, "Priya");
        employees.put(101, "John");

        System.out.println(employees);
        System.out.println(employees.get(101));
    }
}
```

### Output

```text
{101=John, 102=Ravi, 103=Priya}
John
```

### Important Concept: Duplicate Keys

```java
employees.put(101, "Sowmya");
employees.put(101, "John");
```

The second `put()` replaces the previous value associated with key `101`.

Output:

```text
{101=John}
```

### Real-Time Usage

- Store employee ID and employee details.
- Store user ID and user information.
- Store product ID and product details.
- Cache frequently accessed data.
- Store configuration properties.

---

## 4. LinkedHashMap

### Definition

LinkedHashMap is a Map implementation that stores key-value pairs and maintains insertion order by default.

### Important Points

- Maintains insertion order.
- Duplicate keys are not allowed.
- Duplicate values are allowed.
- Allows one null key.
- Allows multiple null values.
- Not synchronized by default.
- Internally uses a hash table and linked ordering structure.
- Average time complexity for common operations is O(1).

### Syntax

```java
import java.util.LinkedHashMap;
import java.util.Map;

Map<Integer, String> employees = new LinkedHashMap<>();
```

### Example

```java
import java.util.LinkedHashMap;
import java.util.Map;

class LinkedHashMapExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new LinkedHashMap<>();

        employees.put(103, "Priya");
        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");

        System.out.println(employees);
    }
}
```

### Output

```text
{103=Priya, 101=Sowmya, 102=Ravi}
```

### Real-Time Usage

- Maintain user registration order.
- Maintain recently added tasks.
- Store data when predictable iteration order is required.
- Implement insertion-order-based caching.

**Note:** LinkedHashMap can also be configured for access order, which is useful for implementing an LRU cache.

---

## 5. TreeMap

### Definition

TreeMap is a Map implementation that stores key-value pairs in sorted order based on keys.

### Important Points

- Sorts keys in ascending natural order by default.
- Duplicate keys are not allowed.
- Duplicate values are allowed.
- Does not allow null keys with natural ordering.
- Allows null values.
- Not synchronized by default.
- Uses a Red-Black Tree internally.
- `put()`, `get()`, and `remove()` take O(log n) time.

### Syntax

```java
import java.util.TreeMap;
import java.util.Map;

Map<Integer, String> employees = new TreeMap<>();
```

### Example

```java
import java.util.TreeMap;
import java.util.Map;

class TreeMapExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new TreeMap<>();

        employees.put(103, "Priya");
        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");

        System.out.println(employees);
    }
}
```

### Output

```text
{101=Sowmya, 102=Ravi, 103=Priya}
```

### Why is the output sorted?

TreeMap automatically sorts keys using their natural ordering or a custom Comparator.

### Real-Time Usage

- Display employee records sorted by employee ID.
- Maintain products sorted by product ID.
- Maintain sorted date or time-based keys.
- Find entries within a particular key range.

---

## 6. Hashtable

### Definition

Hashtable is a legacy Map implementation that stores key-value pairs and provides synchronized methods.

### Important Points

- Stores key-value pairs.
- Duplicate keys are not allowed.
- Duplicate values are allowed.
- Does not guarantee insertion order.
- Does not allow null keys.
- Does not allow null values.
- Synchronized methods.
- Legacy collection class.
- Average common hash-based operation complexity is O(1).

### Syntax

```java
import java.util.Hashtable;
import java.util.Map;

Map<Integer, String> employees = new Hashtable<>();
```

### Example

```java
import java.util.Hashtable;
import java.util.Map;

class HashtableExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new Hashtable<>();

        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");
        employees.put(103, "Priya");

        System.out.println(employees);
    }
}
```

### Output

The entries are displayed, but their order is not guaranteed.

### Real-Time Usage

- Understanding legacy Java applications.
- Working with older code that uses synchronized Map operations.

**Note:** For modern concurrent applications, `ConcurrentHashMap` is generally preferred over Hashtable.

---

## 7. Difference Between All Map Types

| Feature | HashMap | LinkedHashMap | TreeMap | Hashtable |
|---|---|---|---|---|
| Ordering | No guarantee | Insertion order | Sorted keys | No guarantee |
| Duplicate keys | No | No | No | No |
| Duplicate values | Yes | Yes | Yes | Yes |
| Null key | One | One | No* | No |
| Null values | Yes | Yes | Yes | No |
| Synchronized | No | No | No | Yes |
| Internal structure | Hash table | Hash table + linked structure | Red-Black Tree | Hash table |
| Average operation time | O(1) | O(1) | O(log n) | O(1) |

*TreeMap does not allow null keys when using natural ordering. A custom Comparator may support null keys.*

---

## 8. Important Map Methods

### 8.1 Adding and Updating Elements

| Method | Purpose | Example |
|---|---|---|
| `put(key, value)` | Adds or updates an entry | `employees.put(101, "Sowmya")` |
| `putAll(map)` | Copies entries from another Map | `employees.putAll(otherEmployees)` |
| `putIfAbsent(key, value)` | Adds if the key is absent or mapped to null | `employees.putIfAbsent(104, "John")` |

### 8.2 Accessing Elements

| Method | Purpose | Example |
|---|---|---|
| `get(key)` | Retrieves value using key | `employees.get(101)` |
| `getOrDefault(key, defaultValue)` | Returns default if key is absent | `employees.getOrDefault(105, "Unknown")` |

### 8.3 Removing Elements

| Method | Purpose | Example |
|---|---|---|
| `remove(key)` | Removes an entry using key | `employees.remove(101)` |
| `remove(key, value)` | Removes only if both key and value match | `employees.remove(101, "Sowmya")` |
| `clear()` | Removes all entries | `employees.clear()` |

### 8.4 Searching and Checking

| Method | Purpose | Example |
|---|---|---|
| `containsKey(key)` | Checks whether key exists | `employees.containsKey(101)` |
| `containsValue(value)` | Checks whether value exists | `employees.containsValue("Ravi")` |
| `isEmpty()` | Checks whether Map is empty | `employees.isEmpty()` |
| `size()` | Returns number of entries | `employees.size()` |

### 8.5 Replacing Values

| Method | Purpose | Example |
|---|---|---|
| `replace(key, value)` | Replaces value if key exists | `employees.replace(101, "John")` |
| `replace(key, oldValue, newValue)` | Replaces only if old value matches | `employees.replace(101, "Sowmya", "John")` |
| `replaceAll(function)` | Replaces all values using a function | `employees.replaceAll((k, v) -> v.toUpperCase())` |

### 8.6 Retrieving Keys, Values and Entries

| Method | Purpose | Example |
|---|---|---|
| `keySet()` | Returns all keys as a Set | `employees.keySet()` |
| `values()` | Returns all values as a Collection | `employees.values()` |
| `entrySet()` | Returns all key-value entries as a Set | `employees.entrySet()` |
| `forEach()` | Performs an action for each entry | `employees.forEach((k, v) -> System.out.println(k + " " + v))` |

---

## 9. Iterating Through a Map

### 9.1 Using forEach()

```java
employees.forEach((key, value) -> {
    System.out.println(key + " : " + value);
});
```

### 9.2 Using entrySet()

```java
for (Map.Entry<Integer, String> entry : employees.entrySet()) {

    System.out.println(entry.getKey());
    System.out.println(entry.getValue());
}
```

### 9.3 Using keySet()

```java
for (Integer key : employees.keySet()) {

    System.out.println(key);
    System.out.println(employees.get(key));
}
```

**Important:** `entrySet()` is generally preferred when you need both keys and values during iteration because it avoids looking up each value again.

---

## 10. Java Map vs JavaScript Map

| Operation | Java Map | JavaScript Map |
|---|---|---|
| Create | `new HashMap<>()` | `new Map()` |
| Add/update | `put(key, value)` | `set(key, value)` |
| Retrieve | `get(key)` | `get(key)` |
| Remove | `remove(key)` | `delete(key)` |
| Check key | `containsKey(key)` | `has(key)` |
| Count | `size()` | `size` |
| Clear | `clear()` | `clear()` |
| Get keys | `keySet()` | `keys()` |
| Get values | `values()` | `values()` |

### Java Example

```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "Sowmya");
employees.put(102, "Ravi");

System.out.println(employees.get(101));
```

### JavaScript Example

```javascript
let employees = new Map();

employees.set(101, "Sowmya");
employees.set(102, "Ravi");

console.log(employees.get(101));
```

**Important Differences:**

- Java HashMap does not guarantee insertion order.
- JavaScript Map maintains insertion order.
- Java Map uses `put()` to add entries.
- JavaScript Map uses `set()` to add entries.

---

# 11. Java Map Interview Questions and Answers

## Q1. What is Map in Java?

**Answer:**

Map is an interface in the Java Collections Framework that stores data in key-value pairs. Keys must be unique, but values can be duplicated.

## Q2. What are the main Map implementations in Java?

**Answer:**

The four commonly discussed Map implementations are:

1. HashMap
2. LinkedHashMap
3. TreeMap
4. Hashtable

Other implementations include ConcurrentHashMap and WeakHashMap.

## Q3. What is the difference between List and Map?

**Answer:**

List stores individual elements and allows duplicates. Map stores data as key-value pairs and does not allow duplicate keys.

## Q4. What happens when we insert a duplicate key into HashMap?

**Answer:**

When we insert an existing key, HashMap replaces the old value with the new value.

Example:

```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "Sowmya");
employees.put(101, "John");

System.out.println(employees.get(101));
```

Output:

```text
John
```

## Q5. Can HashMap store null keys and null values?

**Answer:**

Yes. HashMap allows one null key and multiple null values.

## Q6. What is the difference between HashMap and LinkedHashMap?

**Answer:**

HashMap does not guarantee insertion order, whereas LinkedHashMap maintains insertion order by default.

## Q7. What is the difference between HashMap and TreeMap?

**Answer:**

HashMap does not guarantee key ordering, whereas TreeMap stores keys in sorted order.

HashMap provides average O(1) common operations, whereas TreeMap provides O(log n) operations.

## Q8. What is the difference between HashMap and Hashtable?

**Answer:**

HashMap is not synchronized by default and allows one null key and multiple null values.

Hashtable is synchronized and does not allow null keys or null values.

HashMap is generally preferred in non-concurrent applications.

## Q9. Is HashMap thread-safe?

**Answer:**

No. HashMap is not thread-safe by default. Multiple threads accessing and modifying the same HashMap concurrently can cause data consistency problems.

We can use ConcurrentHashMap for concurrent access.

## Q10. What is ConcurrentHashMap?

**Answer:**

ConcurrentHashMap is a thread-safe Map implementation designed for concurrent applications. It supports concurrent access by multiple threads and does not allow null keys or null values.

Example:

```java
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

Map<Integer, String> employees = new ConcurrentHashMap<>();

employees.put(101, "Sowmya");
employees.put(102, "Ravi");
```

## Q11. How does HashMap work internally?

**Answer:**

HashMap uses hashing internally.

1. When we insert a key-value pair, HashMap calculates the key's hash using `hashCode()`.
2. It uses the hash to determine the bucket.
3. It stores the key-value entry in that bucket.
4. When retrieving a value, HashMap calculates the hash again and searches the appropriate bucket.
5. It uses `equals()` to identify the matching key.

## Q12. What is hashing?

**Answer:**

Hashing is a technique that converts a key into a hash value using the `hashCode()` method. HashMap uses this hash information to determine where an entry should be stored.

## Q13. What is a hash collision?

**Answer:**

A hash collision occurs when two different keys produce the same hash or map to the same bucket.

HashMap handles collisions by storing multiple entries in the same bucket using a linked structure, and in certain cases a balanced tree.

## Q14. What is the difference between equals() and hashCode()?

**Answer:**

`hashCode()` returns an integer hash value for an object.

`equals()` checks whether two objects are logically equal.

Important contract:

- If two objects are equal according to `equals()`, they must have the same hash code.
- Two objects having the same hash code do not necessarily mean they are equal.

## Q15. Why should we override equals() and hashCode() when using custom objects as HashMap keys?

**Answer:**

We override both methods to ensure that HashMap correctly identifies logically equal keys and retrieves their corresponding values.

For example, if two Employee objects have the same employee ID, we may want them to be treated as the same key.

## Q16. Can we use a custom object as a HashMap key?

**Answer:**

Yes. We can use custom objects as keys. It is important to implement `equals()` and `hashCode()` correctly based on the fields that define key equality.

## Q17. What is the time complexity of HashMap?

**Answer:**

The average time complexity of `put()`, `get()`, and `remove()` is O(1), assuming a good hash distribution. Heavy collisions can reduce performance.

## Q18. Why does TreeMap not allow null keys?

**Answer:**

TreeMap sorts keys using natural ordering or a Comparator. With natural ordering, a null key cannot be compared with other keys, so inserting it causes a NullPointerException.

## Q19. What is the internal data structure of TreeMap?

**Answer:**

TreeMap uses a Red-Black Tree, which is a self-balancing binary search tree. It maintains sorted keys and supports O(log n) insertion, deletion and searching.

## Q20. What is the difference between keySet(), values() and entrySet()?

**Answer:**

- `keySet()` returns all keys.
- `values()` returns all values.
- `entrySet()` returns all key-value pairs as Map.Entry objects.

## Q21. Can two keys have the same value in HashMap?

**Answer:**

Yes. HashMap does not allow duplicate keys, but it allows duplicate values.

Example:

```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "Sowmya");
employees.put(102, "Sowmya");
```

Both entries are valid.

## Q22. What is the difference between put() and putIfAbsent()?

**Answer:**

`put()` inserts a new entry or replaces the existing value.

`putIfAbsent()` inserts a value only when the key is absent or currently mapped to null.

## Q23. What is the difference between get() and getOrDefault()?

**Answer:**

`get()` returns the value for a key, or null if the key is absent.

`getOrDefault()` returns the value if the key exists; otherwise, it returns the specified default value.

## Q24. How do you iterate through a HashMap?

**Answer:**

We can iterate using `forEach()`, `keySet()` or `entrySet()`.

Example:

```java
for (Map.Entry<Integer, String> entry : employees.entrySet()) {
    System.out.println(entry.getKey() + " : " + entry.getValue());
}
```

## Q25. Which Map should we use when we need sorted keys?

**Answer:**

We should use TreeMap because it automatically maintains keys in sorted order.

---

# 12. Important Topics to Revise for Interviews

- [ ] Map interface and key-value pairs.
- [ ] HashMap internal working.
- [ ] Hashing and hash collisions.
- [ ] `hashCode()` and `equals()`.
- [ ] HashMap vs LinkedHashMap.
- [ ] HashMap vs TreeMap.
- [ ] HashMap vs Hashtable.
- [ ] ConcurrentHashMap.
- [ ] Map methods and iteration.
- [ ] Time complexity of Map implementations.

---

# 13. Quick Revision

| Map Type | Remember |
|---|---|
| HashMap | No guaranteed ordering |
| LinkedHashMap | Maintains insertion order |
| TreeMap | Maintains sorted key order |
| Hashtable | Synchronized legacy Map |
| ConcurrentHashMap | Thread-safe concurrent Map |

**Interview Tip:** For Java backend developer interviews, focus especially on HashMap internal working, hashing, collision handling, `equals()`, `hashCode()`, and ConcurrentHashMap.

**Next Learning Topic:** HashMap internal working in depth, with practical coding examples.