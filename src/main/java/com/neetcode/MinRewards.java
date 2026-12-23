package com.neetcode;

public class MinRewards {

    public static int solve(int[] arr){
        int n=arr.length;
        int[] rewards = new int[n];
        rewards[0]=1;
        for (int i=1;i<n;i++){
            if(arr[i]>arr[i-1]){
                rewards[i] = 1+rewards[i-1];
            }else{
                rewards[i]=1;
                int j=i-1;
                while (j>=0 && arr[j]>arr[j+1]){
                    rewards[j] = Math.max(rewards[j+1]+1,rewards[j]);
                    j--;
                }
            }
        }
        int totalReward=0;
        for (int reward:rewards){
           totalReward+=reward;
        }
       return totalReward;
    }
}
