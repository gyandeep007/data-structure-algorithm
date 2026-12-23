package com.gyan.datastructure.linkedlist;

import javax.naming.OperationNotSupportedException;

public class SingleLinkedList {
       // Single linked contains one attribute which points the first element of linked list
       Node head;
       int count=0;// represents number of element in the list
       //when this constructor is called , object of single linked list will be created with no element in the list
       public SingleLinkedList(){
           head = null;
       }
      // object of single linked list is created with one element and head will point to this node
      public SingleLinkedList(int data){
        head = new Node(data);
        count++;
      }
      //Operations
           //Insert
             //a. Insert at begin - Complexity O(1)
             public void insertAtBegin(int data){
              Node node = new Node(data);
              node.next = head;
              head = node;
              count++;
             }
             //b. Insert at Last - Complexity(n)
            // n length of list
             public void insertAtlast(int data){
              Node node = new Node(data);
              if(head == null){
                  head = node;
                  count++;
                  return;
              }
               Node temp = head;
               while (temp.next != null){
                   temp = temp.next;
               }
               temp.next = node;
               count++;
             }
             //c. Insert at given position  complexity - O(pos)
             public void insertAtPosition(int data,int pos){
              if(pos <= 0 || count < pos-1 ){
                  throw new IllegalArgumentException("Invalid position "+pos);
              }
                 Node node = new Node(data);
              if(pos == 1){
                  node.next = head;
                  head = node;

              }else{
                  Node temp = head;
                  int i=1;
                  while (i < pos-1){
                      temp = temp.next;
                      i++;
                  }
                  node.next = temp.next;
                  temp.next = node;
              }
              count++;
             }
           //Delete operation
             //a. delete from beginning of the list
             public  void deleteAtBegin() throws OperationNotSupportedException{
                if(head == null )
                    throw new OperationNotSupportedException("List is empty");
                Node temp = head;
                temp.next = null;
                temp = null;
                head = head.next;
                count--;
             }
             //b. First way - delete from at the end of list Complexity(O(n))
             public void deleteAtEnd() throws OperationNotSupportedException{
               if (head == null)
                   throw new OperationNotSupportedException("List is empty");

               Node current = head;
               Node previous = null;
               while (current.next != null){
                   previous = current;
                   current = current.next;
               }
               if(previous ==null){
                   head=null;
               }else {
                   previous.next = null;
               }
               count--;
             }
             //b. Second way - delete from at the end of list Complexity(O(n))
             public void deleteAtEndV2() throws OperationNotSupportedException{
              if (head == null){
                  throw  new OperationNotSupportedException("List is Empty");
              }
               Node current = head;
                int i =1;
               while (i < count){
                   current = current.next;
                   i++;
               }
               current.next =null;
               count--;
             }

            //c. delete element at given pos
            public void delete(int pos){
               if(pos <=0 || pos > count)
                    throw new IllegalArgumentException("Given position is not valid "+pos);

               if(head == null)
                   throw new IllegalArgumentException("List is Empty");

               if(pos == 1){
                   head = head.next;
                   count--;
               }else {
                   Node current = head;
                   int i = 1;
                   while (i<pos-1){
                       current = current.next;
                       i++;
                   }
                   current.next = current.next.next;
                   count--;
               }
            }
            // searching an elment in the list
            public boolean search(int key){
             if(head == null){
                 return false;
             }
             Node current = head;
             while (current!= null && current.data != key){
                 current = current.next;
             }
             return current!=null?true:false;
            }
            // reverse a single linked list
            public void reverseV1(){
               if(head == null){
                   return;
               }
               int i =1;
               Node last = head;
               while (last.next != null){
                   last = last.next;
               }
                System.out.println("last node "+last.data);
               while (i<count){
                   Node start = head;
                   head = head.next;
                   start.next = last.next;
                   last.next = start;
                   i++;
               }
            }
            public void reverseV2(){
             Node prev= null;
             Node current= head;
             Node next = null;
             while (current != null){
                 next = current.next;
                 current.next = prev;
                 prev = current;
                 current = next;
             }
             head = prev;
            }

