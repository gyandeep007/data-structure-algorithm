package com.gyan.problemsolving.dp;

import java.util.Arrays;

public class UnboundedKnapsack {
    static int[][] t=new int[1000][1000];
    //Rod Cutting
    public static int solve1(int[] price,int n,int length){
        if(n==0 || length == 0)
            return 0;

        if(n <= length){
            return Math.max(price[n-1]+solve1(price,n,length-n),solve1(price,n-1,length));
        }else{
            return solve1(price,n-1,length);
        }
    }
    //adding top down
    public static int solve2(int[] price,int n,int length){
        if(n==0 || length == 0)
            return 0;

        if(t[n][length]!=-1)
            return t[n][length];

        if(n<=length){
            return t[n][length] = Math.max(price[n-1]+solve2(price,n,length-n),
                    solve2(price,n-1,length));
        }else{
            return t[n][length] = solve2(price,n-1,length);
        }

    }

    //adding bottom up
    public static int solve3(int[] price,int n,int length){
        int[][] dp = new int[n+1][length+1];
        for (int i = 0; i <length+1 ; i++) {
            dp[0][i] = 0;
        }
        for (int i = 0; i <n+1 ; i++) {
            dp[i][0] = 0;
        }
        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <length+1 ; j++) {
                if(i<=j){
                    dp[i][j] = Math.max(price[i-1]+dp[i][j-i], dp[i-1][j]);
            }else {
                    dp[i][j] = dp[i-1][j];
                }
        }
        }
        return dp[n][length];
    }

    //Coin Change – Count Ways to Make Sum
    public static int solve4(int[] coins,int n,int sum){
        if(n==0 && sum >0)
            return 0;
        if(n >= 0 && sum == 0)
            return 1;

        if(coins[n-1] <= sum){
            return solve4(coins,n,sum-coins[n-1])+solve4(coins,n-1,sum);
        }else{
            return solve4(coins,n-1,sum);
        }
    }
    //adding top down
    public static int solve5(int[] coins,int n,int sum){
        if(n==0 && sum >0)
            return 0;
        if(n >= 0 && sum == 0)
            return 1;

        if(t[n][sum] != -1)
            return t[n][sum];
        if(coins[n-1] <= sum){
            return t[n][sum] = solve5(coins,n,sum-coins[n-1])+solve5(coins,n-1,sum);
        }else{
            return t[n][sum] = solve5(coins,n-1,sum);
        }
    }

    //adding bottom up
    public static int solve6(int[] coins,int n,int sum){
        int[][] dp = new int[n+1][sum+1];
        for (int i = 0; i <sum+1 ; i++) {
            dp[0][i] = 0;
        }
        for (int i = 0; i <n+1 ; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <sum+1 ; j++) {
                if(coins[i-1]<=j){
                    dp[i][j] = dp[i][j-coins[i-1]]+dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }

    //coin change-minimum number of coins
    public static int solve7(int[] coins,int n,int sum){
        int[][] dp = new int[n+1][sum+1];

        for (int i = 0; i <n+1 ; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i <sum+1 ; i++) {
            dp[0][i] = Integer.MAX_VALUE-1;
        }
        for (int i = 1; i <sum+1 ; i++) {
            if(i % coins[0] == 0){
                dp[1][i] = i/coins[0];
            }else {
                dp[1][i] = Integer.MAX_VALUE-1;
            }
        }

        for (int i = 2; i <n+1 ; i++) {
            for (int j = 1; j <sum+1 ; j++) {
                if(coins[i-1] <= j){
                    dp[i][j] = Math.min(1+dp[i][j-coins[i-1]],dp[i-1][j]);
                }else{
                    dp[i][j] = dp[i-1][j];
                }


            }
        }
        return dp[n][sum];
    }

    //another approach to minimum coins
    public static int solve8(int[] coins ,int n, int sum){
        if(sum == 0)
            return 0;
        int res = Integer.MAX_VALUE;
        for (int i = 0; i <n ; i++) {
            if(coins[i] <= sum){
                int sub_res = 1+solve8(coins,n,sum-coins[i]);
                if(sub_res != Integer.MAX_VALUE)
                    res = Math.min(res,sub_res);
            }
        }
        return res;

    }
    //adding bottom up approach
    public static int solve8V1(int[] coins,int amount){
        int[] dp = new int[amount+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        //dp[i] will contains minimum number of coins required to give i amount
        for (int i=1;i<=amount;i++){
            for (int coin:coins){
                if(coin<=i && dp[i-coin] != Integer.MAX_VALUE){
                    dp[i] = Math.min(dp[i],1+dp[i-coin]);
                }
            }
        }
        return dp[amount]==Integer.MAX_VALUE?-1:dp[amount];
    }

  //minimum jumps to reach an end of array
    public static int solve9(int[] arr,int n){
        if(n==1)
            return 0;
        int res = Integer.MAX_VALUE;
        for (int i = 0; i <n-1 ; i++) {
            if(i+arr[i] >= n-1){
                int sub = 1 + solve9(arr,i+1);
                if(sub != Integer.MAX_VALUE)
                    res = Math.min(res,sub);
            }
        }
        return res;

    }

    public static int solve9V1(int[] arr,int i){
        if(i==arr.length-1)
            return 0;

        int ans = Integer.MAX_VALUE;
        for (int j = 1; j <=arr[i] ; j++) {
            if(i+j>= arr.length-1) {
                int temp = 1 + solve9V1(arr, i + j);
                if(temp!=Integer.MAX_VALUE){
                ans = Math.min(ans, 1+temp);}
            }
        }
        return ans;
    }

    public static int solve9V2(int[] arr,int n){
        int[] jumps = new int[n];
        Arrays.fill(jumps,Integer.MAX_VALUE);
        jumps[0]=0;
        for (int i=0;i<n-1;i++){
            for (int j=i+1;j<=i+arr[i];j++){
                if(j<n) {
                    jumps[j] = Math.min(jumps[j], 1 + jumps[i]);
                }
            }
        }
        return jumps[n-1];
    }


    public static int solve(int[] arr,int n){
        int[] jumps = new int[n];
        Arrays.fill(jumps,Integer.MAX_VALUE);
        jumps[0]=0;
        for (int i=1;i<n;i++){
            for (int j=0;j<i;j++){
                if(j+arr[j]>=i){
                    jumps[i] = Math.min(jumps[i],1+jumps[j]);
                }
            }
        }
        return jumps[n-1];
    }

}
