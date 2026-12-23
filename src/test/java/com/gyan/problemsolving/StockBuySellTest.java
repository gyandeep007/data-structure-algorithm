package com.gyan.problemsolving;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StockBuySellTest {

    @Test
    void solve() {
        int[] arr = {1,5,3,8,12};
        int n = arr.length;
        System.out.println(StockBuySell.solve(arr,n));
    }

    @Test
    void solve1() {
        int[] arr = {5,11,3,50,60,90};
        int k = 2;
        System.out.println(StockBuySell.solve1(arr,k));
    }

    @Test
    void solve1V1() {
        int[] arr = {5,11,3,50,60,90};
        int k = 2;
        System.out.println(StockBuySell.solve1V1(arr,k));
    }

    @Test
    void testSolve1V1() {
    }
}
