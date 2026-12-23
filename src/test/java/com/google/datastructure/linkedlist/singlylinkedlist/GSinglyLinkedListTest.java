package com.google.datastructure.linkedlist.singlylinkedlist;

import com.google.datastructure.arrays.dynamic.GArrayList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GSinglyLinkedListTest {

    @Test
    void deleteFirst() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.print();
        list.deleteFirst();
        list.print();
        list.deleteLast();
        list.print();
        list.deleteLast();
        list.print();
        list.deleteLast();
        list.print();

    }

    @Test
    void indexOf() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.addLast(6);
        int index = list.indexOf(6);
        System.out.println(index);
    }
}
