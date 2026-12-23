package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class CoinChangeProblemTest {

    @Test
    void solve() {
        int[] coins = {1,2,5};
       // int[] coins = {1,2147483647};
        int target = 11;
        int[] dp = new int[target+1];
        Arrays.fill(dp,-1);
        System.out.println(CoinChangeProblem.solve(coins,0,target,dp));
    }

    @Test
    void solveT1() {
        int[] coins = {2};
        // int[] coins = {1,2147483647};
        int target = 3;
        int[] dp = new int[target+1];
        Arrays.fill(dp,-1);
         CoinChangeProblem.solve(coins,0,target,dp);

        System.out.println(dp[target]==Integer.MAX_VALUE?-1:dp[target]);
    }

    @Test
    void solve2() {
        int[] coins = {1,2,5};
        int amount=11;
        System.out.println(CoinChangeProblem.solve2(coins,amount));
    }

    @Test
    void solve3() {
        int[] coins = {1,3,4};
        int amount=5;
        System.out.println(CoinChangeProblem.solve3(coins,amount));
    }
}
