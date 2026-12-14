# Java Queue – Complete Notes

## 1. What is Queue in Java?

Queue is an interface in the Java Collections Framework that stores elements for processing, generally following the FIFO (First In, First Out) principle.

### FIFO – First In, First Out

The element inserted first will normally be removed first.

### Example

Imagine a ticket counter:

1. Sowmya enters the queue.
2. Ravi enters the queue.
3. Priya enters the queue.

Sowmya will be served first, followed by Ravi and Priya.

### Important Points

- Queue is an interface.
- It is part of the Java Collections Framework.
- It generally follows FIFO ordering.
- Elements are added at the rear.
- Elements are removed from the front.
- Some implementations, such as PriorityQueue, use priority instead of insertion order.

---

## 2. Queue Syntax

```java
import java.util.Queue;
import java.util.LinkedList;

Queue<String> customers = new LinkedList<>();
```

### Syntax Explanation

| Part | Purpose |
|---|---|
| `Queue` | Queue interface |
| `String` | Element data type |
| `LinkedList` | Implementation class |
| `customers` | Reference variable |

### Example

```java
import java.util.Queue;
import java.util.LinkedList;

class QueueExample {
    public static void main(String[] args) {

        Queue<String> customers = new LinkedList<>();

        customers.offer("Sowmya");
        customers.offer("Ravi");
        customers.offer("Priya");

        System.out.println(customers);

        System.out.println(customers.poll());

        System.out.println(customers);
    }
}
```

### Output

```text
[Sowmya, Ravi, Priya]
Sowmya
[Ravi, Priya]
```

---

## 3. Important Queue Methods

### 3.1 Adding Elements

| Method | Purpose | Example |
|---|---|---|
| `add(value)` | Adds an element; throws exception if insertion fails | `customers.add("Ravi")` |
| `offer(value)` | Adds an element; returns false if insertion fails | `customers.offer("Ravi")` |

### 3.2 Accessing Elements

| Method | Purpose | Example |
|---|---|---|
| `element()` | Retrieves head without removing; throws exception if empty | `customers.element()` |
| `peek()` | Retrieves head without removing; returns null if empty | `customers.peek()` |

### 3.3 Removing Elements

| Method | Purpose | Example |
|---|---|---|
| `remove()` | Removes and returns head; throws exception if empty | `customers.remove()` |
| `poll()` | Removes and returns head; returns null if empty | `customers.poll()` |

### 3.4 Other Useful Methods

| Method | Purpose | Example |
|---|---|---|
| `size()` | Returns number of elements | `customers.size()` |
| `isEmpty()` | Checks whether Queue is empty | `customers.isEmpty()` |
| `contains(value)` | Checks whether element exists | `customers.contains("Ravi")` |
| `clear()` | Removes all elements | `customers.clear()` |
| `forEach()` | Iterates through elements | `customers.forEach(System.out::println)` |

### Important Difference: remove() vs poll()

| remove() | poll() |
|---|---|
| Removes the head | Removes the head |
| Throws exception if empty | Returns null if empty |

### Important Difference: element() vs peek()

| element() | peek() |
|---|---|
| Retrieves the head | Retrieves the head |
| Does not remove it | Does not remove it |
| Throws exception if empty | Returns null if empty |

---

# 4. Types of Queue in Java

Important Queue implementations and related interfaces:

1. LinkedList
2. PriorityQueue
3. ArrayDeque
4. Deque (interface)

---

## 5. LinkedList as Queue

### Definition

LinkedList is a class that implements both List and Deque interfaces. It can also be used as a Queue.

### Important Points

- Maintains insertion order when used as a Queue.
- Follows FIFO when using normal Queue operations.
- Allows null elements when used as a LinkedList.
- Uses a doubly linked list internally.
- Not synchronized by default.
- Adding and removing at the ends takes O(1) time.

### Syntax

```java
import java.util.Queue;
import java.util.LinkedList;

Queue<String> tasks = new LinkedList<>();
```

### Example

```java
import java.util.Queue;
import java.util.LinkedList;

class LinkedListQueue {
    public static void main(String[] args) {

        Queue<String> tasks = new LinkedList<>();

        tasks.offer("Email");
        tasks.offer("Payment");
        tasks.offer("Notification");

        System.out.println(tasks);

        System.out.println(tasks.poll());

        System.out.println(tasks);
    }
}
```

### Output

```text
[Email, Payment, Notification]
Email
[Payment, Notification]
```

### Real-Time Usage

