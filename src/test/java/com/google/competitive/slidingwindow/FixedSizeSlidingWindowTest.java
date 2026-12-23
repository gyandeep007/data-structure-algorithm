package com.google.competitive.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FixedSizeSlidingWindowTest {

    @Test
    void solve2V1() {
        int[] arr = {1,2,3,1};
        int k=3;
        System.out.println(FixedSizeSlidingWindow.solve2V1(arr,k));
    }
}
