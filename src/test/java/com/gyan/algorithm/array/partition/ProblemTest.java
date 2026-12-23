package com.gyan.algorithm.array.partition;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.Enumeration;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void moveZeroes() {
        int[] arr = {0,1,0,3,12};
        ArrayUtil.printArray(arr);
        Problem.moveZeroes(arr);
        ArrayUtil.printArray(arr);

    }
}