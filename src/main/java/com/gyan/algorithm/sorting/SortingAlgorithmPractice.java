package com.gyan.algorithm.sorting;

import com.gyan.util.ArrayUtil;

public class SortingAlgorithmPractice {

    public static void bubbleSort(int[] arr){
        int n = arr.length;
        boolean swap =false;
        for (int i=0;i<n-1;i++) {
            swap = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    ArrayUtil.swap(arr, j, j + 1);
                    swap = true;
                }
            }
            System.out.println("\n"+i+"-iteration");
            SortingUtil.printArray(arr);
            if(!swap) {
                System.out.println("breaking after index"+i);
                break;
            }
        }


    }
}
