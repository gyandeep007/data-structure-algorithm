package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SnakeLadderTest {

    @Test
    void snakesAndLadders() {
        int[][] board = {
                {-1,-1,-1},
                {-1,9,8},
                {-1,8,9}
        };
        SnakeLadder obj = new SnakeLadder();
        int result = obj.snakesAndLadders(board);
        System.out.println(result);
    }
}
