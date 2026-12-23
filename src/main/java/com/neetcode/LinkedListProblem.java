package com.neetcode;

public class LinkedListProblem {

    public static Node rearrange(Node node,int k){
        Node smallerHead=null;
        Node smallerCurrent=null;
        Node equalHead=null;
        Node equalCurrent=null;
        Node greaterHead=null;
        Node greaterCurrent=null;


        Node current=node;
        while (current!=null){
            if(current.data < k){
                if(smallerHead == null){
                    smallerHead = smallerCurrent = current;
                }else{
                    smallerCurrent.next = current;
                    smallerCurrent = current;
                }
            }else if(current.data == k){
                if(equalHead == null){
                    equalHead = equalCurrent = current;
                }else{
                    equalCurrent.next = current;
                    equalCurrent = current;
                }
            }else{
                if(greaterHead == null){
                    greaterHead = greaterCurrent = current;
                }else{
                    greaterCurrent.next = current;
                    greaterCurrent = current;
                }
            }
            Node prev = current;
            current = current.next;
            prev.next = null;
        }
        smallerCurrent.next = equalHead;
        equalCurrent.next = greaterHead;
        return smallerHead;
    }


    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }
}
