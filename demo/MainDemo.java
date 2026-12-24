package demo;

import array.SimpleArrayList;
import linkedlist.SinglyLinkedList;
import stack.InfixToPostfix;
import queue.CustomQueue;
import sorting.SortAlgorithms;
import searching.SearchAlgorithms;
import tree.BinarySearchTree;
import graph.SimpleGraph;

import java.util.Arrays;

public class MainDemo {
    public static void main(String[] args) {

        // 1. Array
        System.out.println("=== 1. ARRAY ===");
        SimpleArrayList arrList = new SimpleArrayList(5);
        arrList.add("Java");
        arrList.add("Python");
        arrList.add("C++");
        arrList.display();
        arrList.remove(1);
        System.out.print("After remove index 1: ");
        arrList.display();

        // 2. LinkedList
        System.out.println("\n=== 2. LINKED LIST ===");
        SinglyLinkedList linkedList = new SinglyLinkedList();
        linkedList.add("Apple");
        linkedList.add("Carrot");
        linkedList.add("Pizza");
        linkedList.display();
        linkedList.remove(1);
        System.out.print("After remove index 1: ");
        linkedList.display();

        // 3. Stack (Infix to Postfix)
        System.out.println("\n=== 3. STACK (INFIX TO POSTFIX) ===");
        String infix = "A+B*C";
        System.out.println("Infix: " + infix);
        System.out.println("Postfix: " + InfixToPostfix.convert(infix));

        // 4. Queue
        System.out.println("\n=== 4. QUEUE ===");
        CustomQueue queue = new CustomQueue(5);
        queue.enqueue("Alice");
        queue.enqueue("Bob");
        queue.display();
        queue.dequeue();
        queue.display();

        // 5. Sorting
        System.out.println("\n=== 5. SORTING ===");
        int[] scores = {78, 92, 65, 88, 70, 95, 82, 60, 85, 75};
        System.out.println("Original: " + Arrays.toString(scores));

        int[] sortedArr = Arrays.copyOf(scores, scores.length);
        SortAlgorithms.quickSort(sortedArr, 0, sortedArr.length - 1);
        System.out.println("Quick Sort: " + Arrays.toString(sortedArr));

        // 6. Searching
        System.out.println("\n=== 6. SEARCHING ===");
        int target = 88;
        int linIdx = SearchAlgorithms.linearSearch(scores, target);
        int binIdx = SearchAlgorithms.binarySearch(sortedArr, target);
        System.out.println("Linear Search " + target + " found at index: " + linIdx);
        System.out.println("Binary Search " + target + " (sorted) found at index: " + binIdx);

        // 7. Binary Search Tree (BST)
        System.out.println("\n=== 7. BINARY SEARCH TREE ===");
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        System.out.print("Inorder: ");
        bst.inorder();
        System.out.print("Preorder: ");
        bst.preorder();
        System.out.print("Postorder: ");
        bst.postorder();
        System.out.println("Search 40: " + bst.search(40));

        // 8. Graph
        System.out.println("\n=== 8. GRAPH ===");
        SimpleGraph graph = new SimpleGraph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.display();
        graph.bfs(0);
        graph.dfs(0);
    }
}
