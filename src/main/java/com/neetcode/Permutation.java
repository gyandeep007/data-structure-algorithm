package com.neetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutation {

    public static void solve(int[] arr,int index,String partialSolution,List<String> output){
        if(index == arr.length){
            output.add(partialSolution);
        }

        for (int i=index;i<arr.length;i++){
              swap(arr,index,i);

              solve(arr,index+1,partialSolution+arr[index],output);
              swap(arr,index,i);
        }
    }

    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


}
