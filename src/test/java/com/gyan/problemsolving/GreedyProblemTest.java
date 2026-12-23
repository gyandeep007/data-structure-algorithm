package com.gyan.problemsolving;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreedyProblemTest {

    @Test
    void solve1() {
        int[] coins = {10,5,2,1};
        System.out.println(GreedyProblem.solve1(coins,52));
    }

    @Test
    void testSolve1() {
        int[] coins = {9,6,5,1};
        System.out.println(GreedyProblem.solve1(coins,11));
    }

    @Test
    void solve2() {
        int[] start ={1,3,0,5,8,5};
        int[] end ={2,4,6,7,9,9};
        int n = 6;
        System.out.println(GreedyProblem.solve2(start,end,n));
    }

    @Test
    void solve3() {
        int[] arrivals = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
        int n = 6;
        System.out.println(GreedyProblem.solve3(arrivals,departure,n));
    }

    @Test
    void solve4() {
        int[] arr = {-3,2,3,-2,8,8,6,4,3,3};
        int hp = 10;
        int k=2;
        int n = 10;
        System.out.println(GreedyProblem.solve4(arr,n,hp,k));
    }

    @Test
    void solve5() {
        int[] wt = {81,37,32,88,55,93,45,72};
        int W = 100;
        int B=10;
        int n = 8;
        System.out.println(GreedyProblem.solve5(wt,n,W,B));
    }

    @Test
    void solve6() {
        int[] arrivals = {900,600,700};
        int[] departure = {1000,800,730};
        int n = arrivals.length;
        System.out.println(GreedyProblem.solve6(arrivals,departure,n));
    }

    @Test
    void maxBatches() {
        int[] products = {2,3,1,4,2};
        System.out.println(GreedyProblem.maxBatches(products));
    }
}
