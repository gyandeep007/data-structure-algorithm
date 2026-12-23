package com.gyan.algorithm.searching.v1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void findMedianSortedArrays() {
       int[] nums1 = {1,2};
       int[] nums2 = {3,4};
        System.out.println(Problem.findMedianSortedArrays(nums1,nums2));

    }

    @Test
    void solve3() {
        int[] nums = {1,2,3};
        System.out.println(Problem.solve3(nums));
    }

    @Test
    void solve3V1() {
        int[] nums = {3,1,2};
        System.out.println(Problem.solve3V1(nums,0,nums.length-1));
    }

    @Test
    void solve() {
        int[] arr ={1,2,2,3,3,4,4,5,5};
        System.out.println(Problem.solve(arr));
    }
}
