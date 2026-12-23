package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CountPathInMatrixTest {

    @Test
    void solve() {

        int[][] grid = new int[2][3];
        System.out.println(CountPathInMatrix.solve(grid,0,0));
    }
}
