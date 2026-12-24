# Technical Report: AlgoDat Java Library

**Author:** Yara Dzakiyatul Fitriyah (F1D02510097)  
**Course:** Algorithm & Data Structure  

## 1. Introduction
This library packages the fundamental data structures and algorithms studied during the semester into a single, reusable Java codebase. The design prioritizes simplicity, readability, and clear separation between Abstract Data Types (ADTs) and their concrete implementations.

## 2. Library Design & ADT
All linear data structures implement interfaces defined in the `core` package:
- `ListADT`: Implemented by both `SimpleArrayList` (`array`) and `SinglyLinkedList` (`linkedlist`).
- `StackADT`: Implemented by `CustomStack` (`stack`) following the LIFO principle.
- `QueueADT`: Implemented by `CustomQueue` (`queue`) following the FIFO principle.

Using interfaces allows each structure to be used consistently and demonstrates object-oriented abstraction and polymorphism in Java.

## 3. Complexity Analysis (Big-O)

### Data Structures
| Structure | Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- |
| `SimpleArrayList` | `add` / `get` | $O(1)$ | $O(n)$ |
| `SimpleArrayList` | `remove` | $O(n)$ | $O(n)$ |
| `SinglyLinkedList` | `add` (tail) | $O(1)$ | $O(n)$ |
| `SinglyLinkedList` | `get` / `remove` | $O(n)$ | $O(n)$ |
| `CustomStack` | `push` / `pop` / `peek` | $O(1)$ | $O(n)$ |
| `CustomQueue` | `enqueue` / `dequeue` | $O(1)$ | $O(n)$ |
| `BinarySearchTree` | `insert` / `search` | $O(\log n)$ avg, $O(n)$ worst | $O(n)$ |
| `SimpleGraph` | `bfs` / `dfs` | $O(V + E)$ | $O(V + E)$ |

### Sorting & Searching Algorithms
| Algorithm | Best | Average | Worst | Space |
| :--- | :--- | :--- | :--- | :--- |
| Bubble Sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| Selection Sort | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| Insertion Sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| Shell Sort | $O(n \log n)$ | $O(n^{1.5})$ | $O(n^2)$ | $O(1)$ |
| Merge Sort | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ |
| Quick Sort | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$ |
| Linear Search | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ |
| Binary Search | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(1)$ |

## 4. Testing & Verification
All modules are verified through `demo/MainDemo.java`, which tests:
1. Insertion, deletion, and display on `SimpleArrayList` and `SinglyLinkedList`.
2. Infix-to-Postfix conversion (`A+B*C` $\rightarrow$ `ABC*+`) using `CustomStack`.
3. FIFO enqueue, dequeue, and display on `CustomQueue`.
4. Sorting an unsorted array of exam scores using `QuickSort` (and other algorithms available in `SortAlgorithms`).
5. Element lookup with `LinearSearch` (unsorted) and `BinarySearch` (sorted).
6. BST insertion, search, and Inorder/Preorder/Postorder traversals.
7. Undirected graph creation, adjacency list display, BFS, and DFS traversals.

## 5. Conclusion
The `AlgoDat` library successfully integrates ADT design, Array, Linked List, Stack, Queue, Sorting, Searching, Tree, and Graph implementations into a clean, working Java project ready for reuse and demonstration.
