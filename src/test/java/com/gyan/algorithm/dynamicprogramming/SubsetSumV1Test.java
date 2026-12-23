package com.gyan.algorithm.dynamicprogramming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubsetSumV1Test {

    @Test
    void solve2() {
        int[] arr = {2,3,7,8,10};
        int W = 4;
        boolean result =SubsetSumV1.solve2(arr,5,W);
        System.out.println(result);
    }


}
