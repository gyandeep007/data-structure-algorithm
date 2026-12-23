package com.neetcode;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RemoveIslandTest {

    @Test
    void removeIsland() {
        int[][] mat = {
                {1,0,0,0,0,0},
                {0,1,0,1,1,1},
                {0,0,1,0,1,0},
                {1,1,0,0,1,0},
                {1,0,1,1,0,0},
                {1,0,0,0,0,1}
        };

        Utility.print2DArray(mat,"r","c");
        RemoveIsland.removeIsland(mat);
        Utility.print2DArray(mat,"r","c");
    }

    @Test
    void removeIsland2() {
        int[][] mat = {
                {1,0,0,0,0,0},
                {0,1,0,1,1,1},
                {0,0,1,0,1,0},
                {1,1,0,0,1,0},
                {1,0,1,1,0,0},
                {1,0,0,0,0,1}
        };

        Utility.print2DArray(mat,"r","c");
        RemoveIsland.removeIsland2(mat);
        Utility.print2DArray(mat,"r","c");
    }
}
