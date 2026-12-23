package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.algorithm.dynamicprogramming.v1.Constants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KnapsackZeroOneTest {

    @Test
    void solve1V3() {
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        int W = 7;
        System.out.println(KnapsackZeroOne.solve1V3(wt,val,4,W));
    }

    @Test
    void solve1V4() {
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        int W = 7;
        System.out.println(KnapsackZeroOne.solve1V4(wt,val,4,W));
    }

    @Test
    void solve2V1() {
        int[] arr = { 7, 3, 2, 5, 8 };
        int k = 14;
        System.out.println(KnapsackZeroOne.solve2V1(arr,arr.length,k,""));
    }

    @Test
    void operatorTest(){
        System.out.println(m1()||m2());
    }

    public boolean m1(){
        System.out.println("inside m1");
        return true;
    }
    public boolean m2(){
        System.out.println("inside m2");
        return false;
    }

    @Test
    void solve3V1() {
        int[] arr = { 7, 3, 2, 5, 8 };
        int k = 19;
        System.out.println(KnapsackZeroOne.solve3V1(arr,arr.length,k));
    }

    @Test
    void solve3V2() {
        int[] arr = { 7, 3, 2, 5, 8 };
        int k = 14;
        boolean[][] t2 = Constants.getT2(arr.length, k);
        System.out.println(KnapsackZeroOne.solve3V2(arr,arr.length,k));
    }

    @Test
    void solve3V3() {
        int[] arr = { 7, 3, 2, 5, 8 };
        int k = 9;
        System.out.println(KnapsackZeroOne.solve3V3(arr,arr.length,k));
    }

    @Test
    void solve4V1() {
        int[] arr = { 7, 3, 2, 4, 8 };
        System.out.println(KnapsackZeroOne.solve4V1(arr,arr.length));
    }

    @Test
    void solve5V1() {
        int[] arr = { 2,3,5,6,8,10 };
        int sum = 10;
        System.out.println(KnapsackZeroOne.solve5V1(arr,arr.length,10 ));
    }


    @Test
    void testSolve3V3() {
        int[] arr = {1,6,11,5};
        int sum = 23;
        System.out.println(KnapsackZeroOne.solve3V4(arr,arr.length,sum));
    }

    @Test
    void test(){
        System.out.println(1&0);
    }

    @Test
    void solve6V1() {
        int[] arr={1,6,11,5};
        System.out.println(KnapsackZeroOne.solve6V1(arr,arr.length));
    }


    @Test
    void solve3V3T1() {
        int[] arr = {6 ,6 ,6 ,3 ,8};
        int n=arr.length;
        int k=16;
        System.out.println(KnapsackZeroOne.solve3V3(arr,n,k));
    }

    @Test
    void solve3V5() {
        int[] arr = {6 ,6 ,6 ,3 ,8};
        int n=arr.length;
        int k=16;
        System.out.println(KnapsackZeroOne.solve3V5(arr,k));
    }
}
