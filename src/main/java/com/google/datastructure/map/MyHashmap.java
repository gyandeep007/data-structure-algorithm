package com.google.datastructure.map;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class MyHashmap {
    private static final int DEFAULT_CAPACITY=10;
    private LinkedList<Entry>[] bucket;
    private int size;
    private int capacity;

    public MyHashmap(int capacity){
        bucket = new LinkedList[capacity];
        this.capacity =capacity;
    }

    public MyHashmap(){
        this(DEFAULT_CAPACITY);
    }

    public String put(Integer key,String value){
       Entry entry = getEntry(key);
       if(entry != null){
           String previousValue = entry.getValue();
           entry.setValue(value);
           return previousValue;
       }
       getOrCreateBucket(key).add(new Entry(key,value));
       return null;
    }

    public String get(int key){
       Entry entry = getEntry(key);
       return  entry==null?null:entry.getValue();
    }

    public void remove(int key){


        Entry entry = getEntry(key);
        if(entry == null)
            throw new NoSuchElementException();
        getBucket(key).remove(entry);

    }

    private LinkedList<Entry> getBucket(int key){
        return bucket[hash(key)];
    }

    private Entry getEntry(int key){
        int hashIndex = hash(key);
       LinkedList<Entry> entries= bucket[hashIndex];
       if(entries != null){
           for (Entry entry:entries){
               if(entry.getKey() == key)
                   return entry;
           }
       }
      return null;
    }

    public int hash(int key){
        return key% bucket.length;
    }

    private LinkedList<Entry> getOrCreateBucket(int key){
        int hashIndex = hash(key);
        LinkedList<Entry> entries = bucket[hashIndex];
        if(entries == null)
            bucket[hashIndex] = new LinkedList<>();
        return entries;
    }

}
