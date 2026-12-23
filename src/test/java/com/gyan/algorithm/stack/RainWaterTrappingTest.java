package com.gyan.algorithm.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RainWaterTrappingTest {

    @Test
    void solve1() {

        int[] arr = {3,0,0,2,0,4};
        System.out.println("Maximum water "+RainWaterTrapping.solve1(arr));
    }
}
