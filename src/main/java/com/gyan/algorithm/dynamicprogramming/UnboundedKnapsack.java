package com.gyan.algorithm.dynamicprogramming;

public class UnboundedKnapsack {
    static int[][] t;
    //rod cutting problem
    public static int rodCutting(int[] lengths,int[] prices,int n,int N){
        for (int i = 0; i <n+1 ; i++) {
            for (int j = 0; j <N+1 ; j++) {
                if(i == 0 || j == 0){
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i< n+1;i++){
            for (int j = 1; j <N+1 ; j++) {
                if(lengths[i-1] <= j){
                    t[i][j] = Math.max(prices[i-1]+t[i][j-lengths[i-1]],
                                       t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][N];
    }


    //Coin Exchange Problem
      // Maximum number of ways
      // plain recursive solution
      public static int solve1(int[] coins,int n,int sum){
        if(n >= 0 && sum == 0){
            return 1;
        }
        if(n == 0 && sum > 0){
            return 0;
        }

        if(coins[n-1] <= sum){
            return solve1(coins,n,sum-coins[n-1])+solve1(coins,n-1,sum);
        }else {
            return solve1(coins,n-1,sum);
        }
      }
     // using tabulation
      public static int solve2(int[] coins ,int n, int sum){
         t = new int[n+1][sum+1];
          for (int i = 0; i <n+1 ; i++) {
              for (int j = 0; j < sum+1; j++) {
                  if(i >= 0 && j == 0){
                      t[i][j] = 1;
                  }
              }
          }

          for (int i = 1; i <n+1 ; i++) {
              for (int j = 1; j <sum+1 ; j++) {
                  if(coins[i-1] <= j){
                      t[i][j] = t[i][j-coins[i-1]]+t[i-1][j];
                  }else{
                      t[i][j] = t[i-1][j];

                  }
              }
          }
          return t[n][sum];
      }
    public static int solve2V1(int[] coins,int amount){
        int[] prev = new int[amount+1];
        prev[0] = 1;
        for(int i=1;i<=coins.length;i++){
            int[] curr = new int[amount+1];
            curr[0] = 1;
            for(int j=1;j<=amount;j++){
                if(coins[i-1]<=j){
                    curr[j] = prev[j]+prev[j-coins[i-1]];
                }else{
                    curr[j] = prev[j];
                }
            }
            prev = curr;
        }
        return prev[amount];
    }

      // minimum number of coins
     public static int solve3(int[] coins,int n,int sum){
//        if(n>=0 && sum ==0){
//            return 0;
//        }

         if(n == 0 || sum == 0){
             return 0;

         }

         if(coins[n-1] <= sum){
             return 1+solve3(coins,n,sum-coins[n-1]);
         }else {
             return solve3(coins,n-1,sum);
         }
     }
    public static void main(String[] args) {
        int[] coins = {1};
        int sum = 0;
        System.out.println(solve3(coins,coins.length,sum));
    }
}
