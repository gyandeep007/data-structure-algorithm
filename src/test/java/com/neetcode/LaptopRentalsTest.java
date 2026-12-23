package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopRentalsTest {

    @Test
    void solve() {
        int[][] intervals = {
                {0,2},
                {1,4},
                {4,6},
                {0,4},
                {7,8},
                {9,11},
                {3,10}
        };
        System.out.println(LaptopRentals.solve(intervals));
    }

    @Test
    void solve1() {
        int[][] intervals = {
                {0,2},
                {1,4},
                {4,6},
                {0,4},
                {7,8},
                {9,11},
                {3,10}
        };
        System.out.println(LaptopRentals.solve1(intervals));
    }
}
