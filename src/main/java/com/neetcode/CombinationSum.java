package com.neetcode;

public class CombinationSum {

    public static int solve(int[] nums,int n,int target){

        if(target==0){
            return 1;
        }
        if(n==0 && target>0){
            return 0;
        }

        if(nums[n-1]<=target){
            return solve(nums,n,target-nums[n-1])+solve(nums,n-1,target);
        }else {
            return solve(nums,n-1,target);
        }
    }
}
