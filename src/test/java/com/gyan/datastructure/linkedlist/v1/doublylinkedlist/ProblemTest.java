package com.gyan.datastructure.linkedlist.v1.doublylinkedlist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1() {
        Node node1=new Node(1);
        Node node2=new Node(2);
        Node node3=new Node(3);
        Node node4=new Node(4);
        node1.next=node2;
        node2.next=node3;
        node3.next=node4;
        node4.prev=node3;
        node3.prev=node2;
        node2.prev=node1;
        print(node1);
      Node newHead =  Problem.solve1(node1);
      print(newHead);
    }


    public void print(Node head){
        Node current = head;
        while (current != null){
            System.out.print(current.data);
            if(current.next != null){
                System.out.print("-->");
            }
            current=current.next;
        }
        System.out.println();
    }
}
