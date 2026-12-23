package com.neetcode;

public class MaxWaterArea {

    public static int solve(int[] arr){
        int n=arr.length;
        int maxIndex = getMaxIndex(arr);
        int leftMax = arr[0];
        int maxWater=0;
        for (int i=1;i<maxIndex;i++){
            leftMax=Math.max(leftMax,arr[i]);
            maxWater +=( Math.min(leftMax,arr[maxIndex])-arr[i]);

        }

        int rightMax=arr[n-1];
        for (int i=n-2;i>maxIndex;i--){
            rightMax=Math.max(rightMax,arr[i]);
            maxWater+=(Math.min(rightMax,arr[maxIndex])-arr[i]);

        }
        return maxWater;
    }

    public static int getMaxIndex(int[] arr){
        int maxIndex = 0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[maxIndex]){
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}
