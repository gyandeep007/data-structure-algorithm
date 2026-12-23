package com.gyan.datastructure.array.v1.algo;

import com.gyan.util.ArrayUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class ArrayAlgo {

    public static int solve1(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low - 1;
        int j = high + 1;
        while (true) {
            do {
                i++;
            } while (arr[i] < pivot);
            do {
                j--;
            } while (arr[j] > pivot);
            if (i >= j)
                return j;
            ArrayUtil.swap(arr, i, j);
        }

    }

    public static int solve2(int[] arr, int start, int end) {
        int pivot = arr[end];
        int i = -1;
        for (int j = 0; j < end; j++) {
            if (arr[j] < pivot) {
                i++;
                ArrayUtil.swap(arr, i, j);
            }
        }
        ArrayUtil.swap(arr, i + 1, end);
        return i + 1;
    }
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
            ArrayUtil.swap(arr, i, j);
        }
    }

    //2. using lomuto partition
    public static void solve4(int[] arr, int start, int end) {
        int i = -1;
        for (int j = 0; j <= end; j++) {
            if (arr[j] % 2 == 0) {
                i++;
                ArrayUtil.swap(arr, i, j);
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
            ArrayUtil.swap(arr, i, j);
        }

    }

    //2. using lumotu partition
    public static void solve6(int[] arr, int start, int end) {
        int i = start - 1;
        for (int j = start; j <= end; j++) {
            if (arr[j] < 0) {
                i++;
                ArrayUtil.swap(arr, i, j);
            }
        }
    }

    //3-way partition
    public static void solve7(int[] arr, int l, int h) {
        int start = 0;
        int end = arr.length - 1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < l) {

                ArrayUtil.swap(arr, start, i);
                start++;
            } else if (arr[i] > h) {
                ArrayUtil.swap(arr, i, end);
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
                ArrayUtil.swap(arr, w, r);
                w++;
                r++;
            } else if (arr[w] == 3) {
                ArrayUtil.swap(arr, w, b);
                b--;
            } else if (arr[w] == 2)
                w++;
        }
    }



}
