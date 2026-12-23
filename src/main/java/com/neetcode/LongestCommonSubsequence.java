package com.neetcode;

import java.util.Arrays;

public class LongestCommonSubsequence {

    static int[][] dp =null;

    public static void initializeDp(int n,int m){
        dp = new int[n+1][m+1];
        for (int i=0;i<=n;i++) {
            Arrays.fill(dp[i],-1);
        }
    }

    public static int solve(String text1,int n1,String text2,int n2){
        if(n1==0 || n2 == 0){
            return 0;
        }

        if(text1.charAt(n1-1)==text2.charAt(n2-1)){
            return 1+solve(text1,n1-1,text2,n2-1);
        }

       return Math.max(
                solve(text1,n1,text2,n2-1),
                solve(text1,n1-1,text2,n2)
        );
    }

    //adding memoization
    public static int solve1(String text1,int n,String text2,int m){
        if(n==0 || m==0){
            return 0;
        }

        if(dp[n][m] !=-1)
            return dp[n][m];

        if(text1.charAt(n-1)==text2.charAt(m-1)){
            return dp[n][m] = 1+solve(text1,n-1,text2,m-1);
        }
        return Math.max(
                solve(text1,n,text2,m-1),
                solve(text1,n-1,text2,m)
        );
    }
}
