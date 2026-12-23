package com.gyan.datastructure.linkedlist;

import java.util.NoSuchElementException;

public class CircularLinkedList {
    Node last;
    int length;

    public CircularLinkedList() {
        last = null;
        length = 0;
    }

    public CircularLinkedList(int data) {
        last = new Node(data);
        length = 1;
    }

    public int length(){
        return length;
    }

    public boolean isEmpty(){
        return length == 0;
    }
    public void createCircularList(){
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = one;

        last = four;
    }
    public void insertAtEnd(int data){
        Node newNode= new Node(data);
        if (last == null)
            last = newNode;
        else{
            newNode.next = last.next;
            last.next = newNode;
            last = newNode;
        }
       length++;
    }

    public void insertAtBegin(int data){
        Node node = new Node(data);
        if(last == null){
            last = node;
        }else{
            node.next = last.next;
            last.next = node;
        }
        length++;
    }

    public int deleteFromBegin(){
        if (isEmpty()){
            throw new NoSuchElementException();
        }
        Node current = last.next;
        if(current == null)
            last = null;
        else if(current.next == last){
            current.next = null;
            last.next = null;
        }else{
            last.next = current.next;
            current.next =null;
        }
        length--;
            return current.data;
    }



    public void display(){
        if(last == null){
            return;
        }
        Node current = last.next;
        while (current != last ){
            System.out.print(current.data+ "->");
            current = current.next;
        }
        System.out.print(current.data);
    }


    public static void solve1(int n){

        int i=n/2+1,j=n/2+1,sum=0;
        System.out.println(n);
        while (j >= 1){
            sum = sum+j;

            if(sum<n){
                j--;
                continue;
            }else if(sum == n){
              printSubarray(j,i);
              j--;
              sum = sum-i;
              i--;
            }else if(sum> n){
                while (sum>n){
                    sum = sum-i;
                    i--;
                }
                if(sum == n){
                    printSubarray(j,i);
                }
                j--;
            }
        }

    }

    public static void printSubarray(int j,int i){
        for (int k = j; k <=i ; k++) {
            System.out.print(k);
            if(k!=i){
                System.out.print("+");
            }
        }
        System.out.println();

    }

    public static void main(String[] args) {
//        CircularLinkedList list = new CircularLinkedList();
//        list.createCircularList();
//        list.display();
//        System.out.println();
//        list.insertAtEnd(5);
//        list.display();
//        System.out.println();
//        list.insertAtBegin(0);
//        list.display();
       long t= System.currentTimeMillis();
      //  solve1(933320757);
        solve1(1000);
     //   solve1(9);
       long t1=         System.currentTimeMillis();
        System.out.println((t1-t)+" miliseconds");
    }


    static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }
}
