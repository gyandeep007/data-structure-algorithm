package com.gyan.algorithm.dynamicprogramming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnboundedKnapsackTest {

    @Test
    void solve3() {
        int[] coins = {9, 6, 5, 1};
        int sum =19;
    }

    @Test
    void solve2V1() {
        int[] coins = {1,2,5};
        int target = 5;
        System.out.println(UnboundedKnapsack.solve2V1(coins,target));
    }
}
