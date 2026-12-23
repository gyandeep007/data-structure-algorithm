package com.gyan.datastructure.linkedlist.v1.singlelinkedlist;

public class LinkedList {
    private Node head;
    private int count;

    public LinkedList(){}

    public LinkedList(int key){
        head =new Node(key);
        count=1;

    }

    //time complexity O(1)
    public void addFirst(int key){
        Node node = new Node(key);
        node.setNext(head);
        head=node;
        count++;
    }

    //time complexity O(n)
    public void addLast(int key){
        Node newNode = new Node(key);
        if(head == null){
            head = newNode;
            count++;
            return;
        }

        Node current = head;
        while (current.getNext() != null){
            current=current.getNext();
        }
        current.setNext(newNode);
        count++;
    }
    public boolean deleteFirst(){
        if(head == null)
            return false;
        head = head.getNext();
        count--;
        return true;
    }

    public void deleteLast(){
        if(head == null || head.getNext() == null){
            head = null;
            count = 0;
            return;
        }

        Node current = head;
        Node prev = null;
        while (current.getNext() != null){
            prev  = current;
            current =current.getNext();

        }
        prev.setNext(null);
        count--;
    }

    public void deleteLastV1(){
        if(head == null || head.getNext() == null){
            head = null;
            count = 0;
            return;
        }
        int i = 1;
        Node current = head;
        while (i<count-1){
            current = current.getNext();
            i++;
        }
      //  System.out.println("pointer at "+current.getData());
        current.setNext(null);
        count--;
    }
    public void deleteLastV2(){
        if(head == null || head.getNext() == null){
            head = null;
            count = 0;
            return;
        }
        int i = 0;
        Node current = head;
        while (i<count-2){
            current = current.getNext();
            i++;
        }
        //  System.out.println("pointer at "+current.getData());
        current.setNext(null);
        count--;
    }

    public void deleteLastV3(){
        if(head == null || head.getNext() == null){
            head = null;
            count = 0;
            return;
        }

        Node current = head;
        for (int i = 0; i <count-2 ; i++) {
            current = current.getNext();
        }
        current.setNext(null);
        count--;
    }
    // 0 based indexing
    public void add(int pos,int key){
        validPosition(pos);
        int i=0;
        Node newNode = new Node(key);
        Node current = head;
        Node prev =null;
        while (i<pos){
            prev = current;
          current=current.getNext();
          i++;
        }
        if(prev == null) {
            newNode.setNext(head);
            head = newNode;
        }else
        {
            newNode.setNext(current);
            prev.setNext(newNode);
        }
        count++;

    }

    public void validPosition(int pos){
        if(!isValidPosition(pos))
            throw new ArrayIndexOutOfBoundsException("pos : "+pos+" size :"+count);
    }

    public boolean isValidPosition(int pos){
        return pos >= 0 && pos <= count;
    }

    public int remove(int index){
        checkElementIndex(index);
        int i=0;
        Node current = head;
        Node prev = null;
        while (i<index){
            prev = current;
            current = current.getNext();
            i++;
        }
        int temp = current.getData();
        if(prev == null){
            head = head.getNext();
        }else{
            prev.setNext(current.getNext());
        }
        count--;
        return temp;
    }

    private void checkElementIndex(int index) {
        if(!isElementIndex(index))
            throw new ArrayIndexOutOfBoundsException("index : "+index+" size : "+count);
    }

    private boolean isElementIndex(int index) {
        return index >=0 && index < count;
    }

    public boolean searchV1(int key){
        Node current = head;
        while (current != null && current.getData() != key){
            current=current.getNext();
        }

        return current == null ? false:true;
    }

    public boolean searchV2(Node current,int key){
        if(current == null)
            return false;
        if(current.getData() == key)
            return true;

        return searchV2(current.getNext(),key);

    }
    public int size(){
        return count;
    }

    public void printList(){
        Node current = head;
        while (current != null){
            System.out.print(current.getData());
            if(current.getNext()!= null){
                System.out.print("-->");
            }
            current=current.getNext();
        }
        System.out.println();
    }

    public void printListV1(){
        Node current = head;
        for (int j = 1; j <=count ; j++) {
            System.out.print(current.getData());
            if(j!=count){
                System.out.print("-->");
            }
            current=current.getNext();
        }

        System.out.println();
    }



    public void printListV2(){
        Node current = head;

        int i=0;
        while (i<count-1) {
            System.out.print(current.getData());
            if(i<count-1){
                System.out.print("-->");
            }
            i++;
            current=current.getNext();
        }
      //  System.out.println(current.getData());
        System.out.println();
    }
    public void printListV3(){
        Node current = head;

        int i=1;
        while (i<=count) {
            System.out.print(current.getData());
            if(i<count){
                System.out.print("-->");
            }
            i++;
            current=current.getNext();
        }
        System.out.println();
    }

    public static void printListV1(Node head){
        Node current = head;
           while (current != null){
            System.out.print(current.getData());
            if(current.getNext() != null){
                System.out.print("-->");
            }
               current=current.getNext();
            }
        System.out.println();
        }



}
