package com.gyan.datastructure.stack.v1;

import com.gyan.datastructure.stack.StackOverflowException;
import com.gyan.datastructure.stack.StackUnderflowException;

public interface Stack {
    boolean isEmpty();
    void push(int key) throws StackOverflowException;
    int pop() throws StackUnderflowException;
    int peek() throws StackUnderflowException;
    int size();
}
