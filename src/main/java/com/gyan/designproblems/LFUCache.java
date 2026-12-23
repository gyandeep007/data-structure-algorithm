package com.gyan.designproblems;

import java.util.HashMap;
import java.util.Map;

public class LFUCache {

    public final int capacity;
    int minFrequency;
    Map<Integer,Node> keyToNode;
    Map<Integer,DoublyLinkedList> freqToList;

    public LFUCache(int capacity){
        this.capacity = capacity;
        this.minFrequency = 0;
        keyToNode = new HashMap<>();
        freqToList = new HashMap<>();
    }

    public int get(int key){
        if(!keyToNode.containsKey(key)){
            return -1;
        }
        Node node = keyToNode.get(key);
        updateFrequency(node);
        return node.value;


    }

    public void put(int key,int value){
        if(capacity<=0)
            return;
        if(keyToNode.containsKey(key)){
           Node node = keyToNode.get(key);
            node.value=value;
            updateFrequency(node);
        }else {
            if(keyToNode.size()>=capacity){
                removeLFU();
            }
            Node newNode = new Node(key,value);
            keyToNode.put(key,newNode);
            minFrequency = 1;
            freqToList.computeIfAbsent(1,k->new DoublyLinkedList()).addNode(newNode);
        }
    }

    public void updateFrequency(Node node){
       int freq = node.frequency;
       freqToList.get(freq).removeNode(node);

       if(freqToList.get(freq).size == 0 && freq == minFrequency){
           minFrequency++;
       }

       node.frequency++;
       freqToList.computeIfAbsent(node.frequency, k->new DoublyLinkedList()).addNode(node);

    }

    public void removeLFU(){
        DoublyLinkedList list = freqToList.get(minFrequency);
       Node lastNode = list.removeLast();
       keyToNode.remove(lastNode.key);
    }

    public static class Node{
        int key;
        int value;
        int frequency;
        Node prev,next;

        public Node(int key,int value){
            this.key=key;
            this.value = value;
            this.frequency=1;

        }

    }

    public static class DoublyLinkedList{

        Node head;
        Node tail;
        int size;

        public DoublyLinkedList(){
            this.head=new Node(-1,-1);
            this.tail =new Node(-1,-1);
            this.size=0;
            head.next = tail;
            tail.prev = head;

        }

        public void addNode(Node node){
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
            size++;
        }
        public void removeNode(Node node){
            Node prev = node.prev;
            Node next = node.next;
            prev.next=next;
            next.prev = prev;
            size--;
        }

        public Node removeLast(){
            if(size>0){
                Node node = tail.prev;
                removeNode(node);
                return node;

            }
            return null;
        }

    }
}
