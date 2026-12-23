package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShortestCommonSupersequenceTest {

    @Test
    void solve1() {
    String s1 = "ABCBDAB";
    String s2 = "BDCABA";
        System.out.println(ShortestCommonSupersequence.solve1(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void solve2() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        System.out.println(ShortestCommonSupersequence.solve2(s1,s1.length(),s2,s2.length())[s1.length()][s2.length()]);
    }

    @Test
    void printSuperSequence() {
        String s1 = "ABCBDAB";
        String s2 = "BDCABA";
        System.out.println(ShortestCommonSupersequence.printSuperSequence(s1,s1.length(),s2,s2.length()));
    }
}
