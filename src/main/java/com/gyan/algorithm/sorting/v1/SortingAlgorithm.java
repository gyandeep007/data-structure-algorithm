package com.gyan.algorithm.sorting.v1;

import com.gyan.util.Utility;

public class SortingAlgorithm {

    //bubble sort
    public static void solve1(int[] arr,int n){
        for (int i = 0; i <n-1 ; i++) {
            boolean swap = false;
            for (int j = 0; j <n-1-i ; j++) {
                if(arr[j] > arr[j+1]){
                    swap(arr,j,j+1);
                    swap=true;
                }
            }
            if(!swap)
                break;
        }
    }

    //select sort
    public static void solve2(int[] arr,int n){
        for (int i = 0; i <n-1 ; i++) {
            int minIndex = i;
            for (int j = i+1; j <n ; j++) {
                if(arr[j]<arr[minIndex])
                    minIndex =j;
            }
            swap(arr,i,minIndex);
        }
    }

    //insertion sort
    public static void solve3(int[] arr,int n){
        for (int i = 1; i <n ; i++) {
            for (int j = i-1; j >=0 ; j--) {
                if(arr[j] > arr[j+1])
                    swap(arr,j,j+1);
            }
        }
    }
    public static void solve3V1(int[] arr){
        int n = arr.length;
        for (int i = 1; i <n ; i++) {
            for (int j = i; j >0 ; j--) {
                if(arr[j]<arr[j-1])
                    swap(arr,j,j-1);
            }
        }
    }

    //merge two sorted array
    public static int[] solve4(int[] arr1,int n,int[] arr2,int m){
        int[] result = new int[n+m];
        int i=0;
        int j=0;
        int k=0;
        while (i<n && j<m){
            if(arr1[i] <= arr2[j]){
                result[k++] = arr1[i++];
            }else
                result[k++]=arr2[j++];
        }
        while (i<n){
            result[k++] = arr1[i++];
        }
        while (j<m){
            result[k++] = arr2[j++];
        }
        return result;
    }

    //merge function of merge sort
    public static void solve5(int[] arr,int low,int mid,int high){
        int n1 = mid-low+1;
        int n2 = high-mid;
        int[] left =new int[n1];
        int[] right =new int[n2];
        for (int i = 0; i <n1 ; i++) {
            left[i] = arr[low+i];
        }
        for (int i = 0; i <n2 ; i++) {
            right[i] = arr[mid+1+i];
        }
        int i=0;
        int j=0;
        int k=low;
        while (i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k++] = left[i++];
            }else
                arr[k++] = right[j++];
        }
        while (i<n1){
            arr[k++] = left[i++];
        }
        while (j<n2){
            arr[k++] = right[j++];
        }
    }

    //merge sort
    public static void solve6(int[] arr,int low,int high){
        if(high>low){
            int mid = low+(high-low)/2;
            solve6(arr,low,mid);
            solve6(arr,mid+1,high);
            solve5(arr,low,mid,high);
        }
    }

    //quick sort
    //partitioning an array
    //1.Lomuto partitioning where last element will be pivot element
    // this will return index of pivot after partitioning
    public static int solve7(int[] arr,int low,int high){
        int i=low-1;
        for (int j = low; j <=high-1 ; j++) {
            if(arr[j] <= arr[high]){
                i++;
                swap(arr,i,j);
            }
        }
        i=i+1;
        swap(arr,i,high);
        return i;
    }

    //2. Hoare's partitioning
    //it is assumed first element will be pivot
    public static int solve8(int[] arr,int low,int high){
        int i = low-1;
        int j = high+1;
        int pivot = arr[low];

        while (true){
            do{
                i++;
            }while (arr[i]<pivot);
            do{
                j--;
            }while (arr[j] >pivot);
            if(i>=j)
                return j;
            swap(arr,i,j);
        }
    }

    //quick sort using lomuto partition
    public static void solve9(int[] arr,int low,int high){
        if(low < high){
            int partition = solve7(arr,low,high);
            solve9(arr,low,partition-1);
            solve9(arr,partition+1,high);
        }
    }
    //quick sort using hoare's partition
    public static void solve10(int[] arr,int low,int high){
        if(low < high){
            int partition = solve8(arr,low,high);
            solve10(arr,low,partition);
            solve10(arr,partition+1,high);
        }
    }

    //separate array two different type of element
    public static void solve11(int[] arr,int low,int high){
        int i = low-1;
        int j = high+1;
        while (true){
            do{
                i++;
            }while (arr[i] <0);
            do{
                j--;
            }while (arr[j] >0);
            if(i>=j)
                return;
            swap(arr,i,j);
        }
    }

    //sort an array three different type of element
    public static void solve12(int[] arr,int n){
        int low = 0;
        int mid = 0;
        int high = n-1;
        while (mid<=high) {
            if (arr[mid] == 0) {
                swap(arr, low, mid);
                low++;
                mid++;
            }else if(arr[mid] == 1){
                mid++;
            }else {
                swap(arr,mid,high);

                high--;
            }
        }
    }

    //merge overlapping interval

    public boolean canMerge(Pair first,Pair second){
        return first.second>= second.first;
    }


    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static class Pair{

        int first;
        int second;

        public Pair(int first,int second){
            this.first = first;
            this.second = second;
        }
        public Pair of(int first,int second){
            return new Pair(first,second);
        }
    }
}
