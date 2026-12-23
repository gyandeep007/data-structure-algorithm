package com.google.competitive.dynamicprograming;

import com.google.datastructure.arrays.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingSequenceTest {

    @Test
    void solve1() {
        int[] arr = {50,4,10,8,30,100};
        System.out.println(LongestIncreasingSequence.solve1(arr));
    }

    @Test
    void solve2() {
        int[] arr = {50,4,10,8,30,100};
        int[] ints = LongestIncreasingSequence.solve2(arr);
        ArrayUtil.printArray(ints);
    }
}
