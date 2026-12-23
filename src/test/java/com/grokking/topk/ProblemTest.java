package com.grokking.topk;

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
    void largestRectangle() {
        int[] arr  ={6,2,5,4,5,1,6,4,2};
        System.out.println(Problem.largestRectangle(arr));
    }
}
