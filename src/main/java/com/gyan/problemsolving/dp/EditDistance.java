package com.gyan.problemsolving.dp;

public class EditDistance {
    //minimum number of operation to convert one string into another
    public static int solve1(String s1,int n,String s2,int m){
        if(n==0)
            return m;
        if(m==0)
            return n;

        if(s1.charAt(n-1) == s2.charAt(m-1))
            return solve1(s1,n-1,s2,m-1);
        else
            return 1+Math.min(solve1(s1,n,s2,m-1),Math.min(solve1(s1,n-1,s2,m),solve1(s1,n-1,s2,m-1)));
    }

    //adding dp
    public static int solve2(String s1,int n,String s2,int m){
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i <n+1 ; i++) {
            dp[i][0] = i;
        }
        for (int i = 0; i <m+1 ; i++) {
            dp[0][i] = i;
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <m+1 ; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    dp[i][j] = 1+ Math.min(dp[i-1][j],Math.min(dp[i][j-1],dp[i-1][j-1]));
                }
            }
        }
        return dp[n][m];
    }
}
