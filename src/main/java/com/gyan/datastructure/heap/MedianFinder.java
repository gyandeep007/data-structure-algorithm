package com.gyan.datastructure.heap;


import java.util.Comparator;
import java.util.PriorityQueue;

public class  MedianFinder {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    public void add(int key){
        if(maxHeap.isEmpty() || key<=maxHeap.peek()){
            maxHeap.add(key);
        }else{
            minHeap.add(key);
        }
        if(maxHeap.size()>minHeap.size()+1){
            minHeap.add(maxHeap.poll());
        }else if (minHeap.size()>maxHeap.size()){
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian(){
        if(maxHeap.size()>minHeap.size())
            return maxHeap.peek();
        else
            return (minHeap.peek()+maxHeap.peek())/2;
    }
}
