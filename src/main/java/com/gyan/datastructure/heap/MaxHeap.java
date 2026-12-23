package com.gyan.datastructure.heap;

public class MaxHeap <T extends Comparable> extends Heap<T>{
    public MaxHeap(Class<T> classType) {
        super(classType);
    }

    public MaxHeap(Class<T> classType, int size) {
        super(classType, size);
    }

    @Override
    protected void siftDown(int index) {
        int leftChildIndex = getLeftChild(index);
        int rightChildIndex = getRightChild(index);
        int biggerIndex =-1;
        if(leftChildIndex != -1 && rightChildIndex != -1){
            biggerIndex = getElementAtIndex(leftChildIndex).compareTo(getElementAtIndex(rightChildIndex))<0?
                          rightChildIndex:leftChildIndex;
        }else if(leftChildIndex != -1){
            biggerIndex = leftChildIndex;
        }else if(rightChildIndex != -1){
            biggerIndex = rightChildIndex;
        }
        if(biggerIndex == -1){
            return;
        }
        if(getElementAtIndex(index).compareTo(getElementAtIndex(biggerIndex))<0){
            swap(index,biggerIndex);
            siftDown(biggerIndex);
        }
    }

    @Override
    protected void siftUp(int index) {
       int parentIndex = getParent(index);

       if(parentIndex != -1 && getElementAtIndex(parentIndex).compareTo(getElementAtIndex(index))<0){
           swap(index,parentIndex);
           siftUp(parentIndex);
       }
    }
}
