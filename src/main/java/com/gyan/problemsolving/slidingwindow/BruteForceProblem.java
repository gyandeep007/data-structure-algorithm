package com.gyan.problemsolving.slidingwindow;

import java.util.ArrayList;
import java.util.List;

public class BruteForceProblem {


    public static int solve1(int[] arr,int k){
        int max = Integer.MIN_VALUE ;
        for (int i = 0; i < arr.length+1-k ; i++) {
         int sum =0;
            for (int j = i; j <i+k ; j++) {
                sum += arr[j];
            }
            max = Math.max(max,sum);
        }
        return max;
    }

    //generate all substring/subarray O(N3)
    public static List<List<Integer>> solve2V1(int[] arr){
        List<List<Integer>> output = new ArrayList<>();
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i; j <arr.length ; j++) {
                List<Integer> temp = new ArrayList<>();
                for (int k = i; k <=j ; k++) {
                    temp.add(arr[k]);
                }
                output.add(temp);
            }
        }
        return output;
    }
    //generate all substring/subarray O(N2)
    public static List<List<Integer>> solve2V2(int[] arr){
        List<List<Integer>> output = new ArrayList<>();
        for (int i = 0; i <arr.length ; i++) {
            List<Integer> temp = new ArrayList<>();
            for (int j = i; j <arr.length ; j++) {
                temp.add(arr[j]);
                output.add(new ArrayList<>(temp));
            }
        }
        return output;
    }

    //generate all substring/subarray O(N)
    public static List<List<Integer>> solve2V3(int[] arr){
        List<List<Integer>> output = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        for (int i = 0; i <arr.length ; i++) {


        }
        return output;
    }



    public static void main(String[] args) {
        int[] arr = {2,5,1,8,2,9,1};
        System.out.println(solve1(arr,3));
    }
}
