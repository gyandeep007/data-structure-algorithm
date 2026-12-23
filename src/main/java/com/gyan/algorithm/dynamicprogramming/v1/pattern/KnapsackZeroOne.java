package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;

import static com.gyan.algorithm.dynamicprogramming.v1.Constants.*;

public class KnapsackZeroOne {

    public static int solve1V1(int[] wt,int[] val,int n,int W){
        if(n==0 || W==0)
            return 0;

        if(wt[n-1]<=W){
            return Math.max(solve1V1(wt,val,n-1,W),val[n-1]+solve1V1(wt,val,n-1,W-wt[n-1]));
        }else {
            return solve1V1(wt,val,n-1,W);
        }

    }

    //adding memoization
    public static int solve1V2(int[] wt,int[] val,int n,int W){
        if(n==0 || W==0)
            return 0;
        if(twoD[n][W] != -1){
            return twoD[n][W];
        }
        if(wt[n-1]<=W){
            return twoD[n][W]= Math.max(solve1V2(wt,val,n-1,W),val[n-1]+solve1V2(wt,val,n-1,W-wt[n-1]));
        }else {
            return twoD[n][W]= solve1V2(wt,val,n-1,W);
        }

    }

    //adding bottom up
    public static int solve1V3(int[] wt,int val[],int n,int W){
        int[][] t = new int[n+1][W+1];
        for (int i = 0; i <=n ; i++) {
            for (int j = 0; j <=W ; j++) {
                if(i==0 || j==0)
                    t[i][j] = 0;
            }
        }
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=W ; j++) {
                if(wt[i-1]<=j){
                    t[i][j] = Math.max(t[i-1][j],val[i-1]+t[i-1][j-wt[i-1]]);
                }else {
                    t[i][j] = t[i-1][j];
                }
            }
        }
        Utility.print2DArray(t,"item","capacity");
        return t[n][W];
    }

    //bottom-up space optimized solution
    public static int solve1V4(int[] wt,int[] val,int n,int W){
        int[] prev = new int[W+1];
        for(int i=1;i<=n;i++){
            int[] curr = new int[W+1];
            for(int j=1;j<=W;j++){
                if(wt[i-1]<=j){
                    curr[j] = Math.max(val[i-1]+prev[j-wt[i-1]],prev[j]);
                }else{
                    curr[j] = prev[j];
                }
            }
            prev = curr;
        }
        return prev[W];
    }



    // Given a set of positive integers and an integer k,
    // check if there is any non-empty subset that sums to k
    // Input: A = { 7, 3, 2, 5, 8 } k = 14
    // Output: Subset with the given sum exists Subset { 7, 2, 5 } sums to 14
    public static String solve2V1(int[] arr,int n,int k,String output){
        if(k==0)
            return output;
        if(n==0 && k!=0)
            return null;

        if(arr[n-1]<=k){
            // if left call return the answer we will simply return do not call right
          String left =  solve2V1(arr,n-1,k,output);
        //  String right = solve2V1(arr,n-1,k-arr[n-1],output+arr[n-1]);
          return left !=null?left:solve2V1(arr,n-1,k-arr[n-1],output+arr[n-1]);

        }else{
            return solve2V1(arr,n-1,k,output);
        }
    }

    //if subset sum exist for given array and sum
    public static boolean solve3V1(int[] arr,int n,int sum){
        if(sum == 0 && n>=0)
            return true;
        if(n==0 && sum > 0)
            return false;

        if(arr[n-1]<=sum)
            return solve3V1(arr,n-1,sum)||solve3V1(arr,n-1,sum-arr[n-1]);
        else
            return solve3V1(arr,n-1,sum);
    }
    //adding memoize
    public static boolean solve3V2(int[] arr,int n,int sum){
        if(sum == 0 && n>=0)
            return true;
        if(n==0 && sum > 0)
            return false;

        if(t2[n][sum]){
            return t2[n][sum];
        }

        if(arr[n-1]<=sum)
            return t2[n][sum] =solve3V1(arr,n-1,sum)||solve3V1(arr,n-1,sum-arr[n-1]);
        else
            return t2[n][sum] = solve3V1(arr,n-1,sum);

    }

    //adding tabulation
    public static boolean solve3V3(int[] arr,int n,int sum){
        boolean[][] dp = new boolean[n+1][sum+1];
        for (int i = 0; i <=sum ; i++) {
            dp[0][i] = false;
        }
        for (int i = 0; i <=n ; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=sum ; j++) {
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j]||dp[i-1][j-arr[i-1]];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        Utility.print2DArray(dp,"item","sum");
        return dp[n][sum];
    }

    public static int[][] solve3V4(int[] arr,int n,int sum){
        int[][] dp = new int[n+1][sum+1];
        for (int i = 0; i <=sum ; i++) {
            dp[0][i] = 0;
        }
        for (int i = 0; i <=n ; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=sum ; j++) {
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j]|dp[i-1][j-arr[i-1]];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        Utility.print2DArray(dp,"n","W");
        return dp;
    }

    public static Boolean solve3V5(int arr[], int sum) {
        // code here
        boolean[] prev = new boolean[sum+1];

        int n = arr.length;
        prev[0] = true;

        for(int i=1;i<=n;i++ ){
            boolean[] curr = new boolean[sum+1];
            curr[0] = true;
            for(int j=1;j<=sum;j++){
                if(arr[i-1]<=j){
                    curr[j] = prev[j] || prev[j-arr[i-1]];
                }else{
                    curr[j] = prev[j];
                }
            }
            prev=curr;
            ArrayUtil.printArray(prev);
        }
        return prev[sum];
    }

    //equal sum partition
    public static boolean solve4V1(int[] arr,int n){
        int sum = 0;
        for (int i : arr) {
            sum+=i;
        }
        if(sum%2!=0)
            return false;
        return solve3V3(arr,n,sum/2);
    }

    //count of subset with given sum
    public static int solve5V1(int[] arr,int n,int sum){
        int[][] dp = new int[n+1][sum+1];
        for (int i = 0; i <=sum ; i++) {
            dp[0][i] = 0;
        }
        for (int i = 0; i <=n ; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=sum ; j++) {
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j]+dp[i-1][j-arr[i-1]];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        Utility.print2DArray(dp,"item","sum");
        return dp[n][sum];
    }

    //minimum subset sum difference

    public static int solve6V1(int[] arr,int n){
        int sum=0;
        for (int i : arr) {
            sum+=i;
        }
        int[][] sumMatrix = solve3V4(arr,n,sum);
        int firstPartition =0;
        for (int i = sum/2; i >=0 ; i--) {
            if(sumMatrix[n][i] == 1) {
                firstPartition=  i;
                break;
            }
        }

        return Math.abs(2*firstPartition-sum);
    }
}
