package com.gyan.datastructure.hashtable;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class HashTable {
    private HashNode[] bucket;
    // store the number of node in hashtable
    private int size;
    private final double threshold =1.5;
    public HashTable(int capacity) {
        this.bucket = new HashNode[capacity];
        this.size = 0;
    }
    public HashTable() {
      this(16);
    }

    public String put(Integer key, String value) {
        int index = hashcode(key);
        if (bucket[index] == null) {
            bucket[index] = new HashNode(key, value);
            size++;
            if(getLoadFactor()>threshold)
                rehashing();
            return null;
        }

        HashNode head = bucket[index];
        while (head != null && head.getKey() != key) {
            head = head.getNext();
        }

        if (head != null) {
            String oldValue = head.getValue();
            head.setValue(value);
            return oldValue;
        }
        HashNode node = new HashNode(key, value);
        node.setNext(bucket[index]);
        bucket[index] = node;
        size++;
        if(getLoadFactor()>threshold)
            rehashing();
        return null;
    }

    public String get(Integer key) {
        int index = hashcode(key);

        HashNode head = bucket[index];
        while (head != null && head.getKey() != key) {
            head = head.getNext();
        }
        return head == null ? null : head.getValue();
    }

    public int hashcode(Integer key) {
        return Math.abs(key.intValue()) % bucket.length;
    }

    public String remove(Integer key) {
        int index = hashcode(key);

        HashNode head = bucket[index];
        HashNode prev = null;
        while (head != null && (head.getKey().intValue() != key.intValue())) {
            prev = head;
            head = head.getNext();
        }
        if (head == null)
            return null;
        else {
            if (prev == null) {
                bucket[index] = head.getNext();
                head.setNext(null);
                size--;
                return head.getValue();
            } else {
                prev.setNext(head.getNext());
                head.setNext(null);
                size--;
                return head.getValue();
            }
        }
    }


    public String removeV1(int key){
        int bucketIndex = hashcode(key);

        if(bucket[bucketIndex] == null)
            return null;

        HashNode current = bucket[bucketIndex];
        HashNode prev = null;

        while (current != null && current.getKey() != key){
            prev = current;
            current = current.getNext();
        }

        if(current == null)
            return null;
        else{
            if(prev == null){
                HashNode temp = bucket[bucketIndex];
                bucket[bucketIndex] = temp.getNext();
                temp.setNext(null);
                size--;
                return temp.getValue();
            }else{
                prev.setNext(current.getNext());
                current.setNext(null);
                size--;
                return current.getValue();
            }

        }
    }

    public boolean containsKey(int key){
        int hashIndex = hashcode(key);
        HashNode head = bucket[hashIndex];
        while (head != null && head.key != key)
            head = head.next;

        return head != null?true:false;
    }
    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bucket.length; i++) {
            HashNode current = bucket[i];
            while (current != null) {
                sb.append(current + ",");
                current = current.getNext();
            }
        }
        return sb.toString();
    }

    private void rehashing(){
        System.out.println("rehashing started ");
        HashNode[] temp = bucket;
        bucket = new HashNode[2*temp.length];
        this.size=0;
        for (int i = 0; i < temp.length; i++) {
            HashNode head = temp[i];
            while (head != null){
                put(head.key, head.value);
                head=head.next;
            }

        }

    }

    private double getLoadFactor(){
        return (double)size/ bucket.length;
    }
}
