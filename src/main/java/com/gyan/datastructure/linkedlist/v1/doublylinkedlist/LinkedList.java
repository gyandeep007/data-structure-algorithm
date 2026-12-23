package com.gyan.datastructure.linkedlist.v1.doublylinkedlist;

import java.util.NoSuchElementException;

public class LinkedList {
    private Node head;
    private Node tail;
    private int size=0;

    public LinkedList(){}
    public LinkedList(int key){
        head=tail=new Node(key);
        size=1;
    }

    public void addFirst(int key){
        Node node = new Node(key);
        if(tail == null){
            tail = node;
        }else{
            head.prev = node;
        }
        node.next=head;
        head = node;
        size++;
    }

    public void addLast(int key){
        Node node = new Node(key);
        if(head == null){
            head = node;
        }else{
            tail.next = node;
        }
        node.prev = tail;
        tail=node;
        size++;
    }

    public int deleteFirst(){
        if(head == null){
            throw new NoSuchElementException();
        }
        Node temp = head;
        if(head == tail){
            head = tail = null;
        }else {
            head.next.prev = null;
        }
        head = head.next;
        size--;
        return temp.data;
    }

    public int deleteLast(){
        if(head == null){
            throw new NoSuchElementException();
        }
        Node temp = tail;
        if(head == tail){
            head = tail = null;
        }else {
            tail.prev.next = null;
        }
        tail = tail.prev;
        size--;
        return temp.data;
    }

    public void print(){
        Node current = head;
        while (current != null){
            System.out.print(current.data);
            if(current.next != null){
                System.out.print("-->");
            }
            current=current.next;
        }
    }

}
