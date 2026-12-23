package com.google.datastructure.linkedlist.doublylinkedlist;

import java.util.NoSuchElementException;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    int size;

    public void addFirst(int key){
        Node node = new Node(key);
        if(head == null){
            tail=node;
        }else{
            node.next=head;
            head.prev=node;
        }
        head=node;
        size++;
    }
    public void addLast(int key){
        Node node = new Node(key);
        if(tail==null){
            head=node;
        }else{
            node.prev=tail;
            tail.next=node;
        }
        tail=node;
        size++;
    }

    public int deleteFirst(){
        if(head==null) {
            throw new NoSuchElementException();
        }
       Node temp = head;
        if(head == tail){
            tail = null;
        }else{
            head.next.prev = null;
        }
        head = head.next;
        temp.next = null;
        size--;
        return temp.data;
    }

    public int deleteLast(){
        if(tail==null)
            throw new NoSuchElementException();
        Node temp = tail;
        if(head==tail){
            head=tail=null;
        }else{
            tail.prev.next=null;
        }
        tail=tail.prev;
        temp.prev=null;
        size--;
            return temp.data;
    }
}
