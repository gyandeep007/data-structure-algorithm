package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixDpTest {

    @Test
    void solve1() {
        int[][] cost = {
                {1,3,5,8},
                {4,2,1,7},
                {4,3,2,3}
        };

        int minCost = MatrixDp.solve1(cost, 2, 3);
        System.out.println(minCost);
    }

    @Test
    void solve1V1() {
        MatrixDp.t = new int[3][4];
        ArrayUtil.fill2DArray(MatrixDp.t,-1);
        int[][] cost = {
                {1,3,5,8},
                {4,2,1,7},
                {4,3,2,3}
        };

        int minCost = MatrixDp.solve1V1(cost, 2, 3);
        System.out.println(minCost);

    }

    @Test
    void solve1V2() {
        int[][] cost = {
                {1,3,5,8},
                {4,2,1,7},
                {4,3,2,3}
        };

        int minCost = MatrixDp.solve1V2(cost, 2, 3);
        System.out.println(minCost);
    }

    @Test
    void squareOfZeros() {
        int[][] matrix = {
                {1,1,1,0,1,0},
                {0,0,1,0,0,1},
                {0,1,1,1,0,1},
                {0,0,0,1,0,1},
                {0,1,1,1,0,1},
                {0,0,0,0,0,1}
        };
        System.out.println(MatrixDp.squareOfZeros(matrix));
    }
}
