package com.gyan.algorithm.missingandduplicate;

import com.gyan.algorithm.AlgorithmUtil;

public class ArrayProgram {
    // arrange the given number 1 to N to its corresponding position
    public static void solve1(int[] arr, int N){
        for (int i = 0; i <N ; i++) {
            while (arr[i] != arr[arr[i]-1]){
                swap(arr,i,arr[i]-1);
            }
        }
    }
    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    public static void main(String[] args) {
        int[] arr = {2,3,1,8,2,3,5,1};
        AlgorithmUtil.printArray(arr);
        System.out.println("\n Arranging array \n");
        solve1(arr,5);

        AlgorithmUtil.printArray(arr);
    }
}
