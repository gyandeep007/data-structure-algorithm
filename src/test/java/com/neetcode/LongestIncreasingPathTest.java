package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingPathTest {

    @Test
    void longestIncreasingPathT1() {
        int[][] grid = {
                {9,9,4},
                {6,6,8},
                {2,1,1}
        };
        LongestIncreasingPath obj = new LongestIncreasingPath();
        int result = obj.longestIncreasingPath(grid);
        System.out.println(result);
    }

    @Test
    void longestIncreasingPathT2() {
        int[][] grid = {
                {1,2}
        };
        LongestIncreasingPath obj = new LongestIncreasingPath();
        int result = obj.longestIncreasingPath(grid);
        System.out.println(result);
    }

    @Test
    void solveUtilDp() {
        int[][] grid = {
                {9,9,4},
                {6,6,8},
                {2,1,1}
        };
        LongestIncreasingPath obj = new LongestIncreasingPath();
        int result = obj.longestIncreasingPathDp(grid);
        System.out.println(result);
    }
}
