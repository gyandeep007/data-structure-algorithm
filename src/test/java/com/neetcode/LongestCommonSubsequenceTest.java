package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubsequenceTest {

    @Test
    void solve() {
        String text1 = "zxvvyzw";
        String text2 = "xkykzpw";
        System.out.println(LongestCommonSubsequence.solve(text1,text1.length(),text2,text2.length()));
    }

    @Test
    void solve1() {

        String text1 = "zxvvyzw";
        String text2 = "xkykzpw";
        LongestCommonSubsequence.initializeDp(text1.length(),text2.length());
        System.out.println(LongestCommonSubsequence.solve1(text1,text1.length(),text2,text2.length()));
    }
}
