package com.gyan.datastructure.heap;

import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

public class HeapSort {


    public static int getLeftChildIndex(int index,int endIndex){
        int leftChildIndex = 2*index+1;
        if(leftChildIndex > endIndex){
            return -1;
        }
        return leftChildIndex;
    }
    public static int getRightChildIndex(int index,int endIndex){
        int rightChildIndex = 2*index+2;
        if(rightChildIndex > endIndex){
            return -1;
        }
        return rightChildIndex;
    }

    public static int getParentIndex(int index,int endIndex){
        if(index < 0 || index > endIndex){
            return -1;
        }
        return (index-1)/2;
    }
    public static void swap(int[] array,int index1,int index2){
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] =temp;
    }

    protected static void percolateDown(int[] array,int index,int endIndex){
        int leftChildIndex = getLeftChildIndex(index,endIndex);
        int rightChildIndex = getRightChildIndex(index,endIndex);

        if(leftChildIndex != -1 && array[leftChildIndex] > array[index]){
            swap(array,index,leftChildIndex);
            percolateDown(array,leftChildIndex,endIndex);
        }
        if(rightChildIndex != -1 && array[rightChildIndex] > array[index]){
            swap(array,index,rightChildIndex);
            percolateDown(array,rightChildIndex,endIndex);
        }
    }

    public static void hepify(int[] array,int endIndex){
        int parentIndex = getParentIndex(endIndex,endIndex);

        while (parentIndex >= 0){
            percolateDown(array,parentIndex,endIndex);
            parentIndex--;
        }
    }

    public static  void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

    public static void heapSort(int[]  array){
        hepify(array,array.length-1);
        int endIndex = array.length-1;
        while (endIndex>0){
            swap(array,0,endIndex);
            endIndex--;
            percolateDown(array,0,endIndex);
        }
    }

    public static void main(String[] args) {

        int[] array = {4,6,9,2,10,56,12,5,1,17,14};
        print(array);
        hepify(array,array.length-1);
        System.out.println();
        print(array);

    }



}
