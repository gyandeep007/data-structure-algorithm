package com.gyan.algorithm.dynamicprogramming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Array2DTest {

    @Test
    void prefixSum() {
        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int[][] prefixSum = Array2D.prefixSum(matrix);
        Array2D.print2DMatrix(prefixSum);
    }

    @Test
    void rangeQueryInMatrix() {
        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int sum = Array2D.rangeQueryInMatrix(matrix, 1, 1, 2, 2);
        System.out.println(sum);
    }

    @Test
    void allSubmatrix() {
        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        Array2D.allSubmatrix(matrix);
    }

    @Test
    void solve() {
        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        System.out.println(Array2D.solve(matrix));
    }

    @Test
    void solve2() {
        int arr[] = { 10, 2, -2, -20, 10 };
        int sum = -10;
        int result = Array2D.solve2(arr, sum);
        System.out.println(result);
    }

    @Test
    void subarraySum() {
        int[] arr = {1,-1,0};
        int sum = 0;
        int result = Array2D.subarraySum(arr, sum);
        System.out.println(result);
    }

    @Test
    void maximumSubmatrixSum() {
        int[][] arr = {
                {1,   2,  -1},
                {-3,  4,   2},
                {2,  -1,   5}
        };

        int sum = Array2D.maximumSubmatrixSum(arr);
        System.out.println(sum);
    }
}