- Background task processing.
- Processing requests in arrival order.
- Simple job scheduling.
- Customer service ticket processing.

---

## 6. PriorityQueue

### Definition

PriorityQueue is a Queue implementation that processes elements according to priority rather than insertion order.

By default, the smallest element has the highest priority when using natural ordering.

### Important Points

- Uses a heap internally (binary heap).
- Default ordering is ascending for comparable elements.
- Does not guarantee sorted iteration order.
- Does not allow null elements.
- Not synchronized by default.
- `offer()` and `poll()` take O(log n) time.
- `peek()` takes O(1) time.

### Syntax

```java
import java.util.PriorityQueue;
import java.util.Queue;

Queue<Integer> numbers = new PriorityQueue<>();
```

### Example

```java
import java.util.PriorityQueue;
import java.util.Queue;

class PriorityQueueExample {
    public static void main(String[] args) {

        Queue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(50);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);

        System.out.println(numbers.peek());

        while (!numbers.isEmpty()) {

            System.out.println(numbers.poll());
        }
    }
}
```

### Output

```text
10
10
20
30
50
```

### Why does 10 come first?

Because PriorityQueue uses natural ordering by default. The smallest number has the highest priority.

### Custom Priority Using Comparator

We can also process the largest number first.

```java
import java.util.PriorityQueue;
import java.util.Collections;
import java.util.Queue;

class MaxPriorityQueue {
    public static void main(String[] args) {

        Queue<Integer> numbers =
            new PriorityQueue<>(Collections.reverseOrder());

        numbers.offer(10);
        numbers.offer(50);
        numbers.offer(20);
        numbers.offer(30);

        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}
```

### Output

```text
50
30
20
10
```

### Real-Time Usage

- Processing high-priority tasks first.
- Job scheduling.
- Finding the smallest or largest elements.
- Emergency ticket processing based on priority.

---

## 7. Deque (Double Ended Queue)

### Definition

Deque stands for Double Ended Queue. It is an interface that allows insertion and removal of elements from both the front and rear.

### Important Points

- Supports insertion at both ends.
- Supports removal at both ends.
- Can work as a normal Queue.
- Can also work as a Stack.
- ArrayDeque and LinkedList implement Deque.

### Syntax

```java
import java.util.Deque;
import java.util.ArrayDeque;

Deque<String> tasks = new ArrayDeque<>();
```

### Important Deque Methods

| Method | Purpose | Example |
|---|---|---|
| `addFirst(value)` | Adds at the front | `tasks.addFirst("Payment")` |
| `addLast(value)` | Adds at the rear | `tasks.addLast("Email")` |
| `offerFirst(value)` | Offers at the front | `tasks.offerFirst("Login")` |
| `offerLast(value)` | Offers at the rear | `tasks.offerLast("Logout")` |
| `removeFirst()` | Removes from the front | `tasks.removeFirst()` |
| `removeLast()` | Removes from the rear | `tasks.removeLast()` |
| `pollFirst()` | Removes from front; returns null if empty | `tasks.pollFirst()` |
| `pollLast()` | Removes from rear; returns null if empty | `tasks.pollLast()` |
| `peekFirst()` | Retrieves front without removing | `tasks.peekFirst()` |
| `peekLast()` | Retrieves rear without removing | `tasks.peekLast()` |

### Example

```java
import java.util.Deque;
import java.util.ArrayDeque;

class DequeExample {
    public static void main(String[] args) {

        Deque<String> tasks = new ArrayDeque<>();

        tasks.addFirst("Payment");
        tasks.addLast("Email");
        tasks.addLast("Notification");

        System.out.println(tasks);

        System.out.println(tasks.removeFirst());
        System.out.println(tasks.removeLast());

        System.out.println(tasks);
    }
}
```

### Output

```text
[Payment, Email, Notification]
Payment
Notification
[Email]
```

### Real-Time Usage

- Undo and redo operations.
- Sliding window algorithms.
- Processing tasks from both ends.
- Implementing Stack and Queue behavior.

---

## 8. ArrayDeque

### Definition

ArrayDeque is a resizable-array implementation of the Deque interface. It supports insertion and removal at both ends.

### Important Points

- Uses a resizable array internally.
- Allows operations at both ends.
- Does not allow null elements.
- Not synchronized by default.
- Can be used as a Queue or Stack.
- Usually provides amortized O(1) operations at both ends.

### Syntax

```java
import java.util.ArrayDeque;
import java.util.Deque;

Deque<String> tasks = new ArrayDeque<>();
```

