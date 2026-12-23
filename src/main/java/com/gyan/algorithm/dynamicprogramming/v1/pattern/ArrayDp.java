package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.Utility;

import java.util.Arrays;

public class ArrayDp {

   //max subarray sum in array
   public static int solve1(int[] arr){
       int maxSum = Integer.MIN_VALUE;
       int currSum = 0;
       for (int i : arr) {
           currSum+=i;
           maxSum = Math.max(maxSum,currSum);
           if(currSum < 0)
               currSum = 0;
       }
       return maxSum;
   }
   //maximum submatrix sum
    public static int solve2(int[][] arr){
       int rows = arr.length;
       int cols = arr[0].length;
       int[][] prefix = new int[rows][cols];

        for (int i = 0; i <rows ; i++) {
            for (int j = 0; j <cols ; j++) {
                if(j==0)
                    prefix[i][j] = arr[i][j];
                else
                    prefix[i][j] = arr[i][j]+prefix[i][j-1];
            }
        }
       int ans = Integer.MIN_VALUE;

        for (int i = 0; i <cols ; i++) {
            for (int j = i; j <cols ; j++) {
                int[] temp = new int[rows];
                for (int k=0;k<rows;k++){
                  int el = 0;
                  if(i==0)
                      el = prefix[k][j];
                  else
                      el = prefix[k][j]-prefix[k][j-1];

                  temp[k]=el;
                }
                ans=Math.max(ans,solve1(temp));
            }
        }
        return ans;
    }

    //min number of jumps
    public static int solve3(int[] arr){
       int n = arr.length;
       int[] jump = new int[n];
       Arrays.fill(jump,Integer.MAX_VALUE);
       jump[0] = 0;
        for (int i = 1; i <n ; i++) {
            for (int j = 0; j <i ; j++) {
                if(j+arr[j] >= i){
                    jump[i] = Math.min(jump[i],jump[j]+1);
                }
            }
        }
        return jump[n-1];
    }

    public static int solve3V1(int[] arr){
        int n = arr.length;
        int jumps = 0;
        int maxReach= arr[0];
        int steps = arr[0];
        for (int i = 1; i <n-1 ; i++) {
            maxReach = Math.max(maxReach,arr[i]+i);
            steps-=1;
            if(steps==0){
                jumps+=1;
                steps=maxReach-i;
            }
        }
        return jumps+1;
    }

    //max subset sum with no adjacent
    public static int solve4V1(int[] arr,int n){
       if(n<=0){
           return 0;
       }

       return Math.max(arr[n-1]+solve4V1(arr,n-2),solve4V1(arr,n-1));
    }
    //adding memoization
    public static int solve4V1(int[] arr,int n,int[] dp){
        if(n<=0){
            return 0;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        return dp[n] =Math.max(arr[n-1]+solve4V1(arr,n-2,dp),solve4V1(arr,n-1,dp));
    }

    //time complexity :O(n)
    //space complexity : O(n)
    public static int solve4V2(int[] arr){
       int n = arr.length;
       int[] dp = new int[n+1];
       dp[0] = 0;
       dp[1] = arr[0];
        for (int i = 2; i <=n ; i++) {
            dp[i] = Math.max(arr[i-1]+dp[i-2],dp[i-1]);
        }
        Utility.printArray(dp);
        return dp[n];
    }
    public static int solve4V3(int[] arr){
        int n = arr.length;

        int first = arr[0];
        int second = Math.max(first,arr[1]);
        for (int i = 2; i <n ; i++) {
           int current = Math.max(first+arr[i],second);
           first=second;
           second=current;
        }

        return Math.max(first,second);
    }
}
