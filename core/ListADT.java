package core;

public interface ListADT {
    void add(Object data);
    void remove(int index);
    Object get(int index);
    int size();
    boolean isEmpty();
    void display();
}
