package com.gyan.problemsolving.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariableSizeWindowProblemTest {

    @Test
    void solve1() {
        int[] arr ={ 10, 5, 2, 7, 1, 9 };
        int k = 15;
        System.out.println(VariableSizeWindowProblem.solve1(arr,k));
    }

    @Test
    void solve4() {
        int[] arr = {1,2,3};
        int k=3;
        System.out.println(VariableSizeWindowProblem.solve4(arr,k));
    }

    @Test
    void solve5() {
        int[] arr = {1,1,0,1,1,0,1,1,1,1,0,0};
        int k=3;
        System.out.println(VariableSizeWindowProblem.solve5(arr,k));
    }

    @Test
    void generateAllSubarray() {
        int[] arr = {1,2,3};
        System.out.println(VariableSizeWindowProblem.generateAllSubarrays(arr));
    }
}
