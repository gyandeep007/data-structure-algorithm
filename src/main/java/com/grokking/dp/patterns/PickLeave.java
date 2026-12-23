package com.grokking.dp.patterns;

public class PickLeave {

    //bruteforce
    public static int solve1(int[] wt,int[] val,int n,int W){
        if(n==0){
            return 0;
        }
        if(wt[n-1]<=W) {
            return Math.max(
                    solve1(wt, val, n - 1, W),
                    val[n - 1] + solve1(wt, val, n - 1, W - wt[n - 1])
            );
        }else {
            return solve1(wt,val,n-1,W);
        }
    }

    // memoization
    public static int solve2(int[] wt,int[] val,int n,int W,int[][] dp){
        if(n==0){
            return 0;
        }
        if(dp[n][W]!=-1){
            return dp[n][W];
        }

        if(wt[n-1]<=W){
            return dp[n][W] = Math.max(solve2(wt,val,n-1,W,dp),
                                     val[n-1]+ solve2(wt,val,n-1,W-wt[n-1],dp));
        }else {
            return dp[n][W] = solve2(wt,val,n-1,W,dp);
        }
    }

    public static int solve3(int[] wt,int[] val,int n,int W){
        int[][] dp = new int[n+1][W+1];
        for(int i=1;i<=n;i++){
            for (int j=1;j<=W;j++){
                if(wt[i-1]<=j){
                    dp[i][j] = Math.max(dp[i-1][j],val[i-1]+dp[i-1][j-wt[i-1]]);
                }else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }
}
