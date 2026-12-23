package com.gyan.datastructure.linkedlist.v1.doublylinkedlist;

public class Problem {
    //reverse a doubly LinkedList
    public static Node solve1(Node head){
        Node current = head;
        Node prev = null;
        while (current!=null){
            current.prev = current.next;
            Node temp = current.next;
            current.next = prev;
            prev = current;
            current =temp;
        }
        return prev;
    }
}
