package com.gyan.datastructure.array.v1.algo;

import com.gyan.algorithm.sorting.v1.SortingAlgorithm;
import com.gyan.datastructure.array.v1.Problem;
import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayAlgoTest {

    @Test
    void solve1() {
        int[] arr = {10,3,8,4,2,7,1,5};
        ArrayUtil.printArray(arr);
      int partition =   ArrayAlgo.solve1(arr,0,arr.length-1);
        System.out.println(arr[partition]);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve2() {
        int[] arr = {10,3,8,4,2,7,1,5};
        ArrayUtil.printArray(arr);
        int partition =   ArrayAlgo.solve2(arr,0,arr.length-1);
        System.out.println(arr[partition]);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve3() {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve3(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve4() {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve4(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve5() {
        int[] arr = {2 ,-9 ,10, 12, 5, -2 ,10, -4};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve5(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);

    }

    @Test
    void solve6() {
        int[] arr = {2 ,-9 ,10, 12, 5, -2 ,10, -4};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve6(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve7() {
        int[] arr = {6, 9, 11, 3, 8, 5, 19, 21};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve7(arr,7,12);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve8() {
        int[] arr = {1,2,3,1,2,3,1,2,3,1,2,3,1,2,3,1,2,3,1,2,3,1,2,3};
        ArrayUtil.printArray(arr);
        ArrayAlgo.solve7(arr,0,arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve10() {
        int[] arr = {1,2,3,1,2,3};
        ArrayUtil.printArray(arr);
     //   ArrayAlgo.solve8(arr,0,arr.length-1);
        com.gyan.algorithm.array.partition.Problem.solve10(arr);
        ArrayUtil.printArray(arr);
    }



    @Test
    void mergeSortedArray() {
        int[][] arr = {
                {1,3,5,7},
                {2,4,6,8},
                {0,9,10,11}
        };
        System.out.println(Problem.mergeSortedArray(arr,arr.length));

        char s1='2';
        char s2='9';
        int diff = s2-s1;
        System.out.println(diff);
    }
}
