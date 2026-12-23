package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaxWaterAreaTest {

    @Test
    void solve() {
        int[] arr = {0,8,0,0,5,0,0,10,0,0,1,1,0,3};
        System.out.println(MaxWaterArea.solve(arr));
    }
}
