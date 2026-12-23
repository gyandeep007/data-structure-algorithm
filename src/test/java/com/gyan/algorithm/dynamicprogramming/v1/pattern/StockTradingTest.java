package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StockTradingTest {



    @Test
    void testSolve1V1() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum profit: " + StockTrading.solve1V1(prices));  // Output: 5
    }

    @Test
    void testSolve1V2() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum profit: " + StockTrading.solve1V2(prices));  // Output: 5
    }

    @Test
    void testSolve1V3() {
        int[] prices = {1, 3, 2, 8, 4, 9};
        int fee = 2;
        System.out.println("Maximum profit: " + StockTrading.solve1V3(prices, fee));  // Output: 8

        }


    @Test
    void solve1V11() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum profit: " + StockTrading.solve1V1(prices));  // Output: 5
    }
}
