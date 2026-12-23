package com.leetcode;

import java.util.Arrays;
import java.util.List;

public class Problem120 {
    public static int minimumTotal(List<List<Integer>> triangle) {
        int sum=0;
        for(List<Integer> list:triangle){
            sum+=findMin(list);
        }
        return sum;
    }
    public static int findMin(List<Integer> arr){
        int min=arr.get(0);
        for(int i=1;i<arr.size();i++){
            min = Math.min(min,arr.get(i));
        }
        return min;
    }

    public static void main(String[] args) {
        List<List<Integer>> triangle =Arrays.asList( Arrays.asList(-1),Arrays.asList(2,3),Arrays.asList(1,-1,-3));
        minimumTotal(triangle);
    }
}
