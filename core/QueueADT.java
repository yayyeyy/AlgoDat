package core;

public interface QueueADT {
    void enqueue(String data);
    void dequeue();
    boolean isEmpty();
    boolean isFull();
    void display();
}
