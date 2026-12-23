package com.gyan.datastructure.linkedlist.v1.singlelinkedlist;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class Node {
    private int data;
    private Node next,random;

    public Node(int data){
        this.data=data;
    }
}
