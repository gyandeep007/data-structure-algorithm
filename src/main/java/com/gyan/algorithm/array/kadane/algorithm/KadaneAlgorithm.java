package com.gyan.algorithm.array.kadane.algorithm;

import java.util.TreeMap;

public class KadaneAlgorithm {

    //find max sum subarray in a given array
    public static String maximumSum(int[] array){
        int i=0,j=0,currentSum=0,maxSoFar=Integer.MIN_VALUE;
        String result="";

        while (j < array.length){

            if(currentSum+array[j] >= array[j]){
                currentSum += array[j];

            }else{
                currentSum = array[j];
                i=j;
            }
            if(currentSum > maxSoFar){
                result="";
                maxSoFar = currentSum;
               result= result.concat(i+","+j);
            }
            j++;
        }
        return maxSoFar+" with index range "+result;
    }

    public static int solve1(int[] arr,int n){
        int res = arr[0];
        int maxSum = arr[0];
        for (int i = 1; i <n ; i++) {
            maxSum=Math.max(maxSum+arr[i],arr[i]);

            res = Math.max(maxSum,res);
        }
        return maxSum;
    }

    public static int solve2(int[] arr){
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int current:arr){
            currentSum = Math.max(currentSum+current,current);
            maxSum= Math.max(maxSum,currentSum);
        }
        return maxSum;
    }


    public static int solveV3(int[] arr){
        int maxSubArraySum = solve2(arr);
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            arr[i] = -arr[i];
        }
        int maxCircularSubarrayAum = solve2(arr);
        return Math.max(maxSubArraySum,sum+maxCircularSubarrayAum);
    }


    public static void main(String[] args) {
        int[] array = {4,3,-2,6,-12,7,-1,6};
        System.out.println(solve1(array,array.length));


    }



}
