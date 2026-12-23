package com.gyan.algorithm.sorting;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void countInversion() {
        int[] arr = {2,4,1,3,5};
        System.out.println(Problem.countInversion(arr,0,arr.length-1));
        ArrayUtil.printArray(arr);
    }
}