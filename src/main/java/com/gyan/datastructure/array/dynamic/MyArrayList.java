package com.gyan.datastructure.array.dynamic;

import java.util.Iterator;

public class MyArrayList<T> implements Iterable<T> {

    private T[] arr;
    private int len=0;
    private int capacity;

    public MyArrayList(int capacity){
        if(capacity<0)
            throw new IllegalArgumentException("Illegal capacity: "+capacity);

        arr = (T[])new Object[capacity];
        this.capacity = capacity;
    }

    public MyArrayList(){
        this(16);
    }

    public int size(){
        return len;
    }
    public boolean isEmpty(){
        return size()==0;
    }

    public T get(int index){
        return arr[index];
    }

    public void set(int index,T element){
        arr[index] = element;
    }

    public void clear(){
    for (int i = 0; i < len; i++) {
      arr[i] = null;
    }
    len=0;
    }

    public void add(T element){
        if(len+1 >= capacity){
            if(capacity == 0)
                capacity=1;
            else
                capacity*=2;
            T[] new_array = (T[]) new Object[capacity];
      for (int i = 0; i < len; i++) {
        new_array[i] = arr[i];
      }
      arr = new_array;
        }
        arr[len++] = element;
    }

    public T removeAt(int removeIndex){
        if(removeIndex >= len && removeIndex <0){
            throw new IllegalArgumentException("Invalid index: "+removeIndex);
        }
        T data = arr[removeIndex];
        T[] new_array = (T[]) new Object[len-1];
    for (int i = 0,j=0; i < len; i++,j++) {
      if(i == removeIndex)
          j--;
      else
          new_array[j] = arr[i];
    }
    arr = new_array;
    capacity=--len;
    return data;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int index = 0;
            @Override
            public boolean hasNext() {
                return index<len;
            }

            @Override
            public T next() {
                return arr[index++];
            }
        };
    }

    @Override
    public String toString() {
        if(len == 0)
            return "[]";
        else
        {
            StringBuilder sb = new StringBuilder(len).append("[");
      for (int i = 0; i < len-1; i++) {
        sb.append(arr[i]+",");
      }
     return sb.append(arr[len-1]+"]").toString();
        }
    }
}
