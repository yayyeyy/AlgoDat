package queue;

import core.QueueADT;

public class CustomQueue implements QueueADT {
    private String[] data;
    private int front;
    private int rear;

    public CustomQueue(int size) {
        data = new String[size];
        front = 0;
        rear = -1;
    }

    @Override
    public boolean isEmpty() {
        return rear < front;
    }

    @Override
    public boolean isFull() {
        return rear == data.length - 1;
    }

    @Override
    public void enqueue(String name) {
        if (isFull()) {
            System.out.println("The queue is full!");
            return;
        }
        data[++rear] = name;
        System.out.println(name + " has been added to the queue.");
    }

    @Override
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("The queue is empty!");
            return;
        }
        System.out.println("Serving customer: " + data[front]);
        front++;
        if (front > rear) {
            front = 0;
            rear = -1;
        }
    }

    @Override
    public void display() {
        if (isEmpty()) {
            System.out.println("The queue is empty!");
            return;
        }
        System.out.println("Customer Queue:");
        for (int i = front; i <= rear; i++) {
            System.out.println((i - front + 1) + ". " + data[i]);
        }
    }
}
