package com.gyan.datastructure.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackV2Test {

    @Test
    void push() throws StackOverflowException, StackUnderflowException {
        StackV2 stackV2 = new StackV2();
        stackV2.push(30);
        stackV2.push(20);
        stackV2.push(10);
        while (!stackV2.isEmpty())
            System.out.println(stackV2.pop());
    }
}
