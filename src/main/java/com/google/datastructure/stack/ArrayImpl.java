package com.google.datastructure.stack;

import com.gyan.datastructure.stack.StackOverflowException;

public class ArrayImpl implements GStack{
    private static int DEFAULT_CAPACITY=10;
    private int[] bucket;
    int top=0;

    public ArrayImpl(){
        this(DEFAULT_CAPACITY);
    }
    public ArrayImpl(int capacity){
        bucket = new int[capacity];
    }

    @Override
    public void push(int key) {
        if(isFull()){
            throw new RuntimeException("stack is full");
        }
        bucket[top++] = key;
    }

    @Override
    public int peek() {
        if(isEmpty())
            throw new RuntimeException("stack is empty");
        return bucket[top-1];
    }

    @Override
    public int pop() {
        if(isEmpty())
            throw new RuntimeException("stack is empty");
        return bucket[--top];
    }

    @Override
    public boolean isEmpty() {
        return top==0;
    }

    public boolean isFull(){
        return top == bucket.length;
    }
}
