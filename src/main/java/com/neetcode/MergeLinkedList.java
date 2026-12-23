package com.neetcode;

public class MergeLinkedList {

    public static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static Node solve(Node root1,Node root2){
        Node dummy = new Node(0);
        Node current = dummy;
        Node current1 = root1;
        Node current2 = root2;
        while (current1 != null && current2 != null){
            if(current1.data<=current2.data){
                current.next=current1;
                current = current1;
                current1 = current1.next;
            }else{
                current.next=current2;
                current = current2;
                current2=current2.next;
            }
        }
        if(current1!=null){
            current.next=current1;
        }
        if(current2!=null){
            current.next=current2;
        }
        return dummy.next;
    }
}
