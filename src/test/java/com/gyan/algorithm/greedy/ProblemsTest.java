package com.gyan.algorithm.greedy;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProblemsTest {





    @Test
    void minAbsoluteValue() {
        int[] arr1= {4,1,8,7};
        int[] arr2= {2,3,6,5};
        int actual = Problems.minAbsoluteValue(arr1, arr2);
        assertEquals(6,actual);
    }



    @Test
    void minCost() {
        int[] horizontalCost = {4,1,2};
        int[] verticalCost = {2,1,3,1,4};
        int actual = Problems.minCost(horizontalCost, verticalCost);
        System.out.println(actual);

    }

    @Test
    void solve1() {
        int[][] activities = {
                {0,6},
                {3,4},
                {1,2},
                {5,8},
                {5,7},
                {8,9},
        };
        System.out.println(Problems.solve1(activities));
    }

    @Test
    void solve2() {
        int[] coins = {5,2,1,20,10,50,1000,500,100};
        int sum = 999;
        System.out.println(Problems.solve2(coins,sum));
    }

    @Test
    void sort(){
        int[][] arr = {
                {20,100},
                {30,120},
                {10,60}
        };
        Utility.print2DArray(arr,"i","j");
        Arrays.sort(arr, Comparator.comparingInt(num->num[0]));
        System.out.println("\n after sorting \n");
        Utility.print2DArray(arr,"i","j");

    }

    @Test
    void solve3() {
        int[] weight = {20,30,10};
        int[] value = {100,120,60};
        System.out.println(Problems.solve3(weight,value,50));
    }


    @Test
    void testSolve3() {
        int[][] arr = {
                {20,100},
                {30,120},
                {10,60}
        };
        System.out.println(Problems.solve3(arr,50));
    }

    @Test
    void solve4() {
        int[][] intervals = {
                {1,2},{3,5},{4,7},{6,8},{9,10}
        };
        int[][] output = Problems.solve4(intervals);
        Utility.print2DArray(output,"","");
    }

    @Test
    void findPlatform() {
        int[] arr = {1000,1200};
        int[] dep = {1800,1600};
        System.out.println(Problems.findPlatform(arr,dep));
    }

//    @Test
//    void findPlatformV1() {
//        int[] arr = {1000,1200};
//        int[] dep = {1800,1600};
//        System.out.println(Problems.findPlatformV1(arr,dep));
//    }
//
//
//    @Test
//    void testFindPlatformV1() {
//        int[] arr ={900,945,955,1100,1500,1800};
//        int[] dep={920,1200,1130,1150,1900,2000};
//        System.out.println(Problems.findPlatformV1(arr,dep));
//    }



    @Test
    void findPlatformV2() {
//        int[] arr = {646, 1812, 1953, 1859, 46, 1935, 1624, 617, 1645, 628};
//
//        int[] dep = {805, 2200, 2106, 2333, 1554, 2047, 2020, 1900, 2048, 2351};
//        int[] arr = {0,1,4,0,7,9,3};
//        int[] dep = {2,4,6,4,8,11,10};
//        System.out.println(Problems.findPlatformV2(arr,dep));
    }

    @Test
    void isOverlap() {
        int[] interval1 = {1,3};
        int[] interval2 = {3,5};
        System.out.println(Problems.isOverlap(interval1,interval2));
    }

    @Test
    void solve6() {
        int[] arr = {1,3,5,3,1,4};
        System.out.println(Problems.solve6(arr,3));
    }
}
