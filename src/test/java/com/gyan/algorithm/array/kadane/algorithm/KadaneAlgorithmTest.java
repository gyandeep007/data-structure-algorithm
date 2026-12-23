package com.gyan.algorithm.array.kadane.algorithm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KadaneAlgorithmTest {

    @Test
    void solveV3T1() {
        int[] arr = {5,-2,3,4};
        System.out.println(KadaneAlgorithm.solveV3(arr));
    }
    @Test
    void solveV3T2() {
        int[] arr = {8,-4,3,-5,4};
        System.out.println(KadaneAlgorithm.solveV3(arr));
    }
    @Test
    void solveV3T3() {
        int[] arr = {3,-4,5,6,-8,7};
        System.out.println(KadaneAlgorithm.solveV3(arr));
    }
}