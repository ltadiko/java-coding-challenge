package dev.lakshman.hackerrank;

public class Stack {
    Integer[] stack = new Integer[100];
    int top = 0;

    public void push(int element) {
        if (top == stack.length) throw new RuntimeException("Stack overflow");
        stack[top] = element;
        top++;
    }

    public void pop() {
        if (top == 0) throw new RuntimeException("Stack is empty");
        stack[--top] = null;
    }

    //last pushed element
    public int top() {
        if (top == 0) throw new RuntimeException("Stack is empty");
        return stack[top-1];
    }

}
