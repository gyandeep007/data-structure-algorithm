package com.google.datastructure.linkedlist.singlylinkedlist;

public class Utility {

    public static void print(Node head){
        Node current = head;
        while (current != null){
            System.out.print(current.getData());
            current = current.getNext();
            if(current!=null)
                System.out.print("-->");
        }
    }
}
