# array

Array-based list implementation following `ListADT`.

## Files
| File | Purpose |
| :--- | :--- |
| `SimpleArrayList.java` | Fixed-capacity array list implementing `ListADT` |

## Design
- Uses a fixed-size `Object[] data` array and an integer `count` to track active elements.
- Removing an element shifts subsequent elements one position to the left.

## Public API
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `SimpleArrayList(int capacity)` | Creates an empty list with a fixed capacity | O(1) |
| `void add(Object item)` | Appends an element if space is available | O(1) |
| `void remove(int index)` | Removes an element and shifts remaining items left | O(n) |
| `Object get(int index)` | Returns the element at `index`, or `null` if invalid | O(1) |
| `int size()` | Returns the number of stored elements | O(1) |
| `boolean isEmpty()` | Checks whether the list is empty | O(1) |
| `void display()` | Prints all elements in order | O(n) |

## Demo
See `../demo/MainDemo.java`.
