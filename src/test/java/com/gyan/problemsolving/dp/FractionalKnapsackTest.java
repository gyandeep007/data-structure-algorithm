package com.gyan.problemsolving.dp;

import org.junit.jupiter.api.Test;

class FractionalKnapsackTest {

    @Test
    void solve1() {
        double[] profit = {60,100,120};
        double[] weight = {10,20,30};
        double W = 50;
        int n = 3;
        System.out.println(FractionalKnapsack.solve1(weight,profit,n,W));
    }
    @Test
    void solveT1() {
        double[] profit = {500};
        double[] weight = {30};
        double W = 10;
        int n = 1;
        System.out.println(FractionalKnapsack.solve1(weight,profit,n,W));
    }
}
