package array;

import core.ListADT;

public class SimpleArrayList implements ListADT {
    private Object[] data;
    private int count;

    public SimpleArrayList(int capacity) {
        data = new Object[capacity];
        count = 0;
    }

    @Override
    public void add(Object item) {
        if (count < data.length) {
            data[count] = item;
            count++;
        } else {
            System.out.println("Array is full!");
        }
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= count) {
            System.out.println("Invalid index!");
            return;
        }
        // Geser elemen ke kiri
        for (int i = index; i < count - 1; i++) {
            data[i] = data[i + 1];
        }
        data[count - 1] = null;
        count--;
    }

    @Override
    public Object get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return data[index];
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
            System.out.println("Array is empty!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
