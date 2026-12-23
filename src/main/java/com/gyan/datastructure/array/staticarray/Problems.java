package com.gyan.datastructure.array.staticarray;

import com.gyan.util.ArrayUtil;

import java.util.List;

public class Problems {

    //Max subarray sum bruteforce
    public static int maxSubarraySum(int[] arr){
        int maxSum = 0;
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i; j <arr.length ; j++) {
                int sum = 0;
                for (int k = i; k <=j ; k++) {
                    sum+=arr[k];
                }
                maxSum = Math.max(maxSum,sum);
            }
        }

        return maxSum;
    }
    //max subarray sum using prefix
    public static int maxSubarraySumV1(int[] arr){
        int maxSum=0;
        int[] prefix = prefixSum(arr);
        for (int start = 0; start <arr.length ; start++) {
            for (int end = start; end <arr.length ; end++) {
                int sum = start == 0?prefix[end]:prefix[end]-prefix[start-1];
                maxSum = Math.max(maxSum,sum);
            }
        }
        return maxSum;
    }
    private static int[] prefixSum(int[] arr){
        int sum=0;
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i <arr.length ; i++) {
            prefix[i]= prefix[i-1]+arr[i];
        }
        return prefix;
    }
    //max subarray sum using kadane's algorithm
    public static int maxSubarraySumV2(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for (int i = 0; i <arr.length ; i++) {
            currentSum = currentSum+arr[i];
            if(currentSum < arr[i])
                currentSum =arr[i];


            maxSum = Math.max(maxSum,currentSum);
        }
        return maxSum;
    }

    //best time to buy and sell stock for max profit
        public static int maxProfit(int[] nums){
        int maxProfit = 0;
        int buyPrice = nums[0];
        for (int i = 1; i <nums.length ; i++) {
             int profit = nums[i]-buyPrice;
             maxProfit = Math.max(maxProfit,profit);
             buyPrice = Math.min(buyPrice,nums[i]);
        }
        return maxProfit;
    }

    //maxlength even odd subarray
    public static int solve13V1(int[] arr){
        boolean prevEven = arr[0]%2==0?true:false;
        int count=1;
        int ans = 1;
        for(int i=1;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                if(!prevEven){
                    count++;
                    ans = Math.max(ans,count);
                    prevEven=true;
                }else {
                    count=1;
                }
            }else{
                if(prevEven){
                    count++;
                    ans = Math.max(ans,count);
                    prevEven=false;
                }else {

                    count=1;
                }
            }
        }
        return ans;
    }

    public static int solve13V2(int[] arr){
        int count=1;
        int ans =1;
        for (int i=1;i<arr.length;i++){
            if((arr[i] % 2 == 0 && arr[i-1] % 2 != 0)
                ||
            (arr[i] % 2 != 0 && arr[i-1] % 2 ==0)){
             count++;
             ans = Math.max(ans,count);
            }else {
                count=1;
            }
        }
        return ans;
    }


}
