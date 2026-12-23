package com.gyan.datastructure.array.v1;

import com.gyan.util.ArrayUtil;
import org.apache.commons.lang3.ArrayUtils;

import java.lang.reflect.Array;

public class MyArray<E> {
    private E[] arr;
    private int size;

    public MyArray(Class clazz, int capacity){
        arr = (E[])Array.newInstance(clazz,capacity);
    }

    public MyArray(Class clazz){
        this(clazz,16);
    }

    public boolean addLast(E newElement){
        arr[size++] = newElement;
        return true;
    }
    public E removeFirst(){
        return removeAt(0);
    }
    public E removeLast(){
        return removeAt(size-1);
    }
    public E removeAt(int index){
        rangeCheck(index);
        E deletedElement = arr[index];
        for (int i = index; i <size-1 ; i++) {
            arr[i] = arr[i+1];
        }
        size--;
        return deletedElement;
    }
    public E getElement(int index){
        rangeCheck(index);
        return arr[index];
    }
    public E setElement(int index,E newElement){
        rangeCheck(index);
        E oldValue = arr[index];
        arr[index] = newElement;
        return oldValue;
    }
    public void rangeCheck(int index){
        if(index<0 || index>=size)
            throw new IndexOutOfBoundsException("invalid index: "+index);
    }

    public void print(){
        ArrayUtil.printArray(arr,0,size-1);
    }
}
