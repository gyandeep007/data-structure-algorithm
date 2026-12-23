package com.google.competitive.dynamicprograming;

import com.gyan.problemsolving.ArrayStringProblem;

import java.util.Arrays;

public class LongestIncreasingSequence {

    public static int solve1(int[] arr){
        int n=arr.length;
        int[] lis = new int[n];
        Arrays.fill(lis,1);
        int max = 1;
        for (int i=1;i<n;i++){
            max = lis[i];
            for (int j=0;j<i;j++){
                if(arr[j] < arr[i]){
                    lis[i] = Math.max(lis[i],lis[j]+1);
                }
            }
            max = Math.max(max,lis[i]);
        }
        return max;
    }

    public static int[] solve2(int[] arr){
        int n =arr.length;
        int[] lis = new int[n];
        lis[0] = arr[0];
        int index=0;
        for (int i=1;i<n;i++){
            if(lis[index] < arr[i])
                lis[++index] = arr[i];
            else{
                int newIndex = findIndex(arr,index,arr[i]);
                lis[newIndex] = arr[i];
            }
        }
        return lis;
    }

    private static int findIndex(int[] arr, int end, int key) {

        int start = 0;
        int index = -1;
        while (start<=end){
            int mid = start+end/2;
            if(arr[mid]>=key){
                index=mid;
                start=mid+1;
            }else{
                end = mid-1;
            }
        }
        return index;
    }
}
