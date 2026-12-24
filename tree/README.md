# tree

Binary Search Tree (BST) implementation with insert, search, and three depth-first traversals.

## Files
| File | Purpose |
| :--- | :--- |
| `TreeNode.java` | Node holding `int data`, `left`, and `right` references |
| `BinarySearchTree.java` | BST with recursive insert, search, and traversal methods |

## Design
- Maintains a single `root` reference (`null` when empty).
- Follows the **BST property**: smaller values go to the left subtree, larger values go to the right subtree.
- Duplicate values are ignored.

## Public API
| Method | Description | Complexity (Avg / Worst) |
| :--- | :--- | :--- |
| `void insert(int data)` | Inserts a new value while maintaining BST order | O(log n) / O(n) |
| `boolean search(int data)` | Returns `true` if `data` exists in the tree | O(log n) / O(n) |
| `void inorder()` | Prints `left -> root -> right` (sorted order) | O(n) |
| `void preorder()` | Prints `root -> left -> right` | O(n) |
| `void postorder()` | Prints `left -> right -> root` | O(n) |

## Example
```java
BinarySearchTree bst = new BinarySearchTree();
bst.insert(50);
bst.insert(30);
bst.insert(70);
bst.inorder();          // 30 50 70
bst.search(30);         // true
