package com.google.competitive.greedy.intervals;

import org.junit.jupiter.api.Test;

class IntervalProblemTest {

    @Test
    void solve1() {
        int[][] intervals = {
                {10,15},
                {6,12},
                {14,16},
                {5,13}
        };
        System.out.println(IntervalProblem.solve1(intervals));
    }
}
