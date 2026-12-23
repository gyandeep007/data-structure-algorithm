package com.google.datastructure.linkedlist.circularlinkedlist;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

class CircularLinkedListTest {

    @Test
    void addLast() {
        CircularLinkedList list = new CircularLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addFirst(5);
        list.print();

    }

    @Test
    void testList(){
        LinkedList<Integer> list = new LinkedList<>();

    }
}
