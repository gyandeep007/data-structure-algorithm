package com.google.competitive.array;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubArrayProblemTest {

    @Test
    void solve1() {
        int[] arr = {1,2,3};
        int count = SubArrayProblem.solve1(arr,3);
        assertEquals(2,count);
    }
    @Test
    void solve1T1() {
        int[] arr = {9,-9,2,3,4};
        int count = SubArrayProblem.solve1(arr,9);
        assertEquals(3,count);
    }

    @Test
    void solve1V1() {
        int[] arr = {9,-9,2,3,4};
        int count = SubArrayProblem.solve1V1(arr,9);
        assertEquals(3,count);
    }
}
