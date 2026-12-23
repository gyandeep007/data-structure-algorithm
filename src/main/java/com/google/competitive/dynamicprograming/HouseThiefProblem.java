package com.google.competitive.dynamicprograming;

public class HouseThiefProblem {
    public static int solve(int[] arr,int n){
        if(n==0)
            return 0;
        if(n==1)
            return arr[n-1];

        return Math.max(arr[n-1]+solve(arr,n-2),solve(arr,n-1) );
    }
}
