package stack;

import core.StackADT;

public class CustomStack implements StackADT {
    private char[] data;
    private int top;

    public CustomStack(int size) {
        data = new char[size];
        top = -1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public void push(char value) {
        if (top < data.length - 1) {
            data[++top] = value;
        }
    }

    @Override
    public char pop() {
        if (isEmpty()) {
            return '\0';
        }
        return data[top--];
    }

    @Override
    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return data[top];
    }
}
