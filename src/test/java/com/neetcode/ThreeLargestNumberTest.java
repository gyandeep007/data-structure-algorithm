package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ThreeLargestNumberTest {

    @Test
    void solve() {
        int[] arr = {141,1,17,-7,-17,-27,18,541,8,7,7};
        int[] result = ThreeLargestNumber.solve(arr);
        for (int num:result)
            System.out.println(num);
    }

    @Test
    void solve1() {
        int[] arr = {15, 2, 7, 86, 0, 21, 50};
        int[] result = ThreeLargestNumber.solve(arr);
        for (int num:result)
            System.out.println(num);
    }
}
