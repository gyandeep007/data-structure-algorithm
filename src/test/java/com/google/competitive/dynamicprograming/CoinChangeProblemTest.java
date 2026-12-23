package com.google.competitive.dynamicprograming;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoinChangeProblemTest {

    @Test
    void solve() {
        int[] coins = {1,3,7,10};
        List<Integer> result = new ArrayList<>();
        System.out.println(CoinChangeProblem.solve(coins,coins.length,15,result));
    }

    @Test
    void solve1() {
        int[] coins = {2,5,10,1};
        int amount=27;
        System.out.println(CoinChangeProblem.solve1(coins,amount));
    }

    @Test
    void solve2() {
        int[] coins = {2,5,10,1};
        int amount=27;
        System.out.println(CoinChangeProblem.solve2(coins,amount));
    }

    @Test
    void solve3() {
        int[] coins = {2,5,10,1};
        int amount=27;
        System.out.println(CoinChangeProblem.solve3(coins,amount));
    }
}
