package com.neetcode;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SortedSquaredArrayTest {

    @Test
    void solve() {
        int[] arr = {-5,-3,1,2,4};
        int[] result = SortedSquaredArray.solve(arr);
        ArrayUtil.printArray(result);
    }

    @Test
    void solve1() {
        int[] arr = {-7,-5,-4,3,6,8,9};
        int[] result = SortedSquaredArray.solve1(arr);
        ArrayUtil.printArray(result);
    }
}