package com.gyan.datastructure.heap;

public class HeapApp {
    public static void main(String[] args) {
        MaxHeap<Integer> heap = new MaxHeap<>(Integer.class,5);

        heap.insert(5);
        heap.insert(15);
        heap.insert(3);
        heap.insert(14);
        heap.insert(16);
      int size = heap.getCount();
        for (int i = 0; i < size ; i++) {
            System.out.println(heap.remove());
        }
    }
}
