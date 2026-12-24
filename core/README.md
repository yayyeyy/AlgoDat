# core

Abstract Data Type (ADT) interfaces used as the blueprint for linear data structures in this library.

## Files
| File | Purpose |
| :--- | :--- |
| `ListADT.java` | Interface defining basic list operations |
| `StackADT.java` | Interface defining LIFO stack operations |
| `QueueADT.java` | Interface defining FIFO queue operations |

## Public API
### `ListADT`
- `void add(Object data)` — Adds an element to the list.
- `void remove(int index)` — Removes the element at the given index.
- `Object get(int index)` — Returns the element at the given index.
- `int size()` — Returns the number of elements.
- `boolean isEmpty()` — Checks whether the list is empty.
- `void display()` — Prints all elements.

### `StackADT`
- `void push(char data)` — Pushes a character onto the top of the stack.
- `char pop()` — Removes and returns the top character.
- `char peek()` — Returns the top character without removing it.
- `boolean isEmpty()` — Checks whether the stack is empty.

### `QueueADT`
- `void enqueue(String data)` — Adds an element to the rear of the queue.
- `void dequeue()` — Removes the front element from the queue.
- `boolean isEmpty()` — Checks whether the queue is empty.
- `boolean isFull()` — Checks whether the queue has reached its capacity.
- `void display()` — Prints all elements in the queue.
