package com.neetcode;

public class FirstDuplicateValue {

    public static int solve(int[] arr){
        for (int i = 0; i <arr.length ; i++) {
            int index = Math.abs(arr[i])-1;
            if(arr[index]<0){
                return Math.abs(arr[i]);
            }
            arr[index] = -arr[index];
        }
        return -1;
    }
}
