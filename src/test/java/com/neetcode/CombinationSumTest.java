package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CombinationSumTest {

    @Test
    void solve() {
        int[] nums = {1,2,3};
        int target = 4;
        System.out.println(CombinationSum.solve(nums,nums.length,target));
    }
}
