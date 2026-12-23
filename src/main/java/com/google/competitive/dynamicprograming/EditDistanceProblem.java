package com.google.competitive.dynamicprograming;

public class EditDistanceProblem {

    private static int[][] dp;

    public static int solve(String s1,int n,String s2,int m){
        if(n==0)
            return m;
        if(m==0)
            return n;
        if(s1.charAt(n-1)==s2.charAt(m-1))
            return solve(s1,n-1,s2,m-1);

        return 1+Math.min(solve(s1,n,s2,m-1),Math.min(solve(s1,n-1,s2,m),solve(s1,n-1,s2,m-1)));
    }

    public static int solve1(String s1,int n,String s2,int m){
        if(n==0)
            return m;
        if(m==0)
            return n;

        if(dp[n][m] != -1) {
            return dp[n][m];
        }
        if(s1.charAt(n-1) == s2.charAt(m-1)){
            return dp[n-1][m-1] = solve1(s1,n-1,s2,m-1);
        }

        return dp[n][m] = 1+Math.min(solve1(s1,n-1,s2,m-1),
                                   Math.min(solve1(s1,n-1,s2,m),solve1(s1,n,s2,m-1)));
    }
}
