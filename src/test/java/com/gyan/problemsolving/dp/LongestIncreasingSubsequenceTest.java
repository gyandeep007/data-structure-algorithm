package com.gyan.problemsolving.dp;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingSubsequenceTest {

    @Test
    void solve1() {
        int[] arr = {3,4,2,8,10,5,1};
        System.out.println(LongestIncreasingSubsequence.solve1(arr,arr.length ) );
    }

    @Test
    void solve2() {
        int[] arr = {3,4,2,8,10,5,1};
        System.out.println(LongestIncreasingSubsequence.solve2(arr,arr.length ) );

    }

    @Test
    void lengthOfLIS() {
        int[] arr = {10,9,2,5,3,7,101,18};
        System.out.println(LongestIncreasingSubsequence.lengthOfLIS(arr));
    }

    @Test
    void solve3() {
        int[] arr = {15,2,7,4,6,9};
        List<Integer> output = new ArrayList<>();
        LongestIncreasingSubsequence.solve3(arr,0,output);
    }

    @Test
    void solve3v1() {
        int[] arr = {15,2,7,4,6,9};
        System.out.println(LongestIncreasingSubsequence.solve3v1(arr,0,arr.length));
    }
}
