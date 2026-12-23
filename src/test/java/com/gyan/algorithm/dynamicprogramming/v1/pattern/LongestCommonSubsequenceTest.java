package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubsequenceTest {

    @Test
    void LCS() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        System.out.println(LongestCommonSubsequence.LCS(s1,s1.length(),s2,s2.length()));

    }

    @Test
    void LCSV2() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        int[][] lcs = LongestCommonSubsequence.LCSV2(s1,s1.length(),s2,s2.length());
        System.out.println(lcs[s1.length()][s2.length()]);
    }

    @Test
    void printLCS() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        System.out.println(LongestCommonSubsequence.printLCS(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void findAllLCS() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        List<String> lcs = new ArrayList<>();
        int[][] LCS = LongestCommonSubsequence.LCSV2(s1,s1.length(),s2,s2.length());
        LongestCommonSubsequence.findAllLCS(s1,s1.length(),s2,s2.length(),"",lcs,LCS);
        System.out.println(lcs);

    }

    @Test
    void LPS() {
        String s1 = "agbcba";
        System.out.println(LongestCommonSubsequence.LPS(s1,s1.length()));
    }

    @Test
    void solve1() {
        String s1 = "aabebcdd";
        System.out.println(LongestCommonSubsequence.solve1(s1,s1.length())[s1.length()][s1.length()]);
    }
}
