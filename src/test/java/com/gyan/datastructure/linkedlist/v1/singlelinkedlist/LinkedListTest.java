package com.gyan.datastructure.linkedlist.v1.singlelinkedlist;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void printList() {
        LinkedList list = createList();
        list.printList();
    }

    public LinkedList createList(){
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        return list;
    }

    @Test
    @DisplayName("testing delete last element in case of list contains more than one element")
    void deleteLastT1() {
        LinkedList list = createList();
        list.printList();
        list.deleteLast();
        list.printList();
    }

    @Test
    @DisplayName("testing delete last element in case of list contains one element")
    void deleteLastT2() {
        LinkedList list = new LinkedList(5);
        list.printList();
        list.deleteLast();
        list.printList();

    }

    @Test
    @DisplayName("testing delete last element in case of list is empty")
    void deleteLastT3() {
        LinkedList list = new LinkedList();
        list.printList();
        list.deleteLast();
        list.printList();

    }
    @Test
    @DisplayName("testing delete last element in case of list contains more than one element")
    void deleteLastV1T1() {
        LinkedList list = createList();
        list.printList();
        list.deleteLastV1();
        list.printList();
    }

    @Test
    @DisplayName("testing delete last element in case of list contains one element")
    void deleteLastV1T2() {
        LinkedList list = new LinkedList(5);
        list.printList();
        list.deleteLastV1();
        list.printList();

    }

    @Test
    @DisplayName("testing delete last element in case of list is empty")
    void deleteLastV1T3() {
        LinkedList list = new LinkedList();
        list.printList();
        list.deleteLastV1();
        list.printList();

    }
    @Test
    @DisplayName("testing delete last element in case of list contains more than one element")
    void deleteLastV2T1() {
        LinkedList list = createList();
        list.printList();
        list.deleteLastV2();
        list.printList();
    }

    @Test
    @DisplayName("testing delete last element in case of list contains one element")
    void deleteLastV2T2() {
        LinkedList list = new LinkedList(5);
        list.printList();
        list.deleteLastV2();
        list.printList();

    }

    @Test
    @DisplayName("testing delete last element in case of list is empty")
    void deleteLastV2T3() {
        LinkedList list = new LinkedList();
        list.printList();
        list.deleteLastV2();
        list.printList();

    }
    @Test
    @DisplayName("testing delete last element in case of list contains more than one element")
    void deleteLastV3T1() {
        LinkedList list = createList();
        list.printList();
        list.deleteLastV3();
        list.printList();
    }

    @Test
    @DisplayName("testing delete last element in case of list contains one element")
    void deleteLastV3T2() {
        LinkedList list = new LinkedList(5);
        list.printList();
        list.deleteLastV3();
        list.printList();

    }

    @Test
    @DisplayName("testing delete last element in case of list is empty")
    void deleteLastV3T3() {
        LinkedList list = new LinkedList();
        list.printList();
        list.deleteLastV3();
        list.printList();

    }

    @Test
    void printListV1() {
        LinkedList list = createList();
        list.printListV1();
    }
    @Test
    void printListV2() {
        LinkedList list = createList();
        list.printListV2();
    }
    @Test
    void printListV3() {
        LinkedList list = createList();
        list.printListV3();
    }

    @Test
    void add() {
        LinkedList list = new LinkedList();
        list.add(0,5);
        list.printList();
        list.add(2,6);
        list.printList();
    }


    @Test
    void remove() {
        LinkedList list = createList();
        System.out.println(list.remove(0));
        list.printList();
        System.out.println(list.remove(list.size()-1));
        list.printList();
    }

    @Test
    void searchV1() {
        LinkedList list = createList();
        System.out.println(list.searchV1(1));
        System.out.println(list.searchV1(2));
        System.out.println(list.searchV1(3));
        System.out.println(list.searchV1(4));
        System.out.println(list.searchV1(5));
        System.out.println(list.searchV1(6));
    }

    public Node createNode(){
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        node1.setNext(node2);
        node2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(node5);
        return node1;
    }

    @Test
    void searchV2() {
        Node head = createNode();
        LinkedList list = new LinkedList();
        System.out.println(list.searchV2(head,1));
        System.out.println(list.searchV2(head,2));
        System.out.println(list.searchV2(head,3));
        System.out.println(list.searchV2(head,4));
        System.out.println(list.searchV2(head,5));
        System.out.println(list.searchV2(head,6));
    }
}
