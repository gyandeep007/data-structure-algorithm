package com.gyan.datastructure.heap;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    @Test
    void heapSort() {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(15);
        queue.add(25);
        queue.add(20);
        queue.add(10);
        System.out.println(queue);
    }

    @Test
    void hepify() {
        int[] arr = {4,10,3,5,1};
        int n = arr.length;
        ArrayUtil.printArray(arr);
        HeapSort.hepify(arr,n-1);
        ArrayUtil.printArray(arr);

    }
}
