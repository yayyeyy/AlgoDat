# searching

Linear Search and Binary Search algorithms for `int[]` arrays.

## Files
| File | Purpose |
| :--- | :--- |
| `SearchAlgorithms.java` | Static methods for Linear Search and Binary Search |

## Design
- `linearSearch` works on any array (sorted or unsorted).
- `binarySearch` requires the array to be **already sorted** in ascending order.
- Both return the index of the target if found, or `-1` if not found.

## Public API
| Method | Description | Time Complexity | Space |
| :--- | :--- | :--- | :--- |
| `static int linearSearch(int[] arr, int target)` | Checks each element one by one | O(n) | O(1) |
| `static int binarySearch(int[] arr, int target)` | Repeatedly divides the sorted search range in half | O(log n) | O(1) |

## Demo
See `../demo/MainDemo.java`.
