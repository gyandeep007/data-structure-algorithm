package com.gyan.datastructure.linkedlist;

import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

public class DoublyLinkedList {
    Node head;
    Node tail;
    int length=0;

    public DoublyLinkedList() {
        head =null;
        tail = null;
        length =0;
    }
    public DoublyLinkedList(int data) {
        Node node = new Node(data);
        head =node;
        tail = node;
        length =1;
    }
    // printing doubly linked list
    public void displayForward(){
        if(head == null){
            return;
        }
        Node current = head;
        while (current != null){
            System.out.print(current.data+"->");
            current = current.next;

        }
        System.out.print("null");
    }
    //printing doubly linked list in backward direction
    public void displayBackward(){
        if(tail == null){
            return;
        }
        Node current = tail;
        while (current != null){
            System.out.print(current.data+"->");
            current = current.prev;

        }
        System.out.print("null");
    }
    //Inserting a node at the beginning of list
    public void insertAtBegin(int data){
        Node node = new Node(data);
        if(isEmpty()){
            tail = node;
        }else {
            head.prev = node;
        }
          node.next = head;
        head = node;
        length++;
    }

    public void insertAtEnd(int data){
        Node node = new Node(data);
        if(isEmpty()){
            head = node;
        }else{
          tail.next = node;

        }

        node.prev = tail;
        tail = node;
    }

    public int deleteFromBegin(){
        if(isEmpty()) {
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
            length--;
            return temp.data;

    }
    public int deleteFromEnd(){
        if(isEmpty()) {
            throw new NoSuchElementException();
        }
        Node temp = tail;
        if(head == tail){
            head = null;
        }else{
            tail.prev.next =null;
        }
        tail = tail.prev;
        temp.prev = null;
        length--;
        return temp.data;

    }

    public boolean isEmpty(){
        return length == 0;
    }

    public int length(){
        return  length;
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtBegin(65);
        list.insertAtBegin(15);
        list.insertAtBegin(10);
        list.insertAtBegin(1);
        list.insertAtBegin(5);
        list.insertAtEnd(100);
        System.out.println("Printing in forward directions");
        list.displayForward();
      //  System.out.println("Printing in backward directions");
      //  list.displayBackward();
        list.deleteFromBegin();
        list.deleteFromEnd();
        System.out.println();
        System.out.println("Printing in forward directions");
        list.displayForward();
        List<String> list1 = new LinkedList<>();

    }

    static class Node{
        int data;
        Node prev;
        Node next;

        public Node(int data){
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }


}
