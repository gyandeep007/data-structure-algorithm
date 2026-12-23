package com.gyan.datastructure.graph.v5.algorithm;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FloodFillAlgorithmTest {

    @Test
    void solve() {
        int[][] matrix= {
                {1,1,1},
                {1,1,0},
                {1,0,1}
        };
        Utility.print2DArray(matrix,"r","c");
        FloodFillAlgorithm.solve(matrix,1,1,matrix[1][1],2);
        Utility.print2DArray(matrix,"r","c");

    }

    @Test
    void countIsland() {
        int[][] grid1 = {
                {1,1,1,0,0},
                {0,1,1,1,1},
                {0,0,0,0,0},
                {1,0,0,0,0},
                {1,1,0,1,1}
        };
        int[][] grid2 = {
                {1,1,1,0,0},
                {0,0,1,1,1},
                {0,1,0,0,0},
                {1,0,1,1,0},
                {0,1,0,1,0}
        };

        System.out.println(FloodFillAlgorithm.countIsland(grid1,grid2));
    }

    @Test
    void makeBiggestIsland() {
        int[][] grid2 = {
                {0,0,0,1,1},
                {0,1,0,0,0},
                {1,1,0,1,0},
                {1,0,1,1,1},
                {0,0,1,1,0}
        };
        System.out.println(FloodFillAlgorithm.makeBiggestIsland(grid2));
    }
}