            public int middleElement() throws EmptyException{
              if(head == null){
                  throw new EmptyException("List is empty");
              }

              Node slow=head;
              Node fast = head;
              while (fast != null && fast.next != null){
                  slow = slow.next;
                  fast = fast.next.next;
              }
              return slow.data;
            }
            public int getFromLast(int n){
             int length =0;
             Node current = head;
             while (current != null){
                 length++;
                 current = current.next;
             }
             if(n> length){
                 throw new IllegalArgumentException("Invalid arguement");
             }
             int start = length-n+1;
             int i=1;
             current = head;
             while (i < start ){
                 current = current.next;
                 i++;
             }
             return current.data;
            }
            public int getFromLastV2(int n) {
              Node mainPtr = head;
              Node refPtr = head;
              int i=1;
              while (i < n ){
                  mainPtr = mainPtr.next;
                  i++;
              }
              while (mainPtr.next != null){
                  refPtr = refPtr.next;
                  mainPtr = mainPtr.next;
              }
              return refPtr.data;
            }

            public int getNodeAtPosition(int pos){
             return 0;
            }
            public int getNthNode(int n){
                Node current = head;
                int count=1;
                while (count < n){
                    current = current.next;
                    count++;
                }
                return current.data;
            }

            //remove duplicate from sorted list
            public void removeDuplicate(){
             Node current = head;
             while (current != null && current.next != null) {
                if(current.data == current.next.data){
                    current.next = current.next.next;
                }else {
                    current = current.next;
                }
             }
            }

            public void removeDuplicateV2(){
              Node main = head;
              Node ref = head.next;

              while (main != null && ref != null){
                if(main.data == ref.data){
                    main.next = ref.next;
                    ref = ref.next;
                }else {
                    ref=ref.next;
                    main=main.next;
                }

              }
            }

            // insert a new node in sorted list
           public void insertIntoSorted(int data){
           Node newnode = new Node(data);
           if(head == null || newnode.data < head.data){
               newnode.next = head;
               head = newnode;
               return;
           }
           Node prev = null;
           Node current = head;
           while (current != null && current.data < newnode.data ){
               prev = current;
               current = current.next;
           }
           newnode.next = current;
           prev.next = newnode;

           }
           public boolean deleteKey(int key){
            if(head == null ){
               return true;
            }
            if(head.data == key){
                head = head.next;
                return true;
            }
            Node prev = head;
            Node current = head.next;
            while (current != null && current.data != key){
                prev = current;
                current = current.next;
            }
            if (current != null){
                prev.next = current.next;
                return true;
            }
            return false;
           }

        // traversing list
    public String printList(){
        StringBuilder sb = new StringBuilder();
        if(head == null){
            return sb.append("list is empty").toString();
        }
        Node temp = head;
        while (temp != null){
            sb.append(temp.data);
            temp = temp.next;
            if(temp != null){
                sb.append(",");
            }
        }
        return sb.toString();
    }
    @Override
    public String toString() {
        return "SingleLinkedList{" +
               printList()
                +'}';
    }

    public static Node sort(Node list1,Node list2){
           Node temp1 = list1;
           Node temp2 = list2;
           Node sortedList = null,temp3=null;
           Node newNode = null;
           while (temp1 != null && temp2 != null) {
               if (temp1.data <= temp2.data) {
                   newNode = new Node(temp1.data);
                   temp1 = temp1.next;
               }else{
                   newNode = new Node(temp2.data);
                   temp2 = temp2.next;
               }
               if(sortedList == null){
                   sortedList = temp3 = newNode;
               }else {
                   temp3.next=newNode;
                   temp3=temp3.next;
               }
           }
           while (temp1 != null){
               newNode = new Node(temp1.data);
               temp3.next = newNode;
               temp1=temp1.next;
               temp3=temp3.next;
           }
           while (temp2 != null){
            newNode = new Node(temp2.data);
            temp3.next = newNode;
            temp2=temp2.next;
            temp3=temp3.next;
           }
        return sortedList;

    }

    public static void print(Node head){
           Node temp = head;
           while (temp != null){
               System.out.print(temp.data);
               temp=temp.next;
               if(temp != null){
                   System.out.print("-->");
               }

           }
    }


    public static void main(String[] args) throws InterruptedException {

        SingleLinkedList list2 = new SingleLinkedList();
      //  list2.insertAtlast(1);
        list2.insertAtlast(1);
        list2.insertAtlast(2);
        list2.insertAtlast(3);
        list2.insertAtlast(3);
        list2.insertAtlast(4);
        list2.insertAtlast(5);
        list2.insertAtlast(5);
        list2.insertAtlast(5);
        System.out.println(list2.printList());
        list2.removeDuplicateV2();
        System.out.println(list2.printList());
    }

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            next = null;
        }
    }
}
