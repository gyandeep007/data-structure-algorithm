package com.neetcode;

import java.util.Arrays;

public class Solution10 {
    public static int solve1(int[] arr){
        Arrays.sort(arr);
        int minimumWaitingTime=0;
        int length=arr.length-1;
        for (int num:arr){
            minimumWaitingTime+=num*length;
            length--;
        }
        return minimumWaitingTime;
    }
}
