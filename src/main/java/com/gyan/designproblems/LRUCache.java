package com.gyan.designproblems;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    int capacity;
    int count;
    Map<Integer,Node> cache = new HashMap<>();
    Node head;
    Node tail;


    public LRUCache(int capacity){
        this.count = 0;
        this.capacity = capacity;
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
    }


    public void addNode(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public void removeNode(Node node){
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;

    }

    public void moveToHead(Node node){
        removeNode(node);
        addNode(node);
    }

    public Node removeTail(){
        Node curr = tail.prev;
        removeNode(curr);
        return curr;
    }

    public String get(int key){
        if(!cache.containsKey(key)){
            return null;
        }

        Node node = cache.get(key);
        moveToHead(node);
        return node.value;
    }

    public void put(int key,String value){
        if(!cache.containsKey(key)){
            Node node = new Node(key,value);
            addNode(node);
            cache.put(key,node);
            count++;
            if(count>capacity){
             Node removedNode = removeTail();
                cache.remove(removedNode.key);
                count--;
            }
        }else{
          Node node =  cache.get(key);
          node.value = value;
          moveToHead(node);
        }


    }



    public static class Node{
        int key;
        String value;
        Node prev,next;

        public Node(){
            this.key = Integer.MAX_VALUE;
            this.value="";
        }
        public Node(int key,String value){
            this.key = key;
            this.value = value;
        }

    }
}
