package com.grokking.backtracking;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void permutations() {
        List<List<Integer>> output = new ArrayList<>();
        int[] arr = {1,1,2};
        Problem.permutations(arr,0,output);
        System.out.println(output);
    }

    @Test
    void permutations1() {
        String str = "great";
        System.out.println(str.substring(0,1));
    }
}
