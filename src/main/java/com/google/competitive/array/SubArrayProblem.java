package com.google.competitive.array;

import java.util.HashMap;
import java.util.Map;

public class SubArrayProblem {

    //subarray sum equals k O(n^2)
    public static int solve1(int[] arr,int k){
        int subarray_count=0;
        for (int i=0;i<arr.length;i++){
            int subarray_sum=0;
           for (int j=i;j<arr.length;j++){
               subarray_sum+=arr[j];
               if(subarray_sum==k){
                   subarray_count++;
               }
           }
        }
        return subarray_count;
    }

    //O(n)
    public static int solve1V1(int[] arr,int k){
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count=0;
        int sum=0;
        for (int num:arr){
            sum+=num;
            if(map.containsKey(sum-k))
                count+=map.get(sum-k);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
