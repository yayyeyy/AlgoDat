# linkedlist

Singly linked list implementation following `ListADT`.

## Files
| File | Purpose |
| :--- | :--- |
| `Node.java` | Node holding `Object data` and a reference to `next` |
| `SinglyLinkedList.java` | Singly linked list implementing `ListADT` |

## Design
- Maintains `head`, `tail`, and `count` fields.
- Keeping a `tail` reference allows appending at the end in O(1) time.
- Keeping `count` allows `size()` and `isEmpty()` in O(1) time.

## Public API
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `void add(Object item)` | Appends a new node at the tail | O(1) |
| `void remove(int index)` | Removes the node at `index` | O(n) |
| `Object get(int index)` | Returns data at `index`, or `null` if invalid | O(n) |
| `int size()` | Returns the number of nodes | O(1) |
| `boolean isEmpty()` | Checks whether the list is empty | O(1) |
| `void display()` | Prints nodes connected by `->` | O(n) |

## Demo
See `../demo/MainDemo.java`.
