package com.gyan.algorithm.sorting;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SortingAlgorithmPracticeTest {

    @Test
    void bubbleSort() {
        int[] arr = {5,4,3,2,1};
        SortingAlgorithmPractice.bubbleSort(arr);
        ArrayUtil.printArray(arr);
    }


    @Test
    void bubbleSort1() {
        int[] arr = {-2,45,0,11,-9};
        SortingAlgorithmPractice.bubbleSort(arr);
        System.out.println("array after sorting");
        SortingUtil.printArray(arr);
    }
}
