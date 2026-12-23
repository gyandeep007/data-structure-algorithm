package com.google.datastructure.arrays.dynamic;

public class GArrayList {
    private static final int DEFAULT_CAPACITY=10;
    private int[] bucket;
    private int count;
    private int capacity;

    public GArrayList(int capacity){
        bucket = new int[capacity];
        this.count = 0;
        this.capacity=capacity;
    }

    public void add(int key){
        if(isFull()){
            resize();
        }
        bucket[count++]=key;
    }

    public boolean isEmpty(){
        return count==0;
    }

    public boolean isFull(){
        return count == bucket.length;
    }

    public void resize(){
        System.out.println("\ncurrent size "+count+" is equal to capacity:"+bucket.length+" so resizing");
        int newCapacity = this.capacity*2;
        int[] temp = new int[newCapacity];
        for (int i =0;i<count;i++){
            temp[i] = bucket[i];
        }
        bucket=temp;
        this.capacity=newCapacity;
    }

    public int size(){
        return count;
    }

    public void print(){
        System.out.println();
        for (int i = 0; i <count ; i++) {
            System.out.print(bucket[i]+"\t");
        }

    }
}
