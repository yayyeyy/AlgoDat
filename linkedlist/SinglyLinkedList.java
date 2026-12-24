package linkedlist;

import core.ListADT;

public class SinglyLinkedList implements ListADT {
    private Node head;
    private Node tail;
    private int count;

    public SinglyLinkedList() {
        head = null;
        tail = null;
        count = 0;
    }

    @Override
    public void add(Object item) {
        Node newNode = new Node(item);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        count++;
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= count) {
            System.out.println("Invalid index!");
            return;
        }
        if (index == 0) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
        } else {
            Node prev = head;
            for (int i = 0; i < index - 1; i++) {
                prev = prev.next;
            }
            Node target = prev.next;
            prev.next = target.next;
            if (target == tail) {
                tail = prev;
            }
        }
        count--;
    }

    @Override
    public Object get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.data;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public void display() {
        if (isEmpty()) {
            System.out.println("LinkedList is empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}
