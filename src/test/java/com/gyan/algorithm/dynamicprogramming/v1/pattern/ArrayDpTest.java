package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ArrayDpTest {

    @Test
    void solve1() {
        int[] arr = {-2,-3,4,-1,-2,1,5,-3};
        System.out.println(ArrayDp.solve1(arr));
    }

    @Test
    void solve2() {
        int[][] arr = { { 0, -2, -7, 0 },
                { 9, 2, -6, 2 },
                { -4, 1, -4, 1 },
                { -1, 8, 0, -2 } };
        System.out.println(ArrayDp.solve2(arr));
    }

    @Test
    void solve3() {
        int[] arr ={3,4,2,1,2,3,7,1,1,1,3};
        System.out.println(ArrayDp.solve3(arr));
    }

    @Test
    void solve3V1() {
        int[] arr ={3,4,2,1,2,3,7,1,1,1,3};
        System.out.println(ArrayDp.solve3V1(arr));
    }

    @Test
    void solve4V1() {
        int[] arr = {7,10,12,7,9,14};
        System.out.println(ArrayDp.solve4V1(arr,arr.length));
    }

    @Test
    void testSolve4V1() {
        int[] arr = {7,10,12,7,9,14};
        int[] dp = new int[arr.length+1];
        Arrays.fill(dp,-1);
        System.out.println(ArrayDp.solve4V1(arr,arr.length,dp));
        Utility.printArray(dp);
    }

    @Test
    void solve4V2() {
        int[] arr = {7,10,12,7,9,14};

        System.out.println(ArrayDp.solve4V2(arr));

    }

    @Test
    void solve4V3() {
        int[] arr = {7,10,12,7,9,14};

        System.out.println(ArrayDp.solve4V3(arr));
    }

    @Test
    void testSolve3V1() {
        int[] arr ={2,3,1,1,4};
        System.out.println(ArrayDp.solve3V1(arr));
    }
}
