package com.google.datastructure.arrays;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Array2DTest {
    int[][] matrix = {
            {11,26,17,18},
            {37,25,12,14},
            {13,21,19,16},
            {22,5,3,1}
    };

    @Test
    void sort2DArray() {
        Utility.print2DArray(matrix,"row","col");
        Array2D.sort2DArray(matrix);
        Utility.print2DArray(matrix,"row","col");

    }

    @Test
    void solve() {
        int[][] intervals = {
                {10,15},
                {6,12},
                {14,16},
                {12,13}
        };
        Array2D.solve(intervals);
    }
}
