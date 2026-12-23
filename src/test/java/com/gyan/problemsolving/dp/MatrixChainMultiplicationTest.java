package com.gyan.problemsolving.dp;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixChainMultiplicationTest {

    @Test
    void solve1() {
        int arr[] = {40, 20, 30, 10, 30};
        int start = 1;
        int end = 3;
        int result = MatrixChainMultiplication.solve1(arr, start, end);
        System.out.println(result);
    }

    @Test
    void solve2() {
        int arr[] =  {1, 2, 3, 4, 3};
        int start = 1;
        int end = 4;
        ArrayUtil.fill2DArray(MatrixChainMultiplication.t,-1);
        int result = MatrixChainMultiplication.solve2(arr, start, end);
        System.out.println(result);
    }

    @Test
    void solve3() {
        String s = "abbac";
        System.out.println(MatrixChainMultiplication.solve3(s,0,s.length()-1));
    }
    @Test
    void substringTest(){
        String s = "great";
        System.out.println(s.substring(2,4));
    }

    @Test
    void solve4() {
        String s1 = "great";
        String s2 = "rgeat";
        System.out.println(MatrixChainMultiplication.solve4(s1,s2));

    }

    @Test
    void solve5() {
        System.out.println(MatrixChainMultiplication.solve5(2,10));
    }

    @Test
    void solve11() {
        int[] arr = {2, 1, 3, 4};
        System.out.println(MatrixChainMultiplication.solve11(arr,0,arr.length-1));
    }
}
