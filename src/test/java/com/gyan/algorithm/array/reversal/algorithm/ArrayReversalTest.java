package com.gyan.algorithm.array.reversal.algorithm;

import com.gyan.datastructure.array.v1.algo.ArrayAlgo;
import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayReversalTest {

    @Test
    void solve11() {
        int[] arr = {1,2,3,4,5,6,7,8,9,20};
        ArrayUtil.printArray(arr);
        ArrayReversal.solve11(arr,0,arr.length-1,5);
        ArrayUtil.printArray(arr);
    }
}