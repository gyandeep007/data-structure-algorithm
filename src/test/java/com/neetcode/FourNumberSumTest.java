package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FourNumberSumTest {

    @Test
    void solve() {
        int[] arr = {7,6,4,-1,1,2};
        int target = 16;
        System.out.println(FourNumberSum.solve(arr,target));
    }
}
