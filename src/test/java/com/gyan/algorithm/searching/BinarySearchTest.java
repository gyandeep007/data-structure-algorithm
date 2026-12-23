package com.gyan.algorithm.searching;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {

    @Test
    void solve() {
        int[] arr = {4,6,10};
        int key = 7;
        System.out.println("Minimum difference = "+BinarySearch.solve(arr,key));
    }

    @Test
    void solve1() {
        int[] arr = {1,3,8,12,4,2};
        System.out.println(BinarySearch.solve1(arr));
    }

    @Test
    void solve2() {
        int[][] arr = {
                {10,20,30,40},
                {15,25,35,45},
                {27,29,37,48},
                {32,33,39,50}
        };

        System.out.println(BinarySearch.solve2(arr,15));
    }
}
