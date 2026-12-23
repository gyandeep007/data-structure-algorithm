package com.google.competitive.dynamicprograming;

import java.util.List;

public class CoinChangeProblem {
    private static int MAX_VALUE=100;

    public static int solve(int[] coins,int n, int M, List<Integer> result){
        if(n==0 && M>0)
            return Integer.MAX_VALUE;

        if(M==0)
            return result.size();

        if(coins[n-1]<=M) {
            int exclude = solve(coins, n - 1, M, result);
            result.add(coins[n-1]);
            int include = solve(coins,n,M-coins[n-1],result);
           // result.remove(result.size()-1);
            return Math.min(exclude,include);
        }else{
            return solve(coins,n-1,M,result);
        }

    }


    public static int solve1(int[] nums,int amount){
        int[][] dp = new int[nums.length+1][amount+1];
        for(int i=0;i<nums.length+1;i++){
            for(int j=0;j<amount+1;j++){
                if(i==0)
                    dp[i][j] = MAX_VALUE;
                if(j==0){
                    dp[i][j] = 0;
                }
            }
        }

        for(int i=1;i<nums.length+1;i++){
            for(int j=1;j<amount+1;j++){
                if(nums[i-1]<=j){
                    int include = dp[i][j-nums[i-1]]==MAX_VALUE?MAX_VALUE:dp[i][j-nums[i-1]]+1;
                    int exclude = dp[i-1][j];
                    dp[i][j] = Math.min(include,exclude);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[nums.length][amount];
    }

    //another approach
    public static int solve2(int[] coins,int amount){
       if(amount==0)
           return 0;
        int min=MAX_VALUE;
        for(int i=0;i< coins.length;i++){
            if(amount>=coins[i])
               min=Math.min(min,solve2(coins,amount-coins[i]));

        }
        return min==MAX_VALUE?MAX_VALUE:min+1;
    }

    public static int solve3(int[] coins,int amount){
        int[] dp = new int[amount+1];
        for (int i=1;i<=amount;i++){
            dp[i] = Integer.MAX_VALUE;
            for (int coin:coins){
                if(i-coin>=0 && dp[i-coin] != Integer.MAX_VALUE){
                    dp[i] = Math.min(dp[i],dp[i-coin]+1);
                }
            }
        }
        return dp[amount]==Integer.MAX_VALUE?-1:dp[amount];
    }
}
