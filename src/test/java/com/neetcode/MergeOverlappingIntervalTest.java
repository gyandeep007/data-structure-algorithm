package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MergeOverlappingIntervalTest {

    @Test
    void solve() {
        int[][] arr = {
                {1,2},
                {3,5},
                {4,7},
                {6,8},
                {9,10}
        };
        System.out.println(MergeOverlappingInterval.solve(arr));
    }
}
