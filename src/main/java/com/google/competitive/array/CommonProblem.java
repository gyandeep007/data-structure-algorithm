package com.google.competitive.array;

public class CommonProblem {

    //max difference between two elements
    public static int solve1(int[] arr){
        int max_difference = Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    max_difference=Math.max(max_difference,arr[j]-arr[i]);
                }
            }
        }
        return max_difference;
    }
    public static int solve1V1(int[] arr){
        int n= arr.length;
        int max_diff = Integer.MIN_VALUE;
        int curr_max = arr[n-1];
        for (int i=n-2;i>=0;i--){
            if(arr[i]<curr_max){
                max_diff = Math.max(max_diff,curr_max-arr[i]);
            }
            curr_max = Math.max(curr_max,arr[i]);
        }
        return max_diff;
    }
}
