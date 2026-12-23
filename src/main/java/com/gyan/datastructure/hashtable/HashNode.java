package com.gyan.datastructure.hashtable;

import com.gyan.datastructure.graph.practice.unweighted.*;



public class HashNode {
    public Integer key;
    public String value;
    HashNode next;

    public HashNode(Integer key, String value) {
        this.key = key;
        this.value = value;

    }

    public Integer getKey() {
        return key;
    }

    public void setKey(Integer key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public HashNode getNext() {
        return next;
    }

    public void setNext(HashNode next) {
        this.next = next;
    }
    @Override
    public String toString() {
        return "HashNode{" +
                "key=" + key +
                ", value='" + value + '\'' +
                '}';
    }
}
