package com.gyan.datastructure.stack.v1.impl;

import com.gyan.datastructure.stack.StackUnderflowException;
import com.gyan.datastructure.stack.v1.Stack;

public class LinkedListStack implements Stack {

    private Node top;
    private int size=0;

    @Override
    public boolean isEmpty() {
        return size==0;
    }

    @Override
    public void push(int key) {
       Node node = new Node(key);
       node.next=top;
       top=node;
       size++;
    }

    @Override
    public int pop() throws StackUnderflowException {
        if(isEmpty())
            throw new StackUnderflowException("stack is empty");
        int data = top.data;;
        top=top.next;
        size--;
        return data;
    }

    @Override
    public int peek() throws StackUnderflowException {
        if(isEmpty())
            throw new StackUnderflowException("stack is empty");
        return top.data;
    }

    @Override
    public int size() {
        return size;
    }


    static class Node{
        int data;
        Node next;
        public Node(int key){
            data=key;
        }
    }
}
