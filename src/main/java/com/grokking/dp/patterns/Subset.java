package com.grokking.dp.patterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Subset {

    //iterative way;
    public static List<List<Integer>> findSubsets(int[] arr){
        List<List<Integer>> output = new ArrayList<>();
        output.add(new ArrayList<>());
        for(int num:arr){
            int size = output.size();
            for(int i=0;i<size;i++){
                List<Integer> subset = new ArrayList<>(output.get(i));
                subset.add(num);
                output.add(subset);
            }
        }
        return output;
    }

    public static void findSubsetsRecursive(int[] arr,int start,List<Integer> subset,
                                                           List<List<Integer>> subsets){
        if(start == arr.length){


            subsets.add(new ArrayList<>(subset));
            return ;
        }

        findSubsetsRecursive(arr,start+1,subset,subsets);
        subset.add(arr[start]);
        findSubsetsRecursive(arr,start+1,subset,subsets);
        subset.remove(subset.size()-1);
    }
}
