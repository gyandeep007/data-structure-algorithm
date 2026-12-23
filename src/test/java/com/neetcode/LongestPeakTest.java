package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestPeakTest {

    @Test
    void solve() {
        int[] arr = {1,2,3,3,4,0,10,6,5,-1,-3,2,3};
        System.out.println(LongestPeak.solve(arr));
    }
}
