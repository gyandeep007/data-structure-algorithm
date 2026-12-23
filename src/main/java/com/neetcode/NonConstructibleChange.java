package com.neetcode;

import java.util.Arrays;

public class NonConstructibleChange {

    public static int solve(int[] coins){
        Arrays.sort(coins);
        int change=0;
        for (int i=0;i<coins.length;i++){
            if(coins[i]>change+1)
                return change+1;
            change = change+coins[i];
        }
        return -1;
    }
}
