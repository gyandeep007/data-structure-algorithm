package com.gyan.problemsolving.dp;

import java.util.Arrays;
import java.util.List;

public class LongestIncreasingSubsequence {

    //longest increasing subsequence O(n2)
    public static int solve1(int[] arr,int n){
        int[] lis = new int[n];
        lis[0] = 1;

        for (int i = 1; i <n ; i++) {
            lis[i] = 1;
            for (int j = 0; j <i ; j++) {
                if(arr[j] < arr[i])
                    lis[i] = Math.max(1+lis[j],lis[i]);
            }

        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            max = Math.max(max,lis[i]);
        }
        return max;
    }

    //efficient approach nlog(n)
    public static int findCeil(int[] arr,int start,int end,int key){
        int ceilIndex = -1;
        while (start <= end){
            int mid = (start+end)/2;
            if(arr[mid] >= key){
                ceilIndex = mid;
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return ceilIndex;
    }

    public static int solve2(int[] arr,int n){
        int[] tail = new int[n];
        tail[0] = arr[0];
        int len=1;
        for (int i = 1; i <n ; i++) {
            if(arr[i-1]<arr[i]){
                tail[i] = arr[i];
                len++;
            }else{
                int ceilIndex = findCeil(arr,0,i-1,arr[i]);
                tail[ceilIndex] = arr[i];
            }
        }
        return len;
    }
    public static int lengthOfLIS(int[] nums){
        int n = nums.length;
        int[] lis = new int[n];
        int ans = 1;
        Arrays.fill(lis,1);
        for(int i=1;i<n;i++){
            int prevLis = lis[i];
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    prevLis = Math.max(prevLis,lis[i]+lis[j]);
                }
            }
            lis[i] = prevLis;
            ans = Math.max(ans,lis[i]);
        }
        return ans;
    }

    //using pick-leave pattern

    public static void solve3(int[] arr, int index, List<Integer> output){
        if(index == arr.length-1){
            if(!output.isEmpty() && output.get(output.size()-1)<arr[index]){
                output.add(arr[index]);
                System.out.println(output);
                output.remove(output.size()-1);
            }else {
                System.out.println(output);
            }

            return;
        }

        if(output.isEmpty()){
            solve3(arr,index+1,output);
            output.add(arr[index]);
            solve3(arr,index+1,output);
            output.remove(output.size()-1);

        }
        if(!output.isEmpty()){
            if(output.get(output.size()-1)<arr[index]) {
                solve3(arr,index+1,output);
                output.add(arr[index]);
                solve3(arr, index + 1, output);
                output.remove(output.size() - 1);
            }else{
                solve3(arr,index+1,output);
            }
        }
    }

    public static int solve3v1(int[] arr,int index,int prev){
        if(index == arr.length)
            return 0;

        int leave = solve3v1(arr,index+1,prev);
        int pick=0;
        if(prev==arr.length || arr[prev]<arr[index]){
            pick =1+ solve3v1(arr,index+1,index);
        }
        return Math.max(leave,pick);
    }
}
