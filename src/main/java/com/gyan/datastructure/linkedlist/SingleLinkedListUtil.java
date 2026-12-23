package com.gyan.datastructure.linkedlist;

import java.util.HashSet;
import java.util.Set;

public class SingleLinkedListUtil {

    public static int lengthOfList(SingleLinkedList.Node head){
        if(head == null){
            return 0;
        }
        int count = 0;
        SingleLinkedList.Node temp = head;
        while (temp != null){
            temp = temp.next;
            count++;
        }
        return count;
    }

    public static int lengthOfListRec(SingleLinkedList.Node head){
        if(head == null)
            return 0;

        return 1+lengthOfListRec(head.next);
    }

    public static SingleLinkedList.Node deleteRecursive(SingleLinkedList.Node root, int pos){
        if(root == null)
            throw new IllegalArgumentException("list is empty");
        if (pos == 1){
            root = root.next;
            return root;
        }
        if(pos == 2){
            root.next = root.next.next;
            return root;
        }

        return  deleteRecursive(root.next,pos-1);
    }
    //program to detect loop in singly Linked list
     public static boolean detectLoopV1(Node head){
        Node slow = head;
        Node fast = head;
        while (fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
     }
    public static boolean detectLoopV2(Node head){
        Set<Node> list = new HashSet<>();
        Node current = head;
        while (current != null){
            if(list.contains(current)){
                return true;
            }
            list.add(current);
            current =current.next;
        }
        return false;
    }

    public static Node getLoopingPointV1(Node head){
        Set<Node> list = new HashSet<>();
        Node current  = head;
        Node previous =null;
         if(!detectLoopV1(head)){
             return null;
         }

            while (current != null){
                 if(list.contains(current))
                     return current;
                 else {
                     list.add(current);
                     current= current.next;
                 }
             }
        return null;
    }
    public static Node getLoopingPointV2(Node root){
        Node slow = root;
        Node fast = root;
        while (fast!= null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return getStartNode(slow,root);
            }
        }
        return null;
    }

    private static Node getStartNode(Node root, Node slow) {
        Node temp = root;
        while (temp != slow){
            temp = temp.next;
            slow = slow.next;
        }
        return temp;
    }
    public static boolean removeLooping(Node head){
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null){
            slow =slow.next;
            fast = fast.next.next;
            if (slow == fast){
              removeReference(slow,head);
              return true;
            }
        }
        return false;
    }

    private static void removeReference(Node slow, Node head) {
        while (slow.next != head.next){
            slow = slow.next;
            head = head.next;
        }
        slow.next = null;
    }

    public static void display(Node root){
        Node current = root;
        while (current != null){
            System.out.println(current.data+"->");
        }
        System.out.println("null");
    }

    public static void changeRoot(Node root){
       root.data = 1000;
    }
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(5);
        Node six = new Node(6);
        one.next = two;
        two.next = three;
        three.next =four;
        four.next = five;
        five.next = six;
        six.next =three;
        Node root = one;

        System.out.println("Loop exist = "+detectLoopV2(one));
        System.out.println("Loop removed = "+removeLooping(one));
        System.out.println("Loop exist = "+detectLoopV2(one));

    }




    static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }
}