### Example

```java
import java.util.ArrayDeque;
import java.util.Deque;

class ArrayDequeExample {
    public static void main(String[] args) {

        Deque<String> tasks = new ArrayDeque<>();

        tasks.offer("Email");
        tasks.offer("Payment");
        tasks.offer("Notification");

        System.out.println(tasks);

        System.out.println(tasks.poll());

        System.out.println(tasks);
    }
}
```

### Output

```text
[Email, Payment, Notification]
Email
[Payment, Notification]
```

### Real-Time Usage

- Implementing a Queue.
- Implementing a Stack.
- Undo and redo operations.
- Sliding window problems.

---

# 9. Difference Between Queue Implementations

| Feature | LinkedList | PriorityQueue | ArrayDeque |
|---|---|---|---|
| Ordering | FIFO as Queue | Priority-based | FIFO as Queue |
| Internal structure | Doubly linked list | Binary heap | Resizable array |
| Allows null | Yes | No | No |
| Thread-safe | No | No | No |
| Insertion/removal at both ends | Yes | No | Yes |
| Common usage | General Queue | Priority processing | Queue and Stack |

**Note:** PriorityQueue iteration does not guarantee sorted order. Repeatedly calling `poll()` retrieves elements in priority order.

---

# 10. Queue vs Stack

| Feature | Queue | Stack |
|---|---|---|
| Principle | FIFO | LIFO |
| Full form | First In First Out | Last In First Out |
| Insertion | Rear | Top |
| Removal | Front | Top |
| Example | Ticket counter | Stack of plates |
| Java interface/class | Queue | Deque can be used |

### Queue Example

```text
Insert: A, B, C
Remove: A, B, C
```

### Stack Example

```text
Insert: A, B, C
Remove: C, B, A
```

---

# 11. Java Queue vs JavaScript

Java does not have a built-in concrete Queue class. We generally use implementations such as LinkedList or ArrayDeque.

JavaScript commonly uses arrays to implement simple queues.

| Java Queue | JavaScript Array |
|---|---|
| `offer(value)` | `push(value)` |
| `poll()` | `shift()` |
| `peek()` | `array[0]` |
| `size()` | `length` |
| `isEmpty()` | `length === 0` |
| `clear()` | `array.length = 0` |

### Java Example

```java
Queue<String> tasks = new LinkedList<>();

tasks.offer("Email");
tasks.offer("Payment");

System.out.println(tasks.poll());
```

### JavaScript Example

```javascript
let tasks = [];

tasks.push("Email");
tasks.push("Payment");

console.log(tasks.shift());
```

Output in both examples:

```text
Email
```

---

# 12. Real-Time Backend Example

### Notification Processing System

Imagine our CRM application receives notification tasks.

We need to process them in the order they arrive.

```java
import java.util.Queue;
import java.util.LinkedList;

class NotificationQueue {

    public static void main(String[] args) {

        Queue<String> notifications = new LinkedList<>();

        notifications.offer("Welcome Email");
        notifications.offer("Payment Confirmation");
        notifications.offer("Follow-up Reminder");

        while (!notifications.isEmpty()) {

            String task = notifications.poll();

            System.out.println("Processing: " + task);
        }
    }
}
```

### Output

```text
Processing: Welcome Email
Processing: Payment Confirmation
Processing: Follow-up Reminder
```

### Real-Time Applications

- Background job processing.
- Email and SMS notification processing.
- Request scheduling.
- Task management systems.
- Message processing.
- Order processing.

**Production Note:** Java Queue implementations such as LinkedList and ArrayDeque store data in application memory. Distributed background processing commonly uses messaging systems such as RabbitMQ or Kafka.

---

# 13. Queue Interview Questions and Answers

## Q1. What is Queue in Java?

**Answer:**

Queue is an interface in the Java Collections Framework that stores elements for processing, generally following FIFO (First In, First Out) order.

## Q2. What is FIFO?

**Answer:**

FIFO stands for First In, First Out. The element inserted first will be removed first.

## Q3. What are the important Queue implementations?

**Answer:**

Important implementations include:

1. LinkedList
2. PriorityQueue
3. ArrayDeque

Deque is an interface that supports operations at both ends.

## Q4. What is the difference between Queue and Stack?

**Answer:**

Queue follows FIFO, whereas Stack follows LIFO (Last In, First Out).

## Q5. What is the difference between add() and offer()?

**Answer:**

Both methods insert elements into a Queue.

