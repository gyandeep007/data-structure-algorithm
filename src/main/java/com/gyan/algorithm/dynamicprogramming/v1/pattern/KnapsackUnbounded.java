package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.algorithm.dynamicprogramming.v1.Constants;
import com.gyan.util.Utility;

import static com.gyan.algorithm.dynamicprogramming.v1.Constants.*;

public class KnapsackUnbounded {
    //unbounded knapsack
    public static int solve1V1(int[] wt,int[] val,int n,int W){
        int[][] t = new int[n+1][W+1];
        for (int i = 0; i <=W ; i++) {
            t[0][i] = 0;
        }
        for (int i = 0; i <=n ; i++) {
            t[i][0] = 0;
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=W ; j++) {
                if(wt[i-1]<=j){
                    t[i][j] = Math.max(val[i-1]+t[i][j-wt[i-1]],t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][W];
    }

    //rod cutting problem
    //brute force
    public static int solve2V1(int[] price,int n){
        if(n==0)
            return 0;
        int ans = Integer.MIN_VALUE;
        for (int i = 1; i <=n ; i++) {
            int cost = price[i-1]+solve2V1(price,n-i);
            if(cost>ans){
                ans = cost;
            }
        }
        return ans;
    }
     public static int solve2V6(int[] price,int n){
        int[] t = new int[n+1];

         for (int i = 1; i <=n ; i++) {
             int max=0;
             for (int j = 1; j <=i ; j++) {
                 int temp = price[j-1]+t[i-j];
                 max = Math.max(max,temp);
             }
             t[i] = max;
         }
         return t[n];
     }
    //recursive
    public static int solve2V2(int[] price,int n,int L){
        if(n==0 || L == 0)
            return 0;

        if(n<=L){
            return Math.max(price[n-1]+solve2V2(price,n,L-n),solve2V2(price,n-1,L));
        }else {
            return solve2V2(price,n-1,L);
        }
    }
    //adding memoization
    public static int solve2V3(int[] price,int n,int L){
        if(n==0 || L == 0)
            return 0;

        if(twoD[n][L]!=-1){
            return twoD[n][L];
        }
        if(n<=L){
            return twoD[n][L] =Math.max(price[n-1]+solve2V3(price,n,L-n),solve2V3(price,n-1,L));
        }else {
            return twoD[n][L] = solve2V3(price,n-1,L);
        }
    }

    //adding tabulation
    public static int solve2V4(int[] price,int n,int L){
        int[][] t = new int[n+1][L+1];
        for (int i = 0; i <=L ; i++) {
            t[0][i] = 0;
        }
        for (int i = 0; i <=n ; i++) {
            t[i][0] = 0;
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=L ; j++) {
                if(i<=j){
                    t[i][j] = Math.max(price[i-1]+t[i][j-i],t[i-1][j]);
                }else
                    t[i][j] = t[i-1][j];
            }
        }
        return t[n][L];
    }
    //coin change 1
    //Given an unlimited supply of coins of given denominations,
    // find the total number of distinct ways to get the desired change.
    public static int solve3V1(int[] coins,int n,int sum){
        if(sum == 0)
            return 1;
        if(n==0 && sum !=0)
            return 0;

        if(coins[n-1] <= sum)
            return solve3V1(coins,n,sum-coins[n-1])+solve3V1(coins,n-1,sum);
        else
            return solve3V1(coins,n-1,sum);
    }

    //adding memoize
    public static int solve3V2(int[] coins,int n,int sum){
        if(sum == 0)
            return 1;
        if(n==0 && sum !=0)
            return 0;

        if(twoD[n][sum] != -1){
            return twoD[n][sum];
        }

        if(coins[n-1] <= sum)
            return twoD[n][sum] = solve3V2(coins,n-1,sum);
        else
            return twoD[n][sum]= solve3V2(coins,n-1,sum);
    }

    //adding tabulation
    public static int solve3V3(int[] coins,int n,int target){
        int[][] t = new int[n+1][target+1];
        for (int i = 0; i <=n ; i++) {
            for (int j = 0; j <=target ; j++) {
                if(i==0)
                    t[i][j]=0;
                if(j==0)
                    t[i][j]=1;
            }
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=target ; j++) {
                if(coins[i-1] <= j){
                    t[i][j] = t[i][j-coins[i-1]]+t[i-1][j];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        Utility.print2DArray(t,"coins","target");
        return t[n][target];
    }

    //coin change 2
    //Given an unlimited supply of coins of given denominations,
    // find the minimum number of coins needed to get the desired change.
    public static int solve4V1(int[] coins,int n,int sum){
        if(sum == 0)
            return 0;
        if(n==0 && sum !=0)
            return Integer.MAX_VALUE;

        if(coins[n-1] <= sum)
            return Math.min(1+solve4V1(coins,n,sum-coins[n-1]),solve4V1(coins,n-1,sum));
        else
            return solve4V1(coins,n-1,sum);
    }

    //adding memoize
    public static int solve4V2(int[] coins,int n,int sum){
        if(sum == 0)
            return 0;
        if(n==0 && sum !=0)
            return Integer.MAX_VALUE;

        if(twoD[n][sum]!=-1)
            return twoD[n][sum];

        if(coins[n-1] <= sum)
            return twoD[n][sum] = Math.min(1+solve4V2(coins,n,sum-coins[n-1]),solve4V2(coins,n-1,sum));
        else
            return twoD[n][sum] = solve4V2(coins,n-1,sum);
    }

    //adding tabulation
    public static int solve4V3(int[] coins,int n,int sum){
        int[][] t = new int[n+1][sum+1];
        for (int i = 0; i <=n ; i++) {
            for (int j = 0; j <=sum ; j++) {
                if(i==0)
                    t[i][j] = Integer.MAX_VALUE-1;
                if(j==0)
                    t[i][j] = 0;
            }
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=sum ; j++) {
                if(coins[i-1]<=j){
                    t[i][j] = Math.min(1+t[i][j-coins[i-1]],t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][sum];
    }
}
