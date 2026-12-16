# Java Multithreading – Complete Notes

## 1. What is Multithreading?

**Definition:**

Multithreading is a Java feature that allows multiple threads to execute concurrently within a single process.

A thread is the smallest unit of execution within a process.

In simple words, multithreading allows a program to perform multiple tasks without making every task wait for the previous task to finish.

### Example in real life

Imagine an online banking application:

- Thread 1: Processes a money transfer.
- Thread 2: Fetches account details.
- Thread 3: Sends a transaction notification.
- Thread 4: Generates a transaction report.

These tasks can execute concurrently.

### Why do we use multithreading?

1. To perform multiple tasks concurrently.
2. To improve application responsiveness.
3. To make better use of CPU resources.
4. To handle background tasks.
5. To support concurrent operations in applications.

---

## 2. What is a Process?

**Definition:**

A process is a program that is currently executing in the operating system.

Examples:
- Running a Java application.
- Running a browser.
- Running a music player.

A process can contain multiple threads.

### Difference between Process and Thread

| Process | Thread |
|---|---|
| A program in execution | A unit of execution within a process |
| Has its own memory space | Shares process memory with other threads |
| More expensive to create | Generally less expensive to create |
| Independent of other processes | Threads within a process can share resources |
| Communication is comparatively complex | Communication through shared memory is possible |

---

## 3. What is a Thread?

**Definition:**

A thread is an independent path of execution within a process.

Java applications start with at least one thread called the main thread.

### Example

```java
public class MainExample {

    public static void main(String[] args) {

        System.out.println("Hello Java");

        System.out.println(
            Thread.currentThread().getName()
        );
    }
}
```

Output:

```text
Hello Java
main
```

### Explanation

- `main()` is the entry point of the Java application.
- The JVM starts the main thread to execute the main method.
- `Thread.currentThread()` returns the currently executing thread.
- `getName()` returns its name.

---

## 4. How to Create Threads in Java

There are two traditional ways to create and start a thread.

### Method 1: Extending the Thread Class

**Definition:**

We can create a thread by extending the `Thread` class and overriding its `run()` method.

Syntax:

```java
class MyThread extends Thread {

    @Override
    public void run() {

        // Task to execute
    }
}
```

Example:

```java
class MyThread extends Thread {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                "Child Thread: " + i
            );
        }
    }
}

public class ThreadExample {

    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.start();

        System.out.println("Main Thread");
    }
}
```

### Code justification

1. `extends Thread`: Inherits the Thread class functionality.
2. `run()`: Contains the task that the child thread should execute.
3. `new MyThread()`: Creates a thread object.
4. `start()`: Requests the JVM to start a new thread.
5. The JVM schedules the new thread and invokes its `run()` method.

**Important:** Calling `run()` directly does not create a new thread. Always use `start()` when you want a separate thread.

### Method 2: Implementing the Runnable Interface

**Definition:**

Runnable is a functional interface that represents a task to be executed by a thread.

Syntax:

```java
class MyTask implements Runnable {

    @Override
    public void run() {

        // Task to execute
    }
}
```

Example:

```java
class MyTask implements Runnable {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                "Child Thread: " + i
            );
        }
    }
}

public class RunnableExample {

    public static void main(String[] args) {

        MyTask task = new MyTask();

        Thread t = new Thread(task);

        t.start();

        System.out.println("Main Thread");
    }
}
```

### Code justification

1. `implements Runnable`: Defines a task that can be executed by a thread.
2. `run()`: Contains the actual task logic.
3. `new MyTask()`: Creates the task object.
4. `new Thread(task)`: Creates a Thread object and associates it with the task.
5. `start()`: Starts a new thread that executes the task.

**Important distinction:**

- Runnable represents WHAT work should be done.
- Thread represents the execution worker.
- `start()` starts the new thread.

### Thread vs Runnable

| Thread | Runnable |
|---|---|
| Class | Interface |
| Extend Thread | Implement Runnable |
| Task and thread are combined in the class | Separates task from thread |
| Cannot extend another class | Can extend another class |
| Less flexible for reusable task logic | Generally preferred for separating task logic |

**Interview point:** Runnable is generally preferred over extending Thread because Java supports single class inheritance, and Runnable separates task definition from thread management.

---

## 5. Thread Lifecycle

**Definition:**

