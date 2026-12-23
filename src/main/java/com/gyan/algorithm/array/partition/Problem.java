package com.gyan.algorithm.array.partition;

public class Problem {

    //move even to front of array
    //1. using hoare's partition
    public static void solve3(int[] arr, int start, int end) {
        int i = start - 1;
        int j = end + 1;
        while (true) {
            do {
                i++;
            } while (arr[i] % 2 == 0);
            do {
                j--;
            } while (arr[j] % 2 != 0);
            if (i >= j)
                return;
            swap(arr, i, j);
        }
    }

    //2. using lomuto partition
    public static void solve4(int[] arr, int start, int end) {
        int i = -1;
        for (int j = 0; j <= end; j++) {
            if (arr[j] % 2 == 0) {
                i++;
                swap(arr, i, j);
            }
        }
    }

    //move negative element to front of an array
    //1.using hoare's algorithm
    public static void solve5(int[] arr, int start, int end) {
        int i = start - 1;
        int j = end + 1;
        while (true) {
            do {
                i++;
            } while (arr[i] < 0);
            do {
                j--;
            } while (arr[j] > 0);
            if (i >= j)
                return;
            swap(arr, i, j);
        }

    }

    //2. using lumotu partition
    public static void solve6(int[] arr, int start, int end) {
        int i = start - 1;
        for (int j = start; j <= end; j++) {
            if (arr[j] < 0) {
                i++;
                swap(arr, i, j);
            }
        }
    }

    //3-way partition
    public static void solve7(int[] arr, int l, int h) {
        int start = 0;
        int end = arr.length - 1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < l) {

                swap(arr, start, i);
                start++;
            } else if (arr[i] > h) {
                swap(arr, i, end);
                end--;
            }
        }
    }

    //dutch national flag problem


    public static void solve10(int[] arr) {
        int r = 0;
        int w = 0;
        int b = arr.length - 1;
        while (w <= b) {
            if (arr[w] == 1) {
                swap(arr, w, r);
                w++;
                r++;
            } else if (arr[w] == 3) {
                swap(arr, w, b);
                b--;
            } else if (arr[w] == 2)
                w++;
        }
    }

    public static void moveZeroes(int[] nums) {
        int i=0;
        int j = nums.length-1;
        while(true){
            while(nums[i] != 0){
                i++;
            }
            while(nums[j] == 0){
                j--;
            }
            if(i>=j){
                return;
            }
            swap(nums,i,j);
            i++;
            j--;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
