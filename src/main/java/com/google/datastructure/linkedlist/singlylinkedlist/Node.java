package com.google.datastructure.linkedlist.singlylinkedlist;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class Node {
    private int data;
    private Node next;

    public Node(int data) {
        this.data = data;
    }
}
