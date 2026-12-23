package com.gyan.datastructure.stack;

import java.lang.reflect.Array;

public class StackArray<T> implements IStack<T> {
    private T[] stack;
    private int top=-1;

    public StackArray(Class<T> clazz,int size){
        stack = (T[]) Array.newInstance(clazz,size);
        top=-1;
    }
    public StackArray(Class<T> clazz){
        this(clazz,10);
    }


    @Override
    public void push(T t) throws StackOverflowException {
       if(isFull())
           throw new StackOverflowException("stack is full");
       stack[++top] = t;
    }

    @Override
    public T pop() throws StackUnderflowException {
        if(isEmpty())
            throw new StackUnderflowException("stack is empty");
        T temp = stack[top--];
        return temp;

    }

    @Override
    public T peek() {
        return top == -1?null:stack[top];
    }

    public boolean isEmpty(){
        return top == -1;
    }
    public boolean isFull(){
        return top == stack.length-1;
    }

    public int count(){
        return top+1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i=top;
        sb.append("[");

        while (i>=0) {
            sb.append(stack[i] + "\t");
            i--;
        }
        sb.append("]");
        return sb.toString();
    }
}