Thread Lifecycle represents the different states a thread goes through from creation until completion.

Java provides six thread states.

| State | Definition |
|---|---|
| NEW | Thread object is created, but `start()` is not called |
| RUNNABLE | Thread is ready to run or currently running |
| BLOCKED | Waiting to acquire a monitor lock |
| WAITING | Waiting indefinitely for another thread's action |
| TIMED_WAITING | Waiting for a specified period |
| TERMINATED | Thread execution has completed |

### Lifecycle example

```java
public class ThreadLifecycleExample {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t = new Thread(() -> {

            System.out.println("Child thread running");

        });

        System.out.println(t.getState());

        t.start();

        t.join();

        System.out.println(t.getState());
    }
}
```

Output:

```text
NEW
Child thread running
TERMINATED
```

### Important points

- `start()` moves a NEW thread into RUNNABLE.
- `sleep()` causes TIMED_WAITING.
- `wait()` can cause WAITING.
- A thread waiting to acquire a monitor lock enters BLOCKED.
- After execution finishes, the thread enters TERMINATED.

Note: RUNNABLE includes both ready-to-run and actively running states in Java.

---

## 6. Important Thread Methods

| Method | Description |
|---|---|
| `start()` | Starts a new thread |
| `run()` | Contains the task executed by the thread |
| `sleep(milliseconds)` | Pauses the current thread for a specified time |
| `join()` | Waits for another thread to complete |
| `getName()` | Returns the thread name |
| `setName()` | Changes the thread name |
| `currentThread()` | Returns the currently executing thread |
| `getState()` | Returns the current thread state |
| `isAlive()` | Checks whether a thread has started and not terminated |
| `interrupt()` | Requests interruption of a thread |
| `isInterrupted()` | Checks the thread's interruption status |
| `yield()` | Hints to the scheduler that the current thread is willing to yield execution |
| `setPriority()` | Sets thread priority |
| `getPriority()` | Gets thread priority |

### Example of important methods

```java
public class ThreadMethodsExample {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t = new Thread(() -> {

            System.out.println("Child thread");

        });

        t.setName("PaymentThread");

        System.out.println(t.getName());

        t.start();

        t.join();

        System.out.println(t.getState());

        System.out.println(t.isAlive());
    }
}
```

Output:

```text
PaymentThread
Child thread
TERMINATED
false
```

### Important method explanations

**1. sleep()**

Temporarily pauses the currently executing thread.

```java
Thread.sleep(1000);
```

1000 milliseconds = 1 second.

**2. join()**

Makes the current thread wait until the specified thread finishes.

```java
t.start();
t.join();
```

Here, the main thread waits for thread `t` to complete.

**3. currentThread()**

Returns the currently executing thread.

```java
Thread.currentThread().getName();
```

**4. isAlive()**

Returns true if a thread has started and has not yet terminated.

**5. interrupt()**

Requests that a thread stop waiting or otherwise respond to interruption. It does not forcibly terminate the thread.

Note: `sleep()` and `join()` can throw `InterruptedException`, so handle or declare this checked exception.

---

## 7. What is Synchronization?

**Definition:**

Synchronization is a mechanism in Java that controls access to shared resources by multiple threads to prevent data inconsistency.

### Why is synchronization required?

Imagine a bank account with ₹1,000.

Two threads attempt withdrawals:

- Thread 1 withdraws ₹700.
- Thread 2 withdraws ₹500.

If both threads read the original balance simultaneously, an incorrect result may occur.

This problem is called a Race Condition.

### What is a Race Condition?

A race condition occurs when multiple threads access and modify shared data concurrently, and the result depends on execution timing.

### What is the synchronized keyword?

Java provides the `synchronized` keyword to control access to shared resources.

Syntax:

```java
synchronized void methodName() {

    // Critical section
}
```

Synchronized block:

```java
synchronized (this) {

    // Critical section
}
```

### Synchronization example

```java
class BankAccount {

    int balance = 1000;

    synchronized void withdraw(int amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(
                "Remaining balance: " + balance
            );

        } else {

            System.out.println(
                "Insufficient balance"
            );
        }
    }
}

public class BankExample {

    public static void main(String[] args)
            throws InterruptedException {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(
            () -> account.withdraw(700)
        );

        Thread t2 = new Thread(
            () -> account.withdraw(500)
        );

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(
            "Final balance: " + account.balance
        );
    }
}
```

