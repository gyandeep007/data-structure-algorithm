package com.gyan.datastructure.stack.v1.impl;

import com.gyan.datastructure.stack.StackOverflowException;
import com.gyan.datastructure.stack.StackUnderflowException;
import com.gyan.datastructure.stack.v1.Stack;

public class ArrayStack implements Stack {

    int[] bucket;
    int top=-1;

    public ArrayStack(int capacity){
        bucket = new int[capacity];
    }

    @Override
    public boolean isEmpty() {
        return top==-1;
    }

    @Override
    public void push(int key) throws StackOverflowException {
      if(isFull())
          throw new StackOverflowException("stack is full");
      bucket[++top]=key;
    }

    @Override
    public int pop() throws StackUnderflowException {
        if(isEmpty())
            throw new StackUnderflowException("stack is empty");
        return bucket[top--];
    }

    @Override
    public int peek() throws StackUnderflowException {
        if(isEmpty())
            throw new StackUnderflowException("stack is empty");
        return bucket[top];
    }

    @Override
    public int size() {
        return top+1;
    }

    boolean isFull(){
        return top+1 == bucket.length;
    }
}
