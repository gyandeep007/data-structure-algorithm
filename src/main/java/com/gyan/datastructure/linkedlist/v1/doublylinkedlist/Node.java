package com.gyan.datastructure.linkedlist.v1.doublylinkedlist;

import lombok.Getter;


public class Node {
    public int data;
    public Node prev;
    public Node next;

    public Node(int key){
        this.data = key;
    }
}
