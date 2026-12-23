package com.gyan.algorithm.sorting;

public class Problem {
    //count inversion
    public static int countInversion(int[] arr,int start,int end){
        int res=0;
        if(start<end){
            int mid = start+(end-start)/2;
            res+=countInversion(arr,start,mid);
            res+=countInversion(arr,mid+1,end);
            res+=mergeAndCount(arr,start,mid,end);
        }
        return res;
    }

    private static int mergeAndCount(int[] arr, int start, int mid, int end) {
        int n1 = mid-start+1;
        int n2 = end-mid;
        int[] left = new int[n1];
        int[] right = new int[n2];
        for(int i=0;i<n1;i++){
            left[i] = arr[i+start];
        }
        for(int j=0;j<n2;j++){
            right[j] = arr[j+mid+1];
        }
        int i=0,j=0,k=start;
        int count=0;
        while (i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k++] = left[i++];
            }else{
                arr[k++] = right[j++];
                count+=n1-i;
            }
        }
        while (i<n1){
            arr[k++]= left[i++];
        }
        while (j<n2){
            arr[k++] = right[j++];
        }
        return count;
    }
}
