package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class NumberInPiTest {

    @Test
    void solve() {
        String s="1234";
      //  System.out.println(Integer.valueOf(s,));
    }

    @Test
    void testSolve() {
        String s = "3141592";

        List<Integer> numbers = Arrays.asList(3141,5,31,2,4159,9,41);
        System.out.println(NumberInPi.solve(s,numbers));
    }

    @Test
    void testSolve1() {
        String s = "92";
        List<Integer> numbers = Arrays.asList(2,9);
        System.out.println(NumberInPi.solve(s,numbers));
    }

    @Test
    void testSolve2() {
        String s = "3141592653589793238462643383279";

        List<String> numbers = Arrays.asList("314159265358979323846","26433","8","3279","314159265","35897932384626433832","79");
        System.out.println(NumberInPi.numbersInPi(s,numbers));
        System.out.println(NumberInPi.count[0]);
    }

    @Test
    void solve3Dp() {
        String s = "3141592653589793238462643383279";
        int[][] dp = new int[s.length()][s.length()];
        for (int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        List<String> numbers = Arrays.asList("314159265358979323846","26433","8","3279","314159265","35897932384626433832","79");
        Set<String> numbersAsSet = new HashSet<>(numbers);
        System.out.println(NumberInPi.solve3Dp(s,0,s.length()-1,numbersAsSet,dp));
        System.out.println(NumberInPi.count[0]);
    }

    @Test
    void numbersInPiV1() {
        String s = "3141592653589793238462643383279";

        Set<String> numbers = new HashSet<>(Arrays.asList("314159265358979323846","26433","8","3279","314159265","35897932384626433832","79"));
        Map<Integer,Integer> cache = new HashMap<>();
        System.out.println(NumberInPi.numbersInPiV1(s,numbers,0,cache));
        System.out.println(NumberInPi.count[0]);
    }
}
