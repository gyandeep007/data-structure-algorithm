package com.google.competitive.dynamicprograming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WineProblemTest {

    @Test
    void solve() {
        int[] prices = {2,3,5,1,4};
        System.out.println(WineProblem.solve(prices,0,prices.length-1,1));
    }

    @Test
    void solve1() {
        int[] prices = {2,3,5,1,4};
    //    int[] prices = {2,3};
        System.out.println(WineProblem.solve1(prices));
    }

    @Test
    void solve2() {
         int[] prices = {2,3,5,1,4};
     //   int[] prices = {2,3};
        System.out.println(WineProblem.solve2(prices));
    }
}
