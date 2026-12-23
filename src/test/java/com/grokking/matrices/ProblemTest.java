package com.grokking.matrices;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void rotateMatrix() {
        int[][] matrix = {
                {14,18,11,11,9},
                {9,13,4,4,19},
                {11,1,3,12,15},
                {2,2,17,15,16},
                {8,17,6,11,16}
        };

        Utility.print2DArray(matrix,"","");
        Problem.rotateMatrix(matrix);
        Utility.print2DArray(matrix,"","");

    }

    @Test
    void numberOfCleanRooms() {
        int[][] rooms = {{0,0,0},{0,1,0},{0,0,0}};
        int result = Problem.numberOfCleanRooms(rooms);
        System.out.println(result);
    }

    @Test
    void shortestBridge() {
        int[][] grid = {
                {1,0,0,0},
                {0,0,0,0},
                {0,0,0,0},
                {0,0,0,1}
        };
        int count = Problem.shortestBridge(grid);
        System.out.println(count);
    }
}
