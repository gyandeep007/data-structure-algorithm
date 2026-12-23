package com.gyan.algorithm.dynamicprogramming;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatrixChainMultiplicationTest {

    @Test
    void solve1() {
        int[] arr = {40,20,30,10,30};
      //  int[] arr = {10,30,5,60};
        int result = MatrixChainMultiplication.solve1(arr, 1, 4);
        System.out.println(result);
    }

    @Test
    void solve2() {
        int[] arr = {40,20,30,10,30};
     //   int[] arr = {10,30,5,60};
        for (int i = 1; i < arr.length ; i++) {
            for (int j = 0; j <arr.length ; j++) {
                MatrixChainMultiplication.t[i][j]=-1;
            }
        }
        int result = MatrixChainMultiplication.solve2(arr, 1, arr.length-1);
        System.out.println(result);

        List<Integer> numbers = new ArrayList<>();

    }

    @Test
    void testSolve1() {
    }
}
