package com.neetcode;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution17Test {

    @Test
    void solve1() {
        int[] arr = {141,1,17,-7,-17,-27,18,541,8,7,7};
        ArrayUtil.printArray(arr);
        int[] largestNumber = Solution17.solve1(arr);
        ArrayUtil.printArray(largestNumber);
    }
}