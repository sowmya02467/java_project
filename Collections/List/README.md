# Java LinkedList Methods

## 1. Adding Elements

| Method | Purpose | Example |
|---|---|---|
| `add(value)` | Adds an element at the end | `tasks.add("Login")` |
| `add(index, value)` | Adds an element at a particular index | `tasks.add(1, "Register")` |
| `addFirst(value)` | Adds an element at the beginning | `tasks.addFirst("Start")` |
| `addLast(value)` | Adds an element at the end | `tasks.addLast("Logout")` |

## 2. Accessing Elements

| Method | Purpose | Example |
|---|---|---|
| `get(index)` | Retrieves an element by index | `tasks.get(0)` |
| `getFirst()` | Retrieves the first element | `tasks.getFirst()` |
| `getLast()` | Retrieves the last element | `tasks.getLast()` |
| `peek()` | Retrieves the first element without removing it | `tasks.peek()` |
| `peekFirst()` | Retrieves the first element without removing it | `tasks.peekFirst()` |
| `peekLast()` | Retrieves the last element without removing it | `tasks.peekLast()` |

## 3. Removing Elements

| Method | Purpose | Example |
|---|---|---|
| `remove()` | Removes the first element | `tasks.remove()` |
| `remove(index)` | Removes an element by index | `tasks.remove(1)` |
| `removeFirst()` | Removes the first element | `tasks.removeFirst()` |
| `removeLast()` | Removes the last element | `tasks.removeLast()` |
| `poll()` | Retrieves and removes the first element; returns null if empty | `tasks.poll()` |
| `pollFirst()` | Retrieves and removes the first element; returns null if empty | `tasks.pollFirst()` |
| `pollLast()` | Retrieves and removes the last element; returns null if empty | `tasks.pollLast()` |

### Important Difference

| Method | If List Is Empty |
|---|---|
| `removeFirst()` | Throws `NoSuchElementException` |
| `pollFirst()` | Returns `null` |

## 4. Searching and Checking Methods

| Method | Purpose | Example |
|---|---|---|
| `contains(value)` | Checks whether an element exists | `tasks.contains("Login")` |
| `indexOf(value)` | Returns the first matching index | `tasks.indexOf("Login")` |
| `lastIndexOf(value)` | Returns the last matching index | `tasks.lastIndexOf("Login")` |
| `isEmpty()` | Checks whether the list is empty | `tasks.isEmpty()` |

## 5. Updating and Other Methods

| Method | Purpose | Example |
|---|---|---|
| `set(index, value)` | Updates an element at a particular index | `tasks.set(0, "Dashboard")` |
| `size()` | Returns the number of elements | `tasks.size()` |
| `clear()` | Removes all elements | `tasks.clear()` |
| `offer(value)` | Adds an element at the end as a queue operation | `tasks.offer("Payment")` |
| `offerFirst(value)` | Adds an element at the beginning | `tasks.offerFirst("Start")` |
| `offerLast(value)` | Adds an element at the end | `tasks.offerLast("End")` |

## 6. Most Important Methods to Remember

For now, focus on these methods:

| Operation | Methods |
|---|---|
| Add | `add()`, `addFirst()`, `addLast()` |
| Access | `get()`, `getFirst()`, `getLast()` |
| Remove | `remove()`, `removeFirst()`, `removeLast()` |
| Update | `set()` |
| Check | `contains()`, `isEmpty()` |
| Size | `size()` |

## Revision Notes

- `add()` and `addLast()` add elements at the end.
- `addFirst()` adds elements at the beginning.
- `get()` accesses an element without removing it.
- `peek()` accesses the first element without removing it.
- `poll()` retrieves and removes an element.
- `remove()` removes an element.
- `set()` updates an existing element.
- `clear()` removes all elements.
- `size()` returns the total number of elements.

**Note:** `offer()`, `offerFirst()`, and `offerLast()` are queue/deque operations. They are particularly useful when using LinkedList as a Queue or Deque.