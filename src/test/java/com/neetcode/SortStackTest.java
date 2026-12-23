package com.neetcode;


import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class SortStackTest {

    @Test
    void solve() {
        Stack<Integer> stack = new Stack<>();
        stack.push(5);
        stack.push(4);
        stack.push(3);
        stack.push(2);
        stack.push(1);
        stack.push(15);
        System.out.println(stack);
        SortStack.solve(stack);
        System.out.println(stack);
    }
}