Expected final balance:

```text
Final balance: 300
```

The two threads share the same BankAccount object. Its synchronized withdrawal method ensures that only one thread at a time can execute the protected method using that object's lock.

### Types of synchronization

1. Synchronized instance method.
2. Synchronized block.
3. Static synchronized method.

### What is a Critical Section?

A critical section is the part of code that accesses shared resources and needs protection from concurrent access.

---

## 8. What is Deadlock?

**Definition:**

Deadlock is a situation where two or more threads wait indefinitely for locks held by each other.

Example:

- Thread 1 holds Lock A and waits for Lock B.
- Thread 2 holds Lock B and waits for Lock A.
- Neither thread can continue.

### How to prevent deadlock?

1. Acquire locks in a consistent order.
2. Avoid unnecessary nested locks.
3. Keep synchronized sections small.
4. Consider timed locking using `ReentrantLock`.

---

## 9. What is ExecutorService?

**Definition:**

ExecutorService is a Java concurrency framework used to manage and execute tasks using a pool of reusable threads.

Instead of manually creating a new thread for every task, we can submit tasks to a thread pool.

Example:

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {

    public static void main(String[] args) {

        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        executor.submit(() -> {
            System.out.println(
                "Task 1: " +
                Thread.currentThread().getName()
            );
        });

        executor.submit(() -> {
            System.out.println(
                "Task 2: " +
                Thread.currentThread().getName()
            );
        });

        executor.shutdown();
    }
}
```

### Code justification

- `Executors.newFixedThreadPool(2)`: Creates a thread pool with two worker threads.
- `submit()`: Submits a task for execution.
- `shutdown()`: Stops accepting new tasks and allows submitted tasks to finish.

**Why use ExecutorService?**

- Reuses threads.
- Controls the number of worker threads.
- Manages task execution.
- Avoids manually creating too many threads.

---

## 10. Dependencies Required for Multithreading

Java provides built-in multithreading support. You do not need an external Maven or Gradle dependency for basic multithreading.

### Important packages

| Package | Purpose |
|---|---|
| `java.lang` | Thread, Runnable, synchronized-related language support |
| `java.util.concurrent` | ExecutorService, Executors, locks and concurrency utilities |
| `java.util.concurrent.locks` | ReentrantLock and other lock implementations |
| `java.util.concurrent.atomic` | AtomicInteger and other atomic classes |

### Do we need to install anything?

No external library is required.

You need:
- JDK installed.
- Java compiler (`javac`).
- Java runtime.
- An IDE such as VS Code or IntelliJ IDEA (optional).

---

## 11. Real-Time Applications of Multithreading

| Application | Multithreading use case |
|---|---|
| Banking applications | Transaction processing and background jobs |
| E-commerce | Order processing and inventory operations |
| Payment gateways | Processing independent payment tasks |
| File processing | Reading and processing multiple files |
| Web servers | Handling multiple client requests |
| Notification systems | Sending emails and notifications in background |
| Gaming | Audio, graphics and background operations |
| Data processing | Processing large datasets in parallel |

### Real-time Node.js vs Java comparison

| Java | Node.js |
|---|---|
| Supports multiple threads | JavaScript commonly executes on one main event-loop thread |
| `Thread` class | Worker Threads API |
| `Runnable` | Task function or worker task |
| `ExecutorService` | Worker thread pools or task queues |
| `synchronized` | No direct equivalent for ordinary single-threaded JavaScript execution; shared memory with workers needs coordination |

Important: Node.js also supports concurrency through its event loop, asynchronous I/O, and worker threads. It is not correct to say Node.js cannot perform concurrent work.

---

## 12. Advantages of Multithreading

1. Improves application responsiveness.
2. Supports concurrent task execution.
3. Makes better use of available CPU cores when work can run in parallel.
4. Supports background processing.
5. Can improve throughput.

## 13. Disadvantages of Multithreading

1. More complex code.
2. Race conditions.
3. Deadlocks.
4. Difficult debugging.
5. Context-switching overhead.
6. Synchronization can reduce performance if overused.

---

## 14. Important Differences for Interviews

### Concurrency vs Parallelism

| Concurrency | Parallelism |
|---|---|
| Multiple tasks make progress during overlapping periods | Multiple tasks execute at the same instant |
| Can happen on one CPU core through scheduling | Requires multiple execution resources for true simultaneous execution |
| Focuses on managing multiple tasks | Focuses on executing multiple tasks simultaneously |

### start() vs run()

| start() | run() |
|---|---|
| Starts a new thread | Contains the task logic |
| JVM schedules the new thread | Direct invocation is an ordinary method call |
| Can be called only once per Thread object | Can be called like a normal method |

### sleep() vs join()

| sleep() | join() |
|---|---|
| Pauses the current thread | Waits for another thread to finish |
| Takes a time argument | Can wait indefinitely or for a specified time |
| Static method | Instance method |

### wait() vs sleep()

| wait() | sleep() |
|---|---|
| Object class method | Thread class static method |
| Used for thread coordination | Used for pausing execution |
| Releases the object's monitor lock when called inside synchronized code | Does not release locks held by the current thread |
| Must be called while owning the object's monitor | Does not require synchronization |

---

## 15. Interview Questions and Answers

**Q1. What is multithreading?**

Multithreading is a Java feature that allows multiple threads to execute concurrently within a single process.

**Q2. What is a thread?**

A thread is the smallest unit of execution within a process.

**Q3. What are the two traditional ways to create a thread?**

By extending the Thread class and by implementing the Runnable interface.

**Q4. What is the difference between start() and run()?**

`start()` starts a new thread, whereas directly calling `run()` executes it like a normal method.

**Q5. What is a race condition?**

A race condition occurs when multiple threads access shared data concurrently and the result depends on execution timing.

**Q6. What is synchronization?**

Synchronization controls access to shared resources to prevent data inconsistency.

**Q7. What is deadlock?**

Deadlock occurs when threads wait indefinitely for locks held by each other.

**Q8. What are the six thread states?**

NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED.

**Q9. What is Runnable?**

Runnable is a functional interface representing a task that can be executed by a thread.

**Q10. What is ExecutorService?**

ExecutorService manages task execution using reusable worker threads.

**Q11. Can we start the same Thread object twice?**

No. Calling `start()` a second time on the same Thread object throws `IllegalThreadStateException`.

**Q12. Does sleep() release a lock?**

No. `sleep()` does not release any monitor locks held by the current thread.

**Q13. What is the main thread?**

The main thread is the thread that executes the application's `main()` method.

**Q14. What is a thread pool?**

A thread pool is a collection of reusable worker threads that execute submitted tasks.

**Q15. Is multithreading always faster?**

No. Thread creation, synchronization and context switching have overhead. Multithreading helps when the workload benefits from concurrent or parallel execution.

---

## 16. Practical Exercises

Complete these exercises to strengthen your understanding.

1. Create a thread by extending the Thread class.
2. Create a thread using the Runnable interface.
3. Print the current thread name.
4. Change a thread name using `setName()`.
5. Demonstrate `sleep()`.
6. Demonstrate `join()`.
7. Check the thread state using `getState()`.
8. Create a shared counter using two threads.
9. Solve the counter problem using synchronization.
10. Create a fixed thread pool using ExecutorService.

---

## 17. Revision Checklist

- [ ] Understand process and thread.
- [ ] Understand multithreading.
- [ ] Create threads using Thread class.
- [ ] Create threads using Runnable.
- [ ] Understand thread lifecycle.
- [ ] Learn important thread methods.
- [ ] Understand race conditions.
- [ ] Understand synchronization.
- [ ] Understand critical sections.
- [ ] Understand deadlocks.
- [ ] Learn ExecutorService.
- [ ] Practise real-time examples.
- [ ] Prepare interview questions.
- [ ] Complete practical exercises.

---

## Final Revision Point

Remember these concepts:

- **Thread:** Unit of execution.
- **Multithreading:** Multiple threads executing concurrently.
- **Runnable:** Defines the task.
- **Thread:** Executes the task.
- **start():** Starts a new thread.
- **run():** Contains task logic.
- **Lifecycle:** Six thread states.
- **Synchronization:** Controls access to shared resources.
- **Race Condition:** Incorrect result due to concurrent access.
- **Deadlock:** Threads waiting indefinitely for each other's locks.
- **ExecutorService:** Manages reusable worker threads.

**Interview preparation tip:** Practise explaining every concept in your own words and write each example without copying. Understanding the reason behind each method is more important than memorizing syntax.
