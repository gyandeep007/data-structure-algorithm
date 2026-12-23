package com.neetcode;

public class SortedSquaredArray {
    public static int[] solve(int[] arr){
        int index = findIndex(arr);
        int i = index;
        int j=index-1;
        int[] result = new int[arr.length];
        int k=0;
        while (i<arr.length && j>=0){
            if(Math.abs(arr[i])<Math.abs(arr[j])){
                result[k++] = arr[i]*arr[i];
                i++;
            }else{
                result[k++] = arr[j]*arr[j];
                j--;
            }
        }
        while (i< arr.length){
            result[k++] = arr[i]*arr[i];
            i++;
        }
        while (j>=0){
            result[k++] = arr[j]*arr[j];
            j--;
        }
        return result;
    }

    public static int findIndex(int[] arr){
        int start=0;
        int end = arr.length-1;
        int index = -1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]>0){
                index=mid;
                end = mid-1;
            }else {
                start=mid+1;
            }
        }
        return index;
    }

    //more efficient
    public static int[] solve1(int[] arr){
        int i=0;
        int j= arr.length-1;
        int[] result = new int[arr.length];
        int k = arr.length-1;
        while (i<=j){
            if(Math.abs(arr[i])>=Math.abs(arr[j])){
                result[k--] = arr[i]*arr[i];
                i++;
            }else{
                result[k--] = arr[j]*arr[j];
              j--;
            }
        }
        return result;
    }
}
