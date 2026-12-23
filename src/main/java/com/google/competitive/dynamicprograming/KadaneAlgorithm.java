package com.google.competitive.dynamicprograming;

public class KadaneAlgorithm {

    //find maximum sum subarray O(n^3)
    public static int solve1(int[] arr){
        int maxSoFar=Integer.MIN_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i; j <arr.length ; j++) {
                int sum=0;
                for (int k = i; k <=j ; k++) {
                    sum+=arr[k];
                }
                maxSoFar = Math.max(maxSoFar,sum);
            }
        }
        return maxSoFar;
    }

    //O(n^2)
    public static int solve2(int[] arr){
        int maxSoFar = Integer.MIN_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            int sum=0;
            for (int j = i; j <arr.length ; j++) {
                sum+=arr[j];
                maxSoFar=Math.max(maxSoFar,sum);
            }
        }
        return maxSoFar;
    }

    //O(n) kadane's algorithm
    public static int solve3(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int currSum=0;
        for (int i = 0; i <arr.length ; i++) {
            currSum = Math.max(currSum+arr[i],arr[i]);
            maxSum = Math.max(maxSum,currSum);
        }
        return maxSum;
    }
}
