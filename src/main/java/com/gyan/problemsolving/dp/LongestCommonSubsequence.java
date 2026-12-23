package com.gyan.problemsolving.dp;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;

public class LongestCommonSubsequence {
    static int[][] t = new int[1000][1000];
    //longest common subsequence
    public static int solve1(String s1,int n,String s2,int m){
        if(n==0 || m == 0)
            return 0;
        if(s1.charAt(n-1) == s2.charAt(m-1))
            return 1+solve1(s1,n-1,s2,m-1);
        else
            return Math.max(solve1(s1,n-1,s2,m),solve1(s1,n,s2,m-1));
    }

    //adding memoization
    public static int solve2(String s1,int n,String s2,int m){
        if(n == 0 || m == 0)
            return 0;

        if(t[n][m] == -1)
            return t[n][m];

        if(s1.charAt(n-1) == s2.charAt(m-1))
            return 1+solve1(s1,n-1,s2,m-1);
        else
            return Math.max(solve2(s1,n-1,s2,m),solve2(s1,n,s2,m-1));
    }

    //adding top down
    public static int solve3(String s1,int n,String s2,int m){
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i <n+1 ; i++) {
             dp[i][0] = 0;
        }
        for (int i = 0; i <m+1 ; i++) {
            dp[0][i] = 0;
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <m+1 ; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1))
                    dp[i][j] = 1+dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
            }
        }
        return dp[n][m];
    }

    //print longest common subsequence
    public static String solve4(String s1,int n,String s2,int m){
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i <n+1 ; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i <m+1 ; i++) {
            dp[0][i] = 0;
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <m+1 ; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1))
                    dp[i][j] = 1+dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
            }
        }
        Utility.print2DArray(dp,"n","m");
        int i=n-1;
        int j=m-1;
        StringBuilder result =new StringBuilder();
        while (i>=0 && j>=0){
            if(s1.charAt(i) == s2.charAt(j)){
                result.append(s1.charAt(i));
                 i--;
                 j--;
            }else{
                if(dp[i-1][j]>= dp[i][j-1])
                    i--;
                else
                    j--;
            }
        }
        return result.toString();
    }

//    //longest common substring
//    public static int solve4(String s1,int n,String s2,int m){
//        if(n==0 || m == 0)
//            return 0;
//        if(s1.charAt(n-1) == s2.charAt(m-1))
//            return 1+solve4(s1,n-1,s2,m-1);
//        else
//            return Math.max(solve4(s1,n-1,s2,m),solve4(s1,n,s2,m-1));
//    }
//
//    public static int solve5(String s1,int n,String s2,int m){
//        int[][] dp = new int[m+1][n+1];
//        int max = -1;
//        for (int i=1; i<=m; i++) {
//            for (int j=1; j<=n; j++) {
//                if (s1.charAt(i-1)==s2.charAt(j-1)) {
//                    dp[i][j] = 1+dp[i-1][j-1];
//                }
//                max = Math.max(dp[i][j], max);
//            }
//        }
//        return max;
//    }
}
