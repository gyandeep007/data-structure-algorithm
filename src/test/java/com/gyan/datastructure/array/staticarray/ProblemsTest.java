package com.gyan.datastructure.array.staticarray;

import com.gyan.datastructure.array.v1.Problem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemsTest {

    @Test
    void maxSubarraySum() {
        int[] arr= {1,-2,6,-1,3};
        int actual = Problems.maxSubarraySum(arr);
        System.out.println(actual);
    }

    @Test
    void maxSubarraySumV1() {
        int[] arr= {1,-2,6,-1,3};
        int actual = Problems.maxSubarraySumV1(arr);
        System.out.println(actual);
    }

    @Test
    void maxSubarraySumV2() {
        int[] arr= {1,-2,6,-1,3};
        int actual = Problems.maxSubarraySumV2(arr);
        System.out.println(actual);
    }

    @Test
    void maxProfit() {
        int[] price = {7,1,5,3,6,4};
        int maxProfit = Problems.maxProfit(price);
        System.out.println(maxProfit);
    }

    @Test
    void solve13V1() {
        int[] arr = {10,12,14,7,8};
        System.out.println(Problems.solve13V1(arr));
    }

    @Test
    void Solve13V1T2() {
        int[] arr = {10,12,8,4};
        System.out.println(Problems.solve13V1(arr));
    }

    @Test
    void solve13V2() {
        int[] arr = {10,12,8,4};
        System.out.println(Problems.solve13V2(arr));
    }
}
