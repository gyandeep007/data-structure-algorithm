package com.google.datastructure.linkedlist.singlylinkedlist;

import java.util.Stack;

public class Problem {

    //reverse a linked list
    public static Node reverse(Node head){
        Stack<Node> stack = new Stack<>();
        Node current = head;
        while (current!=null){
            stack.push(current);
            current = current.getNext();
        }

        Node newHead = stack.peek();
         current = stack.pop();
         while (!stack.isEmpty()){
             Node temp = stack.pop();
             current.setNext(temp);
             current=temp;
         }
         current.setNext(null);
         return newHead;

    }
    public static Node reverseV1(Node head){
        Node current = head;
        Node prev=null;
        while (current != null){
            Node next = current.getNext();
            current.setNext(prev);
            prev = current;
            current =next;
        }
        return prev;
    }
    //   reverse linked list in group of k
    public static Node reverseV2(Node head,int k){
        if(head == null)
            return null;
        Node curr = head;
        Node prev = null;
        Node next=null;
        int i=0;
        while (curr != null && i<k ){
             next = curr.getNext();
            curr.setNext(prev);
            prev=curr;
            curr =next;
            i++;
        }
        head.setNext(reverseV2(next,k));
        return prev;

    }

    //kth node from end
    public static int solve1(Node head,int k){

        Node fast = head;
        int i=1;
        while (fast!=null && i<=k) {
            fast = fast.getNext();
            i++;
        }
        Node slow = head;
        while (fast!=null){
            slow=slow.getNext();
            fast=fast.getNext();
        }
        return slow.getData();
    }
}
