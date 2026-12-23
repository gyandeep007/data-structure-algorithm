package com.google.competitive.dynamicprograming;

import com.google.datastructure.arrays.ArrayUtil;
import com.gyan.util.Utility;

import java.time.Year;

public class  WineProblem {
    public static int[][] dp;
    public static int solve(int[] prices,int start,int end,int multiplier){
        if(start>end)
            return 0;
//        if(start==end)
//            return multiplier*prices[start];

        return Math.max(prices[start]*multiplier+solve(prices,start+1,end,multiplier+1),
                prices[end]*multiplier+solve(prices,start,end-1,multiplier+1));
    }

    public static int solve1(int[] price){
        int n = price.length;
        dp = new int[n][n];
        ArrayUtil.fill2DArray(dp,-1);
        int maxProfit = solve1(price, 0, n-1, 1);
        Utility.print2DArray(dp,"s","e");
        return maxProfit;
    }

    public static int solve1(int[] price,int start,int end,int year){
        if(start>end)
            return 0;

        if(dp[start][end] !=-1)
            return dp[start][end];

        int left_price = price[start]*year+solve1(price,start+1,end, year+1);
        int right_price = price[end]*year+solve1(price,start,end-1, year+1);
        return dp[start][end] = Math.max(left_price,right_price);
    }

    public static int solve2(int[] prices){
        int start=0;
        int end = prices.length-1;
        int n = prices.length;

        int[][] dp = new int[n][n];

        for (int i=n-1;i>=0;i--){
            for (int j = 0; j <n ; j++) {
                int year = n-(j-i);
                if(i==j)
                    dp[i][j] = year*prices[i];
                if(i<j)
                    dp[i][j] = Math.max(prices[i]*year+dp[i+1][j],prices[j]*year+dp[i][j-1]);
            }
        }
        return dp[0][n-1];


    }
}
