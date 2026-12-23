package com.gyan.datastructure.stack.v1.impl;

import com.gyan.datastructure.stack.StackUnderflowException;
import com.gyan.datastructure.stack.v1.Stack;

import java.util.ArrayList;
import java.util.List;

public class ArrayListStack implements Stack {
    private List<Integer> list = new ArrayList<>();
    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void push(int key) {
   list.add(key);
    }

    @Override
    public int pop() throws StackUnderflowException {
        return 0;
    }

    @Override
    public int peek() throws StackUnderflowException {
        return 0;
    }

    @Override
    public int size() {
        return 0;
    }
}
