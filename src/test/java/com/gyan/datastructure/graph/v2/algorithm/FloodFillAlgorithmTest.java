package com.gyan.datastructure.graph.v2.algorithm;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FloodFillAlgorithmTest {

    @Test
    void solve1() {
        int[][] matrix = {
                {1,1,1},
                {1,1,0},
                {1,0,1}
        };
        int sr = 1;
        int sc = 1;
        int targetColor = 2;
        FloodFillAlgorithm.solve1(matrix,sr,sc,targetColor,matrix[sr][sc]);
        Utility.print2DArray(matrix,"x","y");
    }
}
