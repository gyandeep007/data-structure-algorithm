package com.gyan.problemsolving;

import com.gyan.problemsolving.array.Matrix;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

class MatrixTest {

    @Test
    void solve1() {
        int[][] grid = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        System.out.println(Matrix.solve1(grid,15));
    }

    @Test
    void solve2() {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        Utility.print2DArray(arr,"","");
        int[][] rotated = Matrix.solve2(arr);
        Utility.print2DArray(rotated,"","");
    }

    @Test
    void solve3() {
        int[][] arr= {
                {1,3,4,10},
                {2,5,9,11},
                {6,8,12,15},
                {7,13,14,16}
        };
        Matrix.solve3(arr);
    }
}
