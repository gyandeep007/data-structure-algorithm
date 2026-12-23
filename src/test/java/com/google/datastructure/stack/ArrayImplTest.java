package com.google.datastructure.stack;

import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ArrayImplTest {

    GStack stack = new ArrayImpl();

    @Test
    void push() {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

    }

    @Test
    void peek() {
    }

    @Test
    void pop() {
    }

    @Test
    void isEmpty() {
    }

    @Test
    void isFull() {
    }
}
