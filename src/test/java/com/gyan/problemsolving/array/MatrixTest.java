package com.gyan.problemsolving.array;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixTest {

    @Test
    void getMaxSumSubMatrix() {
        int[][] matrix = {
                {0,-2,-7,0},
                {9,2,-6,2},
                {-4,1,-4,1},
                {-1,8,0,-2}
        };
        System.out.println(Matrix.getMaxSumSubMatrix(matrix));
    }

    @Test
    void getMaxSumSubMatrixV1() {
        int[][] matrix = {
                {0,-2,-7,0},
                {9,2,-6,2},
                {-4,1,-4,1},
                {-1,8,0,-2}
        };
        System.out.println(Matrix.getMaxSumSubMatrixV1(matrix));
    }

    @Test
    void getMaxSumSubMatrixV2() {
        int[][] matrix = {
                {0,-2,-7,0},
                {9,2,-6,2},
                {-4,1,-4,1},
                {-1,8,0,-2}
        };
        System.out.println(Matrix.getMaxSumSubMatrixV2(matrix));
    }

    @Test
    void columnSumMatrix() {
        int[][] matrix = {
                {1,0,1,0,0},
                {1,0,1,1,1},
                {1,1,1,1,1},
                {1,0,0,1,0}
        };
        Utility.print2DArray(matrix,"","");
        Matrix.columnSumMatrix(matrix);
        Utility.print2DArray(matrix,"","");
    }
}
