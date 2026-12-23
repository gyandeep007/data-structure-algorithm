package com.gyan.algorithm.divideandconquer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemsTest {

    @Test
    void solve1() {
        System.out.println(Problems.solve1(5));
    }

    @Test
    void solve2() {
        System.out.println(Problems.solve2(6));
    }

    @Test
    void solve3() {
        int[] arr = {6,7,1,30,6,2,4};
        int n = arr.length;
        System.out.println(Problems.solve3(arr,n));
    }

    @Test
    void solve4() {
        System.out.println(Problems.solve4("table",0,"tbres",0));
    }

    @Test
    void solve5() {
        int[][] arr={
                {4,7,8,6,4},
                {6,7,3,9,2},
                {3,8,1,2,4},
                {7,1,7,3,7},
                {2,9,8,9,3}
        };
        int[] result = new int[1];
        result[0] = Integer.MAX_VALUE;
        System.out.println( Problems.solve5(arr,arr.length-1,arr[0].length-1));

    }

    @Test
    void solve6() {
        int[][] arr = {
                {4,7,1,6},
                {5,7,3,9},
                {3,2,1,2},
                {7,1,6,3}
        };

        System.out.println(Problems.solve6(arr,arr.length-1,arr[0].length-1,25));
    }
}
