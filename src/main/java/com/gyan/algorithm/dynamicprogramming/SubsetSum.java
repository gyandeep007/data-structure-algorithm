package com.gyan.algorithm.dynamicprogramming;

import com.gyan.algorithm.sorting.SortingUtil;

import java.util.Arrays;

public class SubsetSum {
    static int[][] t ;
    // plain recursive solution
    public static boolean subsetSum(int[] numbers,int n,int sum){

        if(n >= 0 && sum == 0){
            return true;
        }
        if(n == 0  && sum != 0){
            return false;
        }
        if(numbers[n-1] <= sum){

            return  (subsetSum(numbers,n-1,sum - numbers[n-1]) || subsetSum(numbers,n-1,sum));
        }else{
            return subsetSum(numbers,n-1,sum);
        }
    }
    // adding memoization top down approach
    public static boolean subsetSumTopDown(int[] numbers,int n,int sum){
        if(n >= 0 && sum == 0 ){
            return true;
        }
        if(n == 0 && sum > 0){
            return false;
        }
        if(t[n][sum] != -1){
            System.out.println("Returning value from matrix for sum = "+sum+" and number : "+n);
            return  t[n][sum]==1?true:false;
        }
        boolean result = false;
        if(numbers[n-1] <= sum){
            boolean left = subsetSumTopDown(numbers,n-1,sum-numbers[n-1]);
            boolean right = subsetSumTopDown(numbers,n-1,sum);
            result = left || right;
            //result = subsetSumTopDown(numbers,n-1,sum-numbers[n-1]) || subsetSumTopDown(numbers,n-1,sum);
            t[n][sum] = result?1:0;
            return result;
        }else{
            result =  subsetSumTopDown(numbers,n-1,sum);
            t[n][sum] = result?1:0;
            return result;

        }
    }

    //solving subset problem using tabulation bottom up approach
    public static boolean subsetProblemBottomUp(int[] numbers,int n,int sum){
        for (int i = 0; i <n+1 ; i++) {
            for (int j = 0; j < sum+1 ; j++) {
                if(i >= 0 && j == 0){
                    t[i][j] = 1;
                }else if(i==0 && j > 0 ){
                    t[i][j] = 0;
                }
            }
        }
        System.out.println("Matrix Initialization Complete");
        SortingUtil.print2DArray(t,"numbers","sum");
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j < sum+1 ; j++) {
                if(numbers[i-1] <= j){
                    t[i][j] = Math.max(t[i-1][j-numbers[i-1]],t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        System.out.println("Matrix Calculation Complete");
        SortingUtil.print2DArray(t,"numbers","sum");

        return t[n][sum]==1?true:false;
    }

    public static boolean equalSumPartition(int[] numbers,int n){
        int total = 0;
        for (int i:numbers){
            total+=i;
        }
        if(total%2==1)
            return false;
        else
            return subsetProblemBottomUp(numbers,n,total/2);
    }

    //Count of subset in an array with a given sum
    public static int countOfSubsetSum(int[] numbers,int n,int sum){
        for (int i = 0; i <n+1 ; i++) {
            for (int j = 0; j < sum+1 ; j++) {
                if(i >= 0 && j == 0){
                    t[i][j] = 1;
                }else if(i==0 && j > 0){
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i < n+1 ; i++) {
            for (int j = 0; j < sum+1; j++) {
                if(numbers[i-1] <= j){
                    t[i][j] = t[i-1][j-numbers[i-1]]+t[i-1][j];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][sum];
    }

    //find the minimum difference if we divide the given array in two subset
    public static int subsetSumMinDifference(int[] numbers,int n){
        int total = 0;
        for (int i: numbers){
            total += i;
        }
        int sum = total/2;
        t = new int[n+1][sum+1];
        subsetProblemBottomUp(numbers,n,sum);
        int sumExist = -1;
        for (int i = sum; i >=0 ; i--) {
            if(t[n][i] == 1){
                sumExist = i;
                break;
            }
        }
        return total-2*sumExist;
    }

    // count number of subsets with given difference
    public static int countSubsetDiffKV1(int[] numbers,int n,int k){

        int total = 0;
        for (int i: numbers){
            total += i;
        }
        t = new int[n+1][total+1];
        subsetProblemBottomUp(numbers,n,total);
        int count = 0;
        int start = (total/2)+(total%2);
        for (int i = start; i >= k+1 ; i--) {
            if(t[n][i] == 1 && t[n][i-k] == 1 ){
                count++;
            }
        }
        return count;
    }

    public static int countSubsetDiffKV2(int[] numbers,int n,int k){

        int total = 0;
        for (int i: numbers){
            total += i;
        }
        int sum = (k+total)/2;
        t = new int[n+1][total+1];
       return countOfSubsetSum(numbers,n,sum);
        }
    public static void main(String[] args) {
        int[] numbers = {1,1,2,3};
        int k =2;
      //  t = new int[numbers.length+1][sum+1];
       //fill(-1);
     //   SortingUtil.print2DArray(t,"numbers","sum");
        System.out.println("Count of  difference K subset sum : "+countSubsetDiffKV2(numbers,numbers.length,k));
       // SortingUtil.print2DArray(t,"numbers","sum");
    }

    public static void fill(int val){
        for (int i = 0; i <t.length ; i++) {
            for (int j = 0; j <t[0].length ; j++) {
                t[i][j] = val;
            }
        }
    }
}
