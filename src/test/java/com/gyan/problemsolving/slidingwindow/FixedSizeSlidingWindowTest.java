package com.gyan.problemsolving.slidingwindow;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FixedSizeSlidingWindowTest {

    @Test
    void solve3V2() {
        int[] arr  = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int k = 4;
        int i = FixedSizeSlidingWindow.solve3V2(arr, arr.length, k);
        System.out.println("Result = "+i);
    }

    @Test
    void solve4() {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        List<Integer> list = FixedSizeSlidingWindow.solve4(arr, arr.length, k);
        System.out.println(list);
    }

    @Test
    void solve5() {
        String input = "aabaabaa";
        String pat = "aaba";
        System.out.println(FixedSizeSlidingWindow.solve5(input,pat));
    }

    @Test
    void solve6() {
        int[] arr = {1, 2, 3, 1, 4, 5};
       // int[] arr = {8, 5, 10, 7, 9, 4, 15, 12, 90, 13};
        int k = 3;
        //int k = 4;
        System.out.println(FixedSizeSlidingWindow.solve6(arr,arr.length,k));
    }

    @Test
    void solve2() {
        String input = "aabaabaa";
        String pat = "aaba";
        System.out.println(FixedSizeSlidingWindow.solve2(input,pat));
    }

    @Test
    void solve3V3() {
        int[] arr = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.println(FixedSizeSlidingWindow.solve3V1(arr,k));
    }

    @Test
    void solve3V1() {
        int[] arr = {1,3,1,2,0,5};
        int k = 3;
        System.out.println(FixedSizeSlidingWindow.solve3V1(arr,k));
    }
}
