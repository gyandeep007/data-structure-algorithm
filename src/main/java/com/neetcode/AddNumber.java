package com.neetcode;

public class AddNumber {


    public static Node solve(Node ll1,Node ll2){
        Node dummy = new Node(0);
        Node current = dummy;
        int carry=0;
        while (ll1!=null||ll2!=null||carry!=0){
            int val1 = ll1 != null?ll1.data:0;
            int val2 = ll2 != null?ll2.data:0;
            int sumOfVal = val1+val2+carry;
            int newVal = sumOfVal%10;
            Node newNode = new Node(newVal);
            current.next = newNode;
            current=newNode;
            carry = sumOfVal/10;

            ll1 = ll1!=null?ll1.next:null;
            ll2 = ll2!=null?ll2.next:null;
        }
        return dummy.next;
    }

   public static class Node{
       int data;
       Node next;


       public Node(int data){
           this.data=data;
       }
   }
}
