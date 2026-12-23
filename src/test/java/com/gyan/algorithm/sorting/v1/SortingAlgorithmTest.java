package com.gyan.algorithm.sorting.v1;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SortingAlgorithmTest {

    @Test
    void solve1() {
        int[] arr = {2,10,8,7};
        int n = arr.length;
        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve1(arr,n);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve2() {
        int[] arr = {2,10,8,7};
        int n = arr.length;
        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve2(arr,n);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve3() {
        int[] arr = {10,5,8,20,2,18};
        int n = arr.length;
        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve2(arr,n);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve4() {
        int[] arr1 = {10,15,20};
        int[] arr2 = {5,6,6,15};
        int[] result = SortingAlgorithm.solve4(arr1,arr1.length,arr2,arr2.length);
        ArrayUtil.printArray(result);
    }

    @Test
    void solve6() {
        int[] arr = {10,5,8,20,2,18};
        int n = arr.length;
        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve6(arr,0,n-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve5() {
        int[] arr = {8,9,20,15,17};

        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve5(arr,0,2,4);
        ArrayUtil.printArray(arr);

    }

    @Test
    void solve7() {
        int[] arr = {10,80,30,90,40,50,70};

        ArrayUtil.printArray(arr);
     int pivotIndex =   SortingAlgorithm.solve7(arr,0,arr.length-1);
        System.out.println("pivot "+pivotIndex);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve8() {
        int[] arr = {5,3,8,4,2,7,1,10};

        ArrayUtil.printArray(arr);
        int pivotIndex =   SortingAlgorithm.solve8(arr,0,arr.length-1);
        System.out.println("pivot "+pivotIndex);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve9() {
        int[] arr = {5,3,8,4,2,7,1,10};

        ArrayUtil.printArray(arr);
          SortingAlgorithm.solve9(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve10() {
        int[] arr = {5,3,8,4,2,7,1,10};

        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve10(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve11() {
        int[] arr = {-1,2,-3,4,-5,6,-7,8};

        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve11(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);

    }

    @Test
    void solve12() {
        int[] arr = {0,1,2,0,1,2,0,1,2,0,1,2,0,1,2,0,1,2,0,1,2,0,1,2};
       // int[] arr = {0,1,2,0,1,2};
        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve12(arr,arr.length);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve3V1() {
        int[] arr = {5,3,8,4,2,7,1,10};

        ArrayUtil.printArray(arr);
        SortingAlgorithm.solve3V1(arr);
        ArrayUtil.printArray(arr);
    }
}
