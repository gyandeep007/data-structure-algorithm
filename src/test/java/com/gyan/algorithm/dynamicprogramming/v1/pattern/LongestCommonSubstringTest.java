package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubstringTest {

    @Test
    void solve() {
        String s1 = "ABC";
        String s2 = "BABA";
        System.out.println( LongestCommonSubstring.solve(s1,s1.length(),s2,s2.length()));
    }


}
