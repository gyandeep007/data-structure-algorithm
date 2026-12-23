package com.google.datastructure.arrays.fixedarray;

public class MyArray {
    private static final int MAX_SIZE=10;

    private int[] bucket;
    private int count=0;

    public MyArray(int capacity){
        bucket = new int[capacity];
    }

    public MyArray(){
        this(MAX_SIZE);
    }

    public boolean isEmpty(){
        return count==0;
    }

    public boolean isFull(){
        return count == bucket.length;
    }
}
