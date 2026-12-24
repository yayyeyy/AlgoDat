# AlgoDat Java Library

**Final Project — Algorithm & Data Structure**  
- **Name:** Yara Dzakiyatul Fitriyah  
- **Student ID:** F1D02510097  

A simple, modular Java library built as the final project for the Algorithm and Data Structure course. It implements core Abstract Data Types (ADTs), data structures, and algorithms in a clean, easy-to-understand codebase without external dependencies.

## Overview and Objectives
- Implement every required course topic in one reusable Java library.
- Separate Abstract Data Type (ADT) contracts (`core`) from their concrete implementations.
- Document each package with its own `README.md` covering design, public API, and complexity.
- Provide a runnable demo (`demo/MainDemo.java`) to verify every module.

## Topic Mapping

### Data Structures
| Structure | Package | Principle / Type | Underlying Design |
| :--- | :--- | :--- | :--- |
| `SimpleArrayList` | `array` | Index-based | Fixed-capacity `Object[]` array implementing `ListADT` |
| `SinglyLinkedList` | `linkedlist` | Index / Traversal | Singly linked `Node` with `head` / `tail` implementing `ListADT` |
| `CustomStack` | `stack` | LIFO | Fixed-capacity `char[]` array implementing `StackADT` |
| `CustomQueue` | `queue` | FIFO | Fixed-capacity `String[]` array implementing `QueueADT` |
| `BinarySearchTree` | `tree` | BST Order | Binary `TreeNode` (`left` / `right`) with recursive insert/search/traversals |
| `SimpleGraph` | `graph` | Undirected | Adjacency list (`LinkedList<Integer>[]`) with BFS & DFS |

### Algorithms
| Algorithm | Package | Input Type | Time (Worst) | Extra Space |
| :--- | :--- | :--- | :--- | :--- |
| `bubbleSort` | `sorting` | `int[]` | O(n^2) | O(1) |
| `selectionSort` | `sorting` | `int[]` | O(n^2) | O(1) |
| `insertionSort` | `sorting` | `int[]` | O(n^2) | O(1) |
| `shellSort` | `sorting` | `int[]` | O(n^2) | O(1) |
| `mergeSort` | `sorting` | `int[]` | O(n log n) | O(n) |
| `quickSort` | `sorting` | `int[]` | O(n^2) | O(log n) |
| `linearSearch` | `searching` | `int[]` | O(n) | O(1) |
| `binarySearch` | `searching` | `int[]` (sorted) | O(log n) | O(1) |

## Repository Layout
```text
AlgoDat/
├── README.md                  <- Overview of the entire library (this file)
├── core/
│   ├── README.md              <- Details for ADT interfaces
│   ├── ListADT.java
│   ├── StackADT.java
│   └── QueueADT.java
├── array/
│   ├── README.md              <- Details for array package
│   └── SimpleArrayList.java
├── linkedlist/
│   ├── README.md              <- Details for linkedlist package
│   ├── Node.java
│   └── SinglyLinkedList.java
├── stack/
│   ├── README.md              <- Details for stack package
│   ├── CustomStack.java
│   └── InfixToPostfix.java
├── queue/
│   ├── README.md              <- Details for queue package
│   └── CustomQueue.java
├── sorting/
│   ├── README.md              <- Details for sorting package
│   └── SortAlgorithms.java
├── searching/
│   ├── README.md              <- Details for searching package
│   └── SearchAlgorithms.java
├── tree/
│   ├── README.md              <- Details for tree package
│   ├── TreeNode.java
│   └── BinarySearchTree.java
├── graph/
│   ├── README.md              <- Details for graph package
│   └── SimpleGraph.java
├── demo/
│   ├── README.md              <- How to run & what is tested
│   └── MainDemo.java
└── docs/
    ├── TechnicalReport.md     <- Technical report & complexity analysis
    └── MIMSE/
        ├── README.md          <- MIMSE 2026 attendance report & summary
        ├── Bukti Kehadiran.png
        ├── MIMSE notes 1.pdf
        └── MIMSE notes 2.pdf
```

Each folder contains its own `README.md` with details on files, design, public API, Big-O complexity, and usage notes.

## Design and ADT
- **ADT Interfaces (`core`)**: `ListADT`, `StackADT`, and `QueueADT` define clear contracts implemented by `array`, `linkedlist`, `stack`, and `queue`.
- **Simple & Readable**: Written cleanly so every operation is easy to trace, understand, and explain.
- **Zero External Dependencies**: Uses standard Java (JDK 8+) only.

## Build and Run
Make sure Java (JDK) is installed. From the root `AlgoDat/` folder:

```powershell
javac demo/MainDemo.java
java demo.MainDemo
```

## Testing and Evaluation
All modules are verified through `demo/MainDemo.java`, which runs tests for:
- `SimpleArrayList` & `SinglyLinkedList`: `add`, `remove`, `display`
- `CustomStack` & `InfixToPostfix`: converting `A+B*C` to `ABC*+`
- `CustomQueue`: `enqueue`, `dequeue`, `display`
- `SortAlgorithms`: `quickSort` on an unsorted score array
- `SearchAlgorithms`: `linearSearch` (unsorted) and `binarySearch` (sorted)
- `BinarySearchTree`: `insert`, `inorder`, `preorder`, `postorder`, `search`
- `SimpleGraph`: `addEdge`, `display`, `bfs`, `dfs`

## Technical Report
For the full technical report and complexity summary, see [`docs/TechnicalReport.md`](docs/TechnicalReport.md).

## MIMSE Report
- [My MIMSE 2026 Report](docs/MIMSE/README.md)