- `add()` throws an exception if insertion fails.
- `offer()` returns false if insertion fails.

## Q6. What is the difference between remove() and poll()?

**Answer:**

Both methods remove and return the head element.

- `remove()` throws NoSuchElementException if the Queue is empty.
- `poll()` returns null if the Queue is empty.

## Q7. What is the difference between element() and peek()?

**Answer:**

Both methods retrieve the head element without removing it.

- `element()` throws NoSuchElementException if empty.
- `peek()` returns null if empty.

## Q8. What is PriorityQueue?

**Answer:**

PriorityQueue is a Queue implementation that processes elements according to priority rather than insertion order.

By default, the smallest element has the highest priority.

## Q9. What is the internal data structure of PriorityQueue?

**Answer:**

PriorityQueue uses a binary heap internally. By default, it uses a min-heap for natural ordering.

## Q10. Does PriorityQueue maintain insertion order?

**Answer:**

No. PriorityQueue processes elements according to priority, not insertion order. Its iterator does not guarantee sorted order.

## Q11. Can PriorityQueue store null values?

**Answer:**

No. PriorityQueue does not allow null elements.

## Q12. What is Deque?

**Answer:**

Deque stands for Double Ended Queue. It allows insertion and removal of elements from both the front and rear.

## Q13. What is ArrayDeque?

**Answer:**

ArrayDeque is a resizable-array implementation of the Deque interface. It supports insertion and removal at both ends.

## Q14. What is the difference between LinkedList and ArrayDeque?

**Answer:**

LinkedList uses a doubly linked list internally, whereas ArrayDeque uses a resizable array.

ArrayDeque is generally preferred for ordinary Queue and Stack operations when null elements are not needed.

## Q15. Is Queue thread-safe?

**Answer:**

Not all Queue implementations are thread-safe. LinkedList, PriorityQueue and ArrayDeque are not thread-safe by default.

For concurrent applications, we can use BlockingQueue implementations such as ArrayBlockingQueue or LinkedBlockingQueue.

## Q16. What is BlockingQueue?

**Answer:**

BlockingQueue is an interface designed for concurrent producer-consumer applications.

If the Queue is empty, a consumer can wait until an element becomes available. If the Queue is full, a producer can wait until space becomes available.

## Q17. What is the difference between Queue and Deque?

**Answer:**

Queue generally processes elements from one end and removes from the other end. Deque allows insertion and removal from both ends.

## Q18. Which Queue is best for Stack implementation in Java?

**Answer:**

ArrayDeque is generally recommended for Stack operations because it provides efficient operations at both ends.

## Q19. What is the time complexity of PriorityQueue?

**Answer:**

- `offer()` – O(log n)
- `poll()` – O(log n)
- `peek()` – O(1)
- `contains()` – O(n)

## Q20. What is the difference between ArrayBlockingQueue and LinkedBlockingQueue?

**Answer:**

ArrayBlockingQueue uses a fixed-size array internally, whereas LinkedBlockingQueue uses linked nodes and can be optionally bounded.

Both implement BlockingQueue and support thread-safe producer-consumer operations.

---

# 14. Important Queue Topics to Revise

- [ ] Queue interface and FIFO principle.
- [ ] Queue methods: add(), offer(), remove(), poll(), element(), peek().
- [ ] LinkedList as Queue.
- [ ] PriorityQueue internal working.
- [ ] Min-Heap and Max-Heap.
- [ ] Comparator in PriorityQueue.
- [ ] Deque and ArrayDeque.
- [ ] Queue vs Stack.
- [ ] BlockingQueue.
- [ ] ArrayBlockingQueue vs LinkedBlockingQueue.
- [ ] Queue time complexity.
- [ ] Real-time producer-consumer applications.

---

# 15. Quick Revision

| Concept | Remember |
|---|---|
| Queue | FIFO |
| Stack | LIFO |
| LinkedList | Doubly linked list |
| PriorityQueue | Priority-based processing |
| ArrayDeque | Resizable array, operations at both ends |
| Deque | Double Ended Queue |
| BlockingQueue | Thread-safe producer-consumer processing |
| `offer()` | Insert element |
| `poll()` | Remove head |
| `peek()` | Read head without removing |

**Interview Tip:** For Java backend developer interviews, focus especially on FIFO, Queue methods, PriorityQueue internal working, binary heaps, Comparator, Deque, ArrayDeque and BlockingQueue.

**Next Topic:** Java Collections Framework revision and practical coding problems.