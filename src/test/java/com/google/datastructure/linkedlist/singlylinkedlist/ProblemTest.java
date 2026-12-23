package com.google.datastructure.linkedlist.singlylinkedlist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void reverse() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        Utility.print(list.getHead());
        Node reverse = Problem.reverse(list.getHead());
        Utility.print(reverse);
    }

    @Test
    void reverseV1() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        Utility.print(list.getHead());
        Node reverse = Problem.reverseV1(list.getHead());
        System.out.println("printing after reversing");
        Utility.print(reverse);
    }

    @Test
    void reverseV2() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        Utility.print(list.getHead());
        Node reverse = Problem.reverseV2(list.getHead(),3);
        System.out.println("printing after reversing");
        Utility.print(reverse);
    }

    @Test
    void solve1() {
        GSinglyLinkedList list = new GSinglyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        System.out.println(Problem.solve1(list.getHead(),10));

    }
}
