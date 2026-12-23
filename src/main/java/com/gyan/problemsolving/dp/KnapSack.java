package com.gyan.problemsolving.dp;

public class  KnapSack {
    //0/1 knapsack
    static int[][] t = new int[1001][1001];
    static boolean[][] t1 = new boolean[1001][1001];
    public static int solve1(int[] wt,int[] val,int n,int W){
        if(n==0 || W==0)
            return 0;

        if(wt[n-1] <= W){
            return Math.max(solve1(wt,val,n-1,W-wt[n-1])+val[n-1],
                             solve1(wt,val,n-1,W));
        }else{
            return solve1(wt,val,n-1,W);
        }

    }

    //adding top down
    public static int solve2(int[] wt,int[] val,int n,int W){
        if(n==0 || W== 0)
            return 0;

        if(t[n][W] != -1)
            return t[n][W];

        if(wt[n-1] <= W){
            return t[n][W] = Math.max(solve2(wt,val,n-1,W-wt[n-1])+val[n-1],
                                          solve2(wt,val,n-1,W));
        }else{
            return t[n][W] = solve2(wt,val,n-1,W);
        }

    }
    //adding bottom up
    public static int solve3(int[] wt,int[] val,int n,int W){
        int[][] t = new int[n+1][W+1];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <W ; j++) {
                if(i == 0 || j==0)
                    t[i][j] = 0;
            }
        }
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=W ; j++) {
                if(wt[i-1] <= j){
                    t[i][j] = Math.max(val[i-1]+t[i-1][j-wt[i-1]],t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][W];
    }

    //subset sum
    //given a set of non-negative integers and a value sum, the task is to check if there is a subset of
    // given set whose sum is equal to given sum
    public static boolean solve4(int[] arr,int n,int sum,String output){
        if(n>=0 && sum == 0) {
            System.out.println(output);
            return true;
        }
        if(n==0 && sum > 0) {
            return false;
        }

        if(arr[n-1] <= sum){
            return  solve4(arr,n-1,sum-arr[n-1],output+""+n) ||solve4(arr,n-1,sum,output) ;
        }else{
            return solve4(arr,n-1,sum,output);
        }
    }

    //adding memoization
    public static boolean solve5(int[] arr,int n,int sum){
        if(n>=0 && sum == 0)
            return true;
        if(n==0 && sum > 0)
            return false;
        if(t[n][sum] != -1){
            return t[n][sum]==1?true:false;
        }

        boolean result;
        if(arr[n-1] <= sum){
            result = solve5(arr, n - 1, sum - arr[n - 1]) || solve5(arr, n - 1, sum);
        }else {
            result = solve5(arr, n - 1, sum);
        }
        t[n][sum] = result?1:0;
        return result;
    }

    //adding bottom up to subset sum
    public static boolean solve6(int[] arr,int n,int sum){
        int[][] dp = sumMatrix(arr,n,sum);
        return dp[n][sum]==1?true:false;
    }

    public static int[][] sumMatrix(int[] arr,int n,int sum){
        int[][] dp = new int[n+1][sum+1];
        for (int i = 0; i <n+1 ; i++) {
            for (int j = 0; j <sum+1 ; j++) {
                if(i >= 0 && j==0)
                    dp[i][j] = 1;
                else if(i==0 && j >0)
                    dp[i][j] = 0;
            }
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <sum+1 ; j++) {
                if(arr[i-1] <= j){
                    dp[i][j] = Math.max(dp[i-1][j-arr[i-1]],dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp;
    }

    //Partition a set into two subsets such that the difference of subset sums is minimum
    public static int solve7(int[] arr,int n){
        int sum = 0;
        for (int i:arr
             ) {
          sum+=i;
        }
        int[][] dp = sumMatrix(arr,n,sum);

        int firstPartition = -1;
        for (int i = sum/2; i >=0 ; i--) {
            if(dp[n-1][i] == 1){
                firstPartition = i;
                break;
            }
        }
        int secondPartition = sum-firstPartition;
        return Math.abs(firstPartition-secondPartition);
     }
    //Count of Subsets with given Difference
     public static int solve8(int[] arr,int n,int diff){
        int total = 0;
         for (int i:arr
              ) {
             total+=i;
         }
         int sum = (total+diff)/2;

         int[][] dp = new int[n+1][sum+1];
         for (int i = 0; i <n+1 ; i++) {
             for (int j = 0; j <sum+1 ; j++) {
                 if(i >= 0 && j==0)
                     dp[i][j] = 1;
                 else if(i==0 && j >0)
                     dp[i][j] = 0;
             }
         }

         for (int i = 1; i <n+1 ; i++) {
             for (int j = 1; j <sum+1 ; j++) {
                 if(arr[i-1] <= j){
                     dp[i][j] = dp[i-1][j-arr[i-1]]+dp[i-1][j];
                 } else {
                     dp[i][j] = dp[i-1][j];
                 }
             }
         }
         return dp[n][sum];
     }

}
