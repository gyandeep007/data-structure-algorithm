package com.neetcode;

import java.util.Arrays;

public class ArrayOfProducts {

    public static int[] solve(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(result,1);
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for (int i=1;i<n;i++){
            left[i] = left[i-1]*arr[i-1];
        }
        for (int i=n-2;i>=0;i--){
            right[i] = right[i+1]*arr[i+1];
        }
        for (int i=0;i<n;i++){
            result[i] = left[i]*right[i];
        }
        return result;
    }

    public static int[] solve2(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        Arrays.fill(result,1);
        int product = arr[0];
        for (int i=1;i<n;i++){
            result[i] = result[i]*product;
            product = product*arr[i];
        }
        product = arr[n-1];
        for (int i=n-2;i>=0;i--){
            result[i] = result[i]*product;
            product=product*arr[i];
        }
        return result;
    }
}
