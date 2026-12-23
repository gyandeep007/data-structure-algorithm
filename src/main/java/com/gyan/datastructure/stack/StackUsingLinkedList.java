package com.gyan.datastructure.stack;

import java.util.LinkedList;

// this is custom implementation of stack using linked list
public class StackUsingLinkedList<E> {
    LinkedList<E> lists;

    public StackUsingLinkedList(int size) {
        this.lists = new LinkedList();
    }


    public boolean isEmpty() {
        return lists.size() == 0;
    }

    public void push(E data) {
        lists.addFirst(data);
    }

    public E pop() {
        if (isEmpty())
            return null;

        return lists.removeFirst();
    }

    public E peek() {
        return lists.peek();
    }
}
