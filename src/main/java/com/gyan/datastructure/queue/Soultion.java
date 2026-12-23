package com.gyan.datastructure.queue;

import java.util.Arrays;

public class Soultion {

    public static int solve(int n,int k){

        int[] temp = new int[k];
        Arrays.fill(temp,1);
        for(int i=k+1;i<=n;i++){
            int result = 0;
            for(int j=0;j<k;j++){
                result+=temp[j];
            }
            for(int j=0;j<k-1;j++){
                temp[j] = temp[j+1];
            }
            temp[k-1]  = result;
        }
        return  temp[k-1];
    }

    public static void main(String[] args) {
        System.out.println(solve(6,3));
        // 1 1 1 3 5 9
    }
}
