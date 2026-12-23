package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaximumSumSubmatrixTest {

    @Test
    void solve() {
        int[][] matrix = {
                {5,3,-1,5},
                {-7,3,7,4},
                {12,8,0,0},
                {1,-8,-8,2}
        };
        MaximumSumSubmatrix obj = new MaximumSumSubmatrix(matrix);
        System.out.println(obj.solve(2));
    }
}
