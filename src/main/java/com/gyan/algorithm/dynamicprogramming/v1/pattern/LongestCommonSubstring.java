package com.gyan.algorithm.dynamicprogramming.v1.pattern;

public class LongestCommonSubstring {

    public static String solve(String s1,int n1,String s2,int n2){
        int[][] t = new int[n1+1][n2+1];
         int maxLength = 0;
         int index = 0;
        for (int i = 1; i <=n1 ; i++) {
            for (int j = 1; j <= n2; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    t[i][j] = 1 + t[i - 1][j - 1];
                else
                    t[i][j] = 0;
                if (t[i][j] > maxLength) {
                    maxLength = t[i][j];
                    index = i;
                }
            }
        }
        return s1.substring(maxLength-index,index);

    }
}
