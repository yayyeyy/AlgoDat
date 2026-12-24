# sorting

Six classic sorting algorithms implemented for `int[]` arrays.

## Files
| File | Purpose |
| :--- | :--- |
| `SortAlgorithms.java` | Static methods for Bubble, Selection, Insertion, Shell, Merge, and Quick Sort |

## Design
- All methods are `static`, so they can be called directly without creating an object.
- Most algorithms sort **in-place** ($O(1)$ extra space), except Merge Sort ($O(n)$ temporary arrays) and Quick Sort ($O(\log n)$ recursion stack).

## Public API
| Method | Best | Average | Worst | Extra Space |
| :--- | :--- | :--- | :--- | :--- |
| `static void bubbleSort(int[] arr)` | O(n) | O(n^2) | O(n^2) | O(1) |
| `static void selectionSort(int[] arr)` | O(n^2) | O(n^2) | O(n^2) | O(1) |
| `static void insertionSort(int[] arr)` | O(n) | O(n^2) | O(n^2) | O(1) |
| `static void shellSort(int[] arr)` | O(n log n) | O(n^1.5) | O(n^2) | O(1) |
| `static void mergeSort(int[] arr, int left, int right)` | O(n log n) | O(n log n) | O(n log n) | O(n) |
| `static void quickSort(int[] arr, int low, int high)` | O(n log n) | O(n log n) | O(n^2) | O(log n) |

## Demo
See `../demo/MainDemo.java`.
