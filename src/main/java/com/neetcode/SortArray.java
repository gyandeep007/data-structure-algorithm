package com.neetcode;

public class SortArray {
    public static void sort(int[] arr){

        int low =-1;
        for(int i=0;i<arr.length;i++){

            if(arr[i] == 1){
                low++;
               arr[i] = 0;
               arr[low] = 1;

            }

        }
    }

    public static void swap(int[] arr, int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j]=temp;
    }
}
