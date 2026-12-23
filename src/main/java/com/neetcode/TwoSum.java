package com.neetcode;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] solve(int[] arr,int target){
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(target-arr[i])){
                map.put(arr[i],i);
            }else {
                return new int[]{i,map.get(target-arr[i])};
            }
        }
        return null;
    }
}
