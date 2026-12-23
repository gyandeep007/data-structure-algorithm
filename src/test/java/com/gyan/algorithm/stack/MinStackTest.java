package com.gyan.algorithm.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinStackTest {

    MinStack<Integer> stack = new MinStack<>();

    @Test
    void push() {
        stack.push(18);
        stack.push(19);
        stack.push(29);
        stack.push(15);
        stack.push(16);
    }

    @Test
    void pop() {
    }

    @Test
    void getMin() {
        push();
        System.out.println(stack.getMin());
    }

    @Test
    public void print(){
        push();
        System.out.println(stack.getMinStack());
        System.out.println(stack.getMainStack());
    }
}
