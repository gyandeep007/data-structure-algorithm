package com.google.datastructure.linkedlist.circularlinkedlist;

public class CircularLinkedList {
    private Node tail;
    int size;

    //O(1)
    public void addLast(int key){
        Node node =new Node(key);
        if(isEmpty()){
            node.next =node;
        }else {
            node.next = tail.next;
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public void addFirst(int key){
        Node node =new Node(key);
        if(isEmpty()){
            node.next = node;
        }else{
            node.next=tail.next;
            tail.next=node;
        }
        size++;
    }

    public void print(){
        if(isEmpty()){
            throw new RuntimeException("List is empty");
        }
        Node current = tail.next;
        while (current != tail){
            System.out.print(current.data+"-->");
            current=current.next;
        }
        System.out.println(current.data);
    }

    public boolean isEmpty(){
        return tail == null;
    }
}
