package com.grokking.dp.patterns;

import java.util.ArrayList;
import java.util.List;

public class ArrayPartition {

    //partition array into k-groups
    public static void kGroups(int[] nums,int k){
        List<List<List<Integer>>> output = new ArrayList<>();
        dfs(nums,0,k,new ArrayList<>(),output);
        for (List<List<Integer>> subgroup:output)
            System.out.println(subgroup);
    }

    public static void dfs(int[] nums,int index,int k,
                           List<List<Integer>> current,List<List<List<Integer>>> output){
        int n = nums.length;

        if(index == n && current.size() == k){
            output.add(new ArrayList<>(current));
            return;
        }

        if(current.size()>=k){
            return;
        }

        for (int i=index;i<n;i++){
             List<Integer> sublist = new ArrayList<>();
             for(int j=index;j<=i;j++ ){
                 sublist.add(nums[j] );
             }
             current.add(sublist);
             dfs(nums,i+1
                     ,k,current,output);
             current.remove(current.size()-1);
        }
    }
}
