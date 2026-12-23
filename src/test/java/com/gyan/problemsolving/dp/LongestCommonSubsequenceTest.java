package com.gyan.problemsolving.dp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubsequenceTest {

    @Test
    void solve1() {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        System.out.println(LongestCommonSubsequence.solve1(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void solve2() {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        System.out.println(LongestCommonSubsequence.solve1(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void solve3() {
      String s1 = "ABC";
      String s2 = "ACD";
        System.out.println(LongestCommonSubsequence.solve3(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void solve4() {
        String s1 = "abcdxyz";
        String s2 = "xyzabcd";
        System.out.println(LongestCommonSubsequence.solve4(s1,s1.length(),s2,s2.length()));
    }

//    @Test
//    void solve5() {
//        String s1 = "abcdxyz";
//        String s2 = "xyzabcd";
//        System.out.println(LongestCommonSubsequence.solve5(s1,s1.length(),s2,s2.length()));
//    }

    @Test
    void testSolve4() {
        String s1 = "abcdxyz";
        String s2 = "xyzabcd";
        System.out.println(LongestCommonSubsequence.solve4(s1,s1.length(),s2,s2.length()));
    }
}
