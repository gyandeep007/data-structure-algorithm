package com.grokking.slidingwindow;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void findRepeatedDnaSequences() {
        String s = "AAAAAAAAAAAAA";
        System.out.println(Problem.findRepeatedDnaSequences(s));
    }

    @Test
    void testFindRepeatedDnaSequences() {
        String s = "A";
        System.out.println(Problem.findRepeatedDnaSequences(s));
    }

    @Test
    void findMaxSlidingWindow() {
        int[] arr = {9,10,9,-7,-4,-8,2,-6};
        int w=5;
        Arrays.stream(Problem.findMaxSlidingWindow(arr, w)).forEach(i-> System.out.println(i));
    }

    @Test
    void testFindMaxSlidingWindow() {
    }

    @Test
    void minWindowT1() {
        System.out.println(Problem.minWindow("abcdebdde","bde"));
    }
    @Test
    void minWindowT2() {
        System.out.println(Problem.minWindow("ADOBECODEBANC","ABC"));
    }

    @Test
    void minWindow() {
        String result = Problem.minWindow("abcdbebe","bbe");
        System.out.println(result);
    }

    @Test
    void longestRepeatingCharacterReplacement() {
        System.out.println(Problem.longestRepeatingCharacterReplacement("aabccbb",2));
    }
}
//TACGTACGTA, CGTACGTACG, ACGTACGTAC, GTACGTACGT
//CGTACGTACG, TACGTACGTA, ACGTACGTAC, CGTACGTACG, GTACGTACGT
