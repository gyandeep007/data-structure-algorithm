package com.gyan.problemsolving.dp;

import java.util.Arrays;

public class Problem {

    public static int solve1(int[] arr,int n){
        if(n<=0)
            return 0;

        return Math.max(arr[n-1]+solve1(arr,n-2),solve1(arr,n-1));
    }

    //adding dp
    public static int solve2(int[] arr,int n){
        int[] dp = new int[n];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0],arr[1]);

        for (int i = 2; i <n ; i++) {
            dp[i] = Math.max(arr[i]+dp[i-2],dp[i-1]);
        }
        return dp[n-1];
    }


    public  static int minJumps(int[] arr) {
        // code here
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp,Integer.MAX_VALUE);

        dp[0] = 0;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(dp[j] != Integer.MAX_VALUE && j+arr[j]>=i){
                    dp[i] = Math.min(dp[i],1+dp[j]);
                }
            }
        }
        return dp[n-1] == Integer.MAX_VALUE?-1:dp[n-1] ;
    }
}
