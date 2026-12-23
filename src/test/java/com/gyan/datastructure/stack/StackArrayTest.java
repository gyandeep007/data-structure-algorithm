package com.gyan.datastructure.stack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



class StackArrayTest {
    IStack<Integer> stack;
    @BeforeEach
    void setup() throws StackOverflowException {
         stack = new StackArray<>(Integer.class);
        stack.push(10);
        stack.push(20);
    }
    @Test
    void push() throws StackOverflowException {

        System.out.println(stack);
    }

    @Test
    void pop() throws StackUnderflowException {
       assertEquals(20,stack.pop());
    }

    @Test
    void peek() {
        assertEquals(20,stack.peek());

    }

    @Test
    void isEmpty() {
    }

    @Test
    void isFull() {
    }

    @Test
    void count() {
    }
}
