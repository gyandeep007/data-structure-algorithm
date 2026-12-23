package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinCostPathTest {

    @Test
    void solve1() {
        int[][] cost = {
                {1,3,5,8},
                {4,2,1,7},
                {4,3,2,3}
        };
        System.out.println(MinCostPath.solve1(cost,0,0));
    }
}
