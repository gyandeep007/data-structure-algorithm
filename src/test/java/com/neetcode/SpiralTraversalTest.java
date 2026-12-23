package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpiralTraversalTest {

    @Test
    void solve() {
        int[][] arr = {
                {1,2,3,4},
                {12,13,14,5},
                {11,16,15,6},
                {10,9,8,7}
        };
        SpiralTraversal.solve(arr);
    }
}
