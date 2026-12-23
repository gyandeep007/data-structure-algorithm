package com.gyan.datastructure.linkedlist;

import org.junit.jupiter.api.Test;

import javax.naming.OperationNotSupportedException;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

class SingleLinkedListTest {

    @Test
    void deleteAtEnd() throws OperationNotSupportedException {
        SingleLinkedList list = new SingleLinkedList();
        list.insertAtBegin(5);
        System.out.println(list.printList());
        list.deleteAtEnd();
        System.out.println(list.printList());

    }
}
