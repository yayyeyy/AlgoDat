# demo

Driver program used to test and demonstrate all modules in the `AlgoDat` library.

## Files
| File | Purpose |
| :--- | :--- |
| `MainDemo.java` | Runs sample operations for Array, LinkedList, Stack, Queue, Sorting, Searching, Tree, and Graph |

## How to Run
From the root `AlgoDat/` folder:
```powershell
javac demo/MainDemo.java
java demo.MainDemo
```

## What It Tests
| Module | Tested Behavior |
| :--- | :--- |
| `array` | `add`, `remove`, `display` on `SimpleArrayList` |
| `linkedlist` | `add`, `remove`, `display` on `SinglyLinkedList` |
| `stack` | Infix-to-Postfix conversion (`A+B*C` -> `ABC*+`) |
| `queue` | `enqueue`, `dequeue`, `display` on `CustomQueue` |
| `sorting` | `quickSort` on an unsorted score array |
| `searching` | `linearSearch` (unsorted) and `binarySearch` (sorted) |
| `tree` | `insert`, `inorder`, `preorder`, `postorder`, `search` on `BinarySearchTree` |
| `graph` | `addEdge`, `display`, `bfs`, `dfs` on `SimpleGraph` |
