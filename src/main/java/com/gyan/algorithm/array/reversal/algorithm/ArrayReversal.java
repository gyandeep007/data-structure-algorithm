package com.gyan.algorithm.array.reversal.algorithm;

public class ArrayReversal {
    //rotate array using reversal algorithm
    public static void solve11(int[] arr,int start,int end,int d){
        reverse(arr,start,d-1);
        reverse(arr,d,end);
        reverse(arr,start,end);
    }

    public static void reverse(int[] arr,int start,int end){
        while (start<end){
            int temp =arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
