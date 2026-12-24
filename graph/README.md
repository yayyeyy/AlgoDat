# graph

Undirected graph implementation using an Adjacency List with BFS and DFS traversals.

## Files
| File | Purpose |
| :--- | :--- |
| `SimpleGraph.java` | Undirected graph with `addEdge`, `display`, `bfs`, and `dfs` |

## Design
- Uses an array of `LinkedList<Integer>` as the adjacency list.
- Edges are **undirected** (adding `(src, dest)` connects both ways).
- `bfs` uses a queue for level-by-level traversal, while `dfs` uses recursion.

## Public API
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `SimpleGraph(int vertices)` | Creates a graph with `vertices` nodes (`0` to `vertices - 1`) | O(V) |
| `void addEdge(int src, int dest)` | Adds an undirected edge between `src` and `dest` | O(1) |
| `void display()` | Prints each vertex and its neighbors | O(V + E) |
| `void bfs(int start)` | Breadth-First Search starting from `start` | O(V + E) |
| `void dfs(int start)` | Depth-First Search starting from `start` | O(V + E) |

## Demo
See `../demo/MainDemo.java`.