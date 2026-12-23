package com.grokking.subset;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve() {
        int[] arr={1,2,3};
        System.out.println(Problem.solve(arr));
    }

    @Test
    void findAllSubsets() {
        int[] arr={1,2,3};
        System.out.println(Problem.findAllSubsets(arr));
    }

    @Test
    void permuteStringRec() {
        System.out.println(Problem.permuteStringRec("abc"));
    }

    @Test
    void getKSumSubsets() {
        int[] nums = {1,3,5,21,19,7,2};
        int k=10;
        System.out.println(Problem.getKSumSubsets(nums,k));
    }
    @Test
    void getKSumSubsets1() {
        int[] nums = {1,3};
        int k=4;
        System.out.println(Problem.getKSumSubsets(nums,k));
    }


}
