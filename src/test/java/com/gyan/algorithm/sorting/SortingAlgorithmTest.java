package com.gyan.algorithm.sorting;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SortingAlgorithmTest {

    @Test
    void bubbleSort() {
//        Integer[] arr = {-2,45,0,11,-9};
//        SortingAlgorithm.bubbleSort(arr, (o1, o2) -> o1.intValue()>o2.intValue()?-1:1);
//        ArrayUtil.printArray(arr);
        List<Integer> list = new LinkedList<>();
        list.add(10);
        list.set(1,30);
        System.out.println(list);
    }
}
