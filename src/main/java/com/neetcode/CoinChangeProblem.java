package com.neetcode;

import java.util.Arrays;

public class CoinChangeProblem {
   //min coins
    public static int solve(int[] coins,int start,int target,int[] dp){
        if(start== target){
            return 0;
        }

        if(start > target){
           return Integer.MAX_VALUE-1;
        }
        if(dp[start] != -1){
            return dp[start];
        }

        int ans = Integer.MAX_VALUE;
        for (int i=0;i<coins.length;i++){
            if(coins[i]<target) {
                ans = Math.min(ans, solve(coins, start + coins[i], target,dp));
            }
        }
        return dp[start]= ans==Integer.MAX_VALUE?Integer.MAX_VALUE:1+ans;
    }


    public static int solve2(int[] coins,int target){
        int[] dp = new int[target+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i=1;i<target+1;i++){
            for(int coin:coins){
                if(coin<=i && dp[i-coin] != Integer.MAX_VALUE){
                    dp[i] = Math.min(dp[i],1+dp[i-coin]);
                }
            }
        }
        return dp[target]==Integer.MAX_VALUE?-1:dp[target];
    }

    //max number of ways
    public static int solve3(int[] coins,int target){
        int[] count = new int[target+1];
        count[0] = 1;
        for (int x = 1; x <= target; x++) {
            for (int c : coins) {
                if (x-c >= 0) {
                    count[x] += count[x-c];
                }
            }
        }
        return count[target];
    }
}
