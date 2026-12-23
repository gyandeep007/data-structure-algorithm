package com.gyan.datastructure.heap;

public class MinHeap<T extends Comparable> extends Heap<T> {


    public MinHeap(Class<T> classType) {
        super(classType);
    }

    public MinHeap(Class<T> classType, int size) {
        super(classType, size);
    }

    @Override
    protected void siftDown(int index) {
        int leftChildIndex = getLeftChild(index);
        int rightChildIndex = getRightChild(index);
        int smallerIndex=-1;
        if(leftChildIndex != -1 && rightChildIndex != -1){
          smallerIndex = getElementAtIndex(leftChildIndex).compareTo(getElementAtIndex(rightChildIndex))<0
                          ?leftChildIndex:rightChildIndex;
        }else if(leftChildIndex != -1){
            smallerIndex = leftChildIndex;
        }else if(rightChildIndex != -1){
            smallerIndex = rightChildIndex;
        }

        if(smallerIndex == -1){
            return;
        }
        if(getElementAtIndex(smallerIndex).compareTo(getElementAtIndex(index))<0){
            swap(index,smallerIndex);
            siftDown(smallerIndex);
        }
    }

    @Override
    protected void siftUp(int index) {
      int parentIndex = getParent(index);
      if(parentIndex == -1){
          return;
      }

      if(getElementAtIndex(index).compareTo(getElementAtIndex(parentIndex))<0){
          swap(index,parentIndex);
          siftUp(parentIndex);
      }
    }


}
