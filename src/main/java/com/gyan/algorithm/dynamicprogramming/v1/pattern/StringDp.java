package com.gyan.algorithm.dynamicprogramming.v1.pattern;

public class StringDp {

    //count subsequence
    public static int solve1(String text,int n1,String pattern,int n2){
        if(n1==0||n2==0){
            return n1==n2?1:0;
        }
        if(text.charAt(n1-1)!=pattern.charAt(n2-1)){
            return solve1(text,n1-1,pattern,n2);
        }else{
            return solve1(text,n1-1,pattern,n2-1)+solve1(text,n1-1,pattern,n2);
        }

    }

    public static int solve1V1(String text,String pattern){
        int n = text.length();
        int m=pattern.length();
        int[][] dp = new int[n+1][m+1];
        dp[0][0] = 1;
        for (int i=1;i<n+1;i++){
            for (int j=1;j<m+1;j++){
                if(text.charAt(i-1)!=pattern.charAt(j-1)){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j-1]+dp[i-1][j];
                }
            }
        }
        return dp[n][m];
    }

}
