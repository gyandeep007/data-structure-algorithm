package com.gyan.datastructure.linkedlist.v1.singlelinkedlist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Problem {
    //insertion in sorted LinkedList
    public static Node solve1(Node head,int key){
        Node node =new Node(key);
        if(head == null){
            return node;
        }
        if(head.getData() > key){
            node.setNext(head);
            head = node;
            return head;
        }
        Node current = head;
        Node prev = null;
        while (current != null && current.getData() < key){
            prev = current;
            current = current.getNext();
        }
        node.setNext(prev.getNext());
        prev.setNext(node);
        return head;
    }

    public static Node solve1V1(Node head,int key){
        Node newNode = new Node(key);
        Node current = head;
        Node prev = null;
        while (current != null && current.getData()<key){
            prev = current;
            current = current.getNext();
        }
        if(prev == null){
            newNode.setNext(head);
            head = newNode;
        }else {
            newNode.setNext(current);
            prev.setNext(newNode);
        }
        return head;
    }

    //middle of linkedlist
    public static Node solve2V1(Node head){
        if(head == null)
            return null;
        Node current = head;
        int i =1;
        while (current.getNext() != null){
            i++;
            current = current.getNext();
        }
        int mid  = (i/2)+1;
        int j=1;
        current = head;
        while (j<mid){
            current = current.getNext();
            j++;
        }
        return current;
    }

    public static Node solve2V2(Node head){
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.getNext() != null){
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    //find nth node from end of linkedlist
    public static Node solve3(Node head,int n){
        if(head == null)
            return null;

        Node current = head;
        int i=1;
        while (current.getNext() != null){
            i++;
            current=current.getNext();
        }
        int pos = i-n+1;
        if(pos == 0)
            return null;
         i=1;
         current = head;
        while (i<pos) {
            current = current.getNext();
            i++;
        }

        return current;
    }

    public static Node solve3V1(Node head,int n){
        Node first = head;
        Node second =head;
        int i=1;
        while (i<n){
            first=first.getNext();
            i++;
        }
        while (first!=null){
            second=second.getNext();
            first=first.getNext();
        }
        return second;
    }

    //reverse linked list
    public static Node solve4(Node head){
        if(head == null || head.getNext() == null)
            return head;
        Node current = head;
        Node prev=null;
        while (current != null){
            Node next = current.getNext();
            current.setNext(prev);
            prev = current;
            current=next;
        }
        return prev;

    }

    public static Node solve4V1(Node head){
        if(head == null || head.getNext() == null)
            return head;

        Node current = head;
        Node reverseHead = solve4V1(head.getNext());
        Node temp = reverseHead;
        while (temp.getNext()!= null)
            temp=temp.getNext();
        temp.setNext(current);
        return reverseHead;
    }

    //remove duplicates from sorted linked list
    public static Node solve5(Node head){
        Node main =head;
        Node ref = head.getNext();
        while (main != null && ref != null){
            if(main.getData() == ref.getData()){
                main.setNext(ref.getNext());
                ref = ref.getNext();
            }else{
                ref=ref.getNext();
                main = main.getNext();
            }
        }
        return head;
    }

    //reverse given linked list in a size of k
    public static Node solve6(Node head,int k){
        Node current = head;
        Node prev=null;
        Node next=null;
        int i=0;
        while (current != null && i<k ){
            next =current.getNext();
            current.setNext(prev);
            prev =current;
            current=next;
            i++;
        }
        if(next != null){
            Node restHead = solve6(next,k);
            head.setNext(restHead);
        }
        return prev;
    }

    //segragate even odd element from given linked list
    public static Node solve7(Node head){
        Node oddStart = null;
        Node oddEnd = null;
        Node evenStart = null;
        Node evenEnd = null;
        Node current = head;
        while (current != null){
            int data = current.getData();

            if(data % 2 == 0){
                if(evenStart == null){
                    evenStart = current;
                    evenEnd=current;
                }else{
                    evenEnd.setNext(current);
                    evenEnd=current;
                }
            }else{
                if(oddStart == null){
                    oddStart = current;
                    oddEnd=current;
                }else{
                    oddEnd.setNext(current);
                    oddEnd=current;
                }
            }
            current=current.getNext();
        }
        if(evenStart == null || oddStart == null)
            return head;

        evenEnd.setNext(oddStart);
        oddEnd.setNext(null);
        return evenStart;
    }
    //intersection of two linked list
    public static Node solve8(Node head1,Node head2){
        int n=0;
        int m=0;
        Node current1 = head1;
        Node current2 = head2;
        while (current1 != null){
            n++;
            current1=current1.getNext();
        }
        while (current2 != null){
            m++;
            current2=current2.getNext();
        }

        int d = Math.abs(n-m);
        Node biggerList = n>m?head1:head2;
        int i=1;
        while (i<=d){
            biggerList=biggerList.getNext();
            i++;
        }

        Node smallerList = n<m?head1:head2;
        while (smallerList != null && biggerList != null){
            if(smallerList == biggerList)
                return smallerList;
            smallerList=smallerList.getNext();
            biggerList=biggerList.getNext();
        }
        return null;
    }

    //remove nth node from end of list
    public static Node solve9(Node head,int n){
        Node main = head;
        int i=1;
        while (i<=n ){
            if(main == null){
                return  head;
            }
            main = main.getNext();

            i++;
        }


        Node ref = head;
        Node prev = null;
        while (main!=null){
            main = main.getNext();
            prev = ref;
            ref = ref.getNext();
        }
        if(prev == null){
            return ref.getNext();
        }else{
            prev.setNext(ref.getNext());
        }
        return head;
    }

    //swap adjacent node of linkedlist
    public static Node swap(Node head){
        if(head == null || head.getNext() == null)
            return head;

        Node first = head;
        Node second = head.getNext();
        Node temp = second.getNext();
        second.setNext(first);
        first.setNext(swap(temp));
        return second;
    }

    //add number
    public static Node add(Node head1,Node head2){
        Node first = head1;
        Node second = head2;
        Node current=null,head=null;
        int carry=0;
        while (first!=null &&  second != null){
            int firstValue = first.getData();
            int secondValue = second.getData();
            int nextNumber = firstValue+secondValue+carry;
            carry = nextNumber/10;
            int remainder = nextNumber%10;
            Node node = new Node(remainder);

            if(head == null) {
                head =current= node;


            }else {
                current.setNext(node);
                current = node;
            }
            first=first.getNext();
            second=second.getNext();
        }
        while (first != null){
            int nextNumber = first.getData()+carry;
            carry = nextNumber/10;
            int remainder = nextNumber%10;
            Node node = new Node(remainder);
            current.setNext(node);
            current = node;
            first=first.getNext();

        }
        while (second != null){
            int nextNumber = second.getData()+carry;
            carry = nextNumber/10;
            int remainder = nextNumber%10;
            Node node = new Node(remainder);
            current.setNext(node);
            current = node;
           second=second.getNext();
        }
        return head;
    }

    //copy with random pointer
    public static Node copyWithRandomPointer(Node head){
        if(head == null)
            return null;
        Node result = null,resultList = null;
        Node current = head;
        Map<Node,Node> map = new HashMap<>();
        while (current!=null){
            Node newNode = new Node(current.getData());
            newNode.setRandom(current.getRandom());
            if(result == null)
                result = newNode;
            else
                resultList.setNext(newNode);
            resultList = newNode;

            map.put(current,newNode);
            current=current.getNext();

        }
        current = result;
        while (current!=null){
            Node random = map.get(current.getRandom());
            if(random != null){
                current.setRandom(random);
            }
            current=current.getNext();
        }
        return result;
    }



}
