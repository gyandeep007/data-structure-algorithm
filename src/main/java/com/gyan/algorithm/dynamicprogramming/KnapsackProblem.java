package com.gyan.algorithm.dynamicprogramming;

import com.gyan.algorithm.sorting.SortingUtil;

public class KnapsackProblem {
    static int[][] t;

    public static int knapsack(int[] weights,int[] values,int n,int W){
        t = new int[n+1][W+1];

        for (int i = 0; i <n+1 ; i++) {
            for (int j = 0; j <W+1 ; j++) {
                if(i==0 || j == 0){
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i <n+1 ; i++) {
            for (int j = 1; j <W+1 ; j++) {
                if(weights[i-1] <= j){
                    t[i][j] = Math.max(values[i-1]+t[i-1][j-weights[i-1]],
                                      t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][W];
    }

    public static int findKnapsack(int capacity, int[] weights, int[] values, int n){
        // Write your code here
        int[][] dp  =new int[n+1][capacity+1];
        int[] prev = new int [capacity+1];

        // your code will replace the placeholder return statement below
        for(int i=1;i<=n;i++){
            int[] curr = new int[capacity+1];
            for(int j=1;j<=capacity;j++){
                if(weights[i-1]<=j){
                    //     dp[i][j] = Math.max(dp[i-1][j],values[i-1]+dp[i-1][j-weights[i-1]]);
                    curr[j] = Math.max(prev[j],values[i-1]+prev[j-weights[i-1]]);
                }else{
                    curr[j] = prev[j];
                }
            }
            prev = curr;
        }
        return prev[capacity];

    }


    public static int findTargetSumWays(int[] arr, int T){

        // Write your code here
        int sum=0;
        for(int num:arr){
            sum+=num;
        }
        int target = (sum+T)/2;
        return solve(arr,arr.length,target);

    }

    public static int solve(int[] arr,int n,int target){
        int[] prev = new int[target+1];
        prev[0] = 1;
        for(int i=1;i<=n;i++){
            int[] curr = new int[target+1];
            curr[0] = 1;
            for(int j=1;j<=target;j++){
                if(arr[i-1]<=j){
                    curr[j] = prev[j]+prev[j-arr[i-1]];
                }else{
                    curr[j] = prev[j];
                }
            }
            prev =curr;
        }
        return prev[target];
    }

    public static int findTargetSumWaysV1(int[] arr, int T){
        return findTargetSumWaysV1(arr,arr.length,T);
    }
    public static int findTargetSumWaysV1(int[] arr, int n,int T){
        if(n == 0 && T!=0){
            return 0;
        }
        if(T == 0 && n>=0){
            return 1;
        }

        return (findTargetSumWaysV1(arr,n-1,T+arr[n-1])+findTargetSumWaysV1(arr,n-1,T-arr[n-1]));
    }

    public static void main(String[] args) {
//        int[] weights = {1,2,3,5};
//        int[] values = {1,5,4,8};
//        int n = 4;
//        int W = 6;
        int[] arr = {1,1,1,1};
        int T = 2;
        System.out.println("max profit : "+findTargetSumWaysV1(arr,T));//weights,values,n,W));
        System.out.println("Printing matrix");
//        SortingUtil.print2DArray(t,"item","weight");
    }
}
