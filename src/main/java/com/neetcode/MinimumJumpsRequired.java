package com.neetcode;

public class MinimumJumpsRequired {
    //TC:O(N2)
    public static int solve1(int[] arr){
        int n=arr.length;
        int[] jumps = new int[n];
        jumps[0]=0;
        for (int i=1;i<n;i++){
            for (int j=0;j<i;j++){
                if(j+arr[j]>=i){
                    jumps[i]=Math.min(jumps[i],1+jumps[j]);
                }
            }
        }
        return jumps[n-1];
    }
}
