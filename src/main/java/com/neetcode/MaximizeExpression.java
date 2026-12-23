package com.neetcode;

import java.util.Arrays;

public class MaximizeExpression {

    public static int solve(int[] arr){
        int n=arr.length;
        int[] maxA = new int[n];
        int[] maxAMinusB = new int[n];
        int[] maxAMinusBPlusC = new int[n];
        int[] maxAMinusBPlusCMinusD = new int[n];
        Arrays.fill(maxA,Integer.MIN_VALUE);
        Arrays.fill(maxAMinusB,Integer.MIN_VALUE);
        Arrays.fill(maxAMinusBPlusC,Integer.MIN_VALUE);
        Arrays.fill(maxAMinusBPlusCMinusD,Integer.MIN_VALUE);

        maxA[0] = arr[0];

        for (int i=1;i<n;i++){
            maxA[i] = Math.max(maxA[i-1],arr[i]);
        }
        for (int i=1;i<n;i++){
            maxAMinusB[i] = Math.max(maxAMinusB[i-i],maxA[i-1]-arr[i]);
        }
        for (int i=2;i<n;i++){
            maxAMinusBPlusC[i] = Math.max(maxAMinusBPlusC[i-1],maxAMinusB[i-1]+arr[i]);
        }
        for (int i=3;i<n;i++){
            maxAMinusBPlusCMinusD[i]=Math.max(maxAMinusBPlusCMinusD[i-1],maxAMinusBPlusC[i-1]-arr[i]);
        }
        return maxAMinusBPlusCMinusD[n-1];
    }
}
