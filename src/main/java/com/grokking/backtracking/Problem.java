package com.grokking.backtracking;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Problem {

    public static void permutations(int[] arr, int index,  List<List<Integer>> output){
        if(index == arr.length){
            List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toList());
            output.add(collect);
            return;
        }

        Set<Integer> visited = new HashSet<>();
        for (int i=index;i< arr.length;i++){

               if(visited.contains(arr[i])){
                   continue;
               }
                visited.add(arr[i]);
                swap(arr, index, i);
                permutations(arr, index + 1, output);
                swap(arr, index, i);

            }

    }
    private static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


}
