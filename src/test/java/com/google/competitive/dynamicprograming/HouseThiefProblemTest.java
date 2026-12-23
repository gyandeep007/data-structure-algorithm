package com.google.competitive.dynamicprograming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HouseThiefProblemTest {

    @Test
    void solve() {
        int[] arr = {6,7,1,30,8,2,4};
        System.out.println(HouseThiefProblem.solve(arr,arr.length));
    }
}
