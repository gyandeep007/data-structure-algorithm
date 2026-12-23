package com.gyan.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Test {

    //12,34,45,32,32,32,9
    //45,34,32,32,32,12,9

    public static int solve(int[] arr,int kthElement){



        Arrays.sort(arr);
        if(kthElement ==1){
            return arr[arr.length-1];
        }
        int max = arr[arr.length-1];

        int n=arr.length-2;
        while (kthElement>1){
            if(max == arr[n]){
                n--;
                continue;
            }
            max = arr[n];
            n--;
            kthElement--;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {12,34,45,32,32,32,9};
        System.out.println(   solve(arr,8));
    }
}
