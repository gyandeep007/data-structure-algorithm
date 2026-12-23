package com.grokking.dp.patterns;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PickLeaveTest {

    @Test
    void solve() {
        int[] wt = {1, 2, 3, 5};
        int[] val = {10, 5, 4, 8};
        int n = 4;
        int W = 5;
        System.out.println(PickLeave.solve1(wt,val,n,W));
    }

    @Test
    void solve2() {
        int[] wt = {1, 2, 3, 5};
        int[] val = {10, 5, 4, 8};
        int n = 4;
        int W = 5;
        int[][] dp = new int[n+1][W+1];
        for (int[] t:dp) {
            Arrays.fill(t,-1);
        }
        System.out.println(PickLeave.solve2(wt,val,n,W,dp));
    }

    @Test
    void solve3() {
        int[] wt = {1, 2, 3, 5};
        int[] val = {10, 5, 4, 8};
        int n = 4;
        int W = 5;
        System.out.println(PickLeave.solve3(wt,val,n,W));
    }
}