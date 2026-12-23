package com.leetcode;

import java.util.HashMap;
import java.util.Map;

public class problem2 {
    static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode first = l1;
        ListNode second = l2;
        ListNode result=null;
        ListNode current = null;
        Map<Character,Integer> map = new HashMap<>();

        int carry=0;
        while(first!=null && second!=null){
            int num = first.val+second.val+carry;
            if(num>9){
                num=num%10;
                carry=num/10;
            }
            ListNode node = new ListNode(num);
            if(result==null){
                result=current=node;
            }else{
                current.next=node;
                current=node;
            }
            first=first.next;
            second=second.next;
        }
        while(first!=null){
            int num = first.val+carry;
            if(num>9){
                num=num%10;
                carry=num/10;
            }
            ListNode node = new ListNode(num);
            if(result==null){
                result=current=node;
            }else{
                current.next=node;
                current=node;
            }
            first=first.next;
        }
        while(second!=null){
            int num = second.val+carry;
            if(num>9){
                num=num%10;
                carry=num/10;
            }
            ListNode node = new ListNode(num);
            if(result==null){
                result=current=node;
            }else{
                current.next=node;
                current=node;
            }
            second=second.next;
        }
        if(carry>0){
            ListNode node = new ListNode(carry);
            current.next=node;
        }
        return result;

    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
               l1.next =new ListNode(4);
                  l1.next.next=new ListNode(3);
        ListNode l2 = new ListNode(5);
                l2.next=new ListNode(6);
                        l2.next.next=new ListNode(4);
        addTwoNumbers(l1,l2);
    }
}
