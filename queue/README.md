# queue

Array-based Queue (FIFO) implementation for managing waiting lines.

## Files
| File | Purpose |
| :--- | :--- |
| `CustomQueue.java` | Array-based `String` queue implementing `QueueADT` |

## Design
- Uses a `String[] data` array with `front` (`0`) and `rear` (`-1`) indices.
- Follows the **FIFO (First In, First Out)** principle.
- Resets `front` and `rear` when the last remaining element is dequeued.

## Public API
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `CustomQueue(int size)` | Creates a queue with the given capacity | O(1) |
| `void enqueue(String name)` | Adds an item to the rear if not full | O(1) |
| `void dequeue()` | Removes and displays the front item if not empty | O(1) |
| `boolean isEmpty()` | Checks whether `rear < front` | O(1) |
| `boolean isFull()` | Checks whether `rear == data.length - 1` | O(1) |
| `void display()` | Prints all queued items with their queue numbers | O(n) |

## Demo
See `../demo/MainDemo.java`.
