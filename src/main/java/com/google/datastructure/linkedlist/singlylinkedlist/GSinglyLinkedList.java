package com.google.datastructure.linkedlist.singlylinkedlist;

import java.util.NoSuchElementException;

public class GSinglyLinkedList {

    private Node first;
    private Node last;

    public void add(int key){
        addLast(key);
    }

    public void addFirst(int key){
        Node node = new Node(key);
        if(isEmpty()){
            first=last=null;
        }else
            node.setNext(first);
        first=node;
    }
    public void addLast(int key){
        Node node = new Node(key);
        if(isEmpty()){
            first=last=node;
        }else
            last.setNext(node);
        last=node;
    }

    public int deleteFirst(){
        if(isEmpty())
            throw new RuntimeException("list is empty");
        else if(first == last){
            int temp = first.getData();
            first = last=null;
            return temp;
        }else {
            int temp = first.getData();
            first = first.getNext();
            return temp;
        }
    }
    public void deleteLast(){
        if(isEmpty())
            throw new NoSuchElementException();
        if(first == last){
            first=last=null;
            return;
        }

        Node previous = getPreviousNode(last);
        previous.setNext(null);
        last=previous;
    }

    private Node getPreviousNode(Node last) {
        Node current = first;
        while (current.getNext() != last)
            current=current.getNext();

        return current;
    }

    public int indexOf(int key){
        int index=0;
        Node current = first;
        while (current!=null){
            if(current.getData() == key)
                return index;
            current=current.getNext();
            index++;
        }
        return -1;
    }

    public Node getHead(){
        return first;

    }



    public boolean isEmpty(){
        return first==null;
    }

    public void print(){
        Node current = first;
        System.out.println();
        while (current != null) {
            System.out.print(current.getData() + "\t");
         current=current.getNext();
        }
    }
}
