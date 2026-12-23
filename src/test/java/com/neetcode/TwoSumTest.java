package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    void solve() {
        int[] arr = {3,5,-4,8,11,1,-1,6};
        int target = 10;
        int[] ans = TwoSum.solve(arr, target);
        System.out.println(ans[0]+"-"+ans[1]);
    }
}