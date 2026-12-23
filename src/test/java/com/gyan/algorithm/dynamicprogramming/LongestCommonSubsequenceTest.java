package com.gyan.algorithm.dynamicprogramming;

import com.gyan.algorithm.AlgorithmUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubsequenceTest {


    @Test
    void solve5() {
        String input1 ="acbcf";
        String input2 = "abcdaf";
        LongestCommonSubsequence.t = new int[input1.length()+1][input2.length()+1];
        System.out.println(LongestCommonSubsequence.solve5(input1,input2,input1.length(),input2.length()));
    }
}
