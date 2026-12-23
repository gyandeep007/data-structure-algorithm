package com.grokking.subset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Problem {

    public static List<List<Integer>> solve(int[] arr){
        List<List<Integer>> subsets = new ArrayList<>();
        //subsets.add(new ArrayList<>());

        for (int num:arr){
            List<Integer> newSubset = new ArrayList<>();
            for (List<Integer> list:subsets){
                list.add(num);
                newSubset.addAll(list);
            }
            subsets.add(newSubset);
        }
        return subsets;
    }

    //iterative ways
    public static boolean isSetBit(int val,int bit){
        int mask=1<<bit;
        return (mask&val)>0;
    }
    public static List<List<Integer>> findAllSubsets(int[] nums){
        List<List<Integer>> allSubsets = new ArrayList<>();
        int totalSubsetCount = (int)Math.pow(2, nums.length);
        for (int i=0;i<totalSubsetCount;i++){
            List<Integer> subset = new ArrayList<>();
            for (int j=0;j< nums.length;j++){
                if(isSetBit(i,j)){
                    subset.add(nums[j]);
                }
            }
            allSubsets.add(subset);
        }
        return allSubsets;
    }

    public static List<String> permuteStringRec(String input){
       char[] inputAsArray = input.toCharArray();
       List<String> result = new ArrayList<>();
       permuteStringRec(inputAsArray,0,result);
       return  result;
    }
    private static void permuteStringRec(char[] input, int currentIndex, List<String> results){
       if(currentIndex == input.length){

           results.add(String.valueOf(input));
           return;
       }

       for (int start=currentIndex;start<input.length;start++){
          swap(input,currentIndex,start);
          permuteStringRec(input,currentIndex+1,results);
          swap(input,currentIndex,start);
       }
    }

    public static void swap(char[] input,int i,int j){
        char temp = input[i];
        input[i] = input[j];
        input[j] = temp;
    }

    //Find K-Sum Subsets
    public static List<List<Integer>> getKSumSubsets(int[] nums, int k) {
        // Replace this placeholder return statement with your code
        List<List<Integer>> output = new ArrayList<>();
        List<Integer> partial = new ArrayList<>();
        solve(nums,nums.length,partial,k,output );
        return output;
    }
    public static void solve(int[] nums,int n,List<Integer> partialResult,int target,List<List<Integer>> output){
        if(n==0){
            int sum=partialResult.stream().collect(Collectors.summingInt(Integer::intValue));
            if(sum==target){
                output.add(partialResult.stream().collect(Collectors.toList()));
            }
            return;
        }
        if(nums[n-1]<=target){
            solve(nums,n-1,partialResult,target,output);
            partialResult.add(nums[n-1]);
            solve(nums,n-1,partialResult,target,output);
            partialResult.remove(partialResult.size()-1);
        }else {
            solve(nums,n-1,partialResult,target,output);
        }

    }
}
