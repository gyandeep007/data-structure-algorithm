package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CountRiverTest {

    @Test
    void countRiver() {
        int[][] matrix = {
                {1,0,0,1,0},
                {1,0,1,0,0},
                {0,0,1,0,1},
                {1,0,1,0,1},
                {1,0,1,1,0}
        };

        System.out.println(CountRiver.countRiver(matrix));
    }
}
