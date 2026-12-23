package com.gyan.datastructure.heap;

import javax.swing.plaf.PanelUI;
import java.lang.reflect.Array;

public abstract class Heap<T extends Comparable> {

    private static int MAX_SIZE=40;
    private T[] array;
    protected int count=0;

    public Heap(Class<T> classType) {
        this(classType,MAX_SIZE);
    }

    public Heap(Class<T> classType,int size) {
       array = (T[])Array.newInstance(classType,size);
    }
    public int getLeftChild(int index){
        int leftChildIndex = 2 * index +1;
        if(leftChildIndex >= count){
            return -1;
        }
        return leftChildIndex;
    }
    public int getRightChild(int index){
        int rightChildIndex = 2 * index +2;
        if(rightChildIndex >= count){
            return -1;
        }
        return rightChildIndex;
    }

    public  int getParent(int index){
        if(index <0 || index > count){
            return -1;
        }
        return (index-1)/2;
    }

    public boolean isEmpty(){
        return count == 0;
    }

    public boolean isFull(){
        return count == array.length;
    }

    public T getElementAtIndex(int index){
        return array[index];
    }
    public int getCount(){
        return count;
    }

    protected void swap(int index1,int index2){
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    protected abstract void siftDown(int index);
    protected abstract void siftUp(int index);

    public void insert(T data){
        if(count >= array.length){
            throw new HeapFullException();
        }
        array[count] = data;
        siftUp(count);
        count++;
    }
    public T remove(){
        if(isEmpty()){
            throw new HeapEmptyException();
        }
        T temp = array[0];
        array[0] = array[count-1];
        siftDown(0);
        count--;
        return temp;
    }
}
