package com.leetcode;

import java.util.Arrays;
import java.util.Dictionary;

public class Problem5 {
    //Longest Palindromic Substring


    public static String longestPalindrome(String s) {
        int maxLength = 0;
        String ans = "";
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], true);
        }
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= i; j--) {
                if (i == j) {
                    dp[i][j] = true;
                } else if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1];
                    if (dp[i][j]) {
                        maxLength = j - i + 1;
                        ans = s.substring(i, j + 1);
                    }
                } else {
                    dp[i][j] = false;

                }

            }
        }
        return maxLength == 0 ? String.valueOf(s.charAt(0)) : ans;
    }

    public static void main(String[] args) {

        System.out.println(longestPalindrome("ccc"));
    }
}
