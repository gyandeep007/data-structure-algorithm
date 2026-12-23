package com.google.competitive.array;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommonProblemTest {

    @Test
    void solve1() {
        int[] arr = {1000,2,3,10,6,4,8,1};
        assertEquals(8,CommonProblem.solve1(arr));
    }

    @Test
    void solve1V1() {
        int[] arr = {1000,2,3,10,6,4,8,1};
        assertEquals(8,CommonProblem.solve1V1(arr));
    }
}
