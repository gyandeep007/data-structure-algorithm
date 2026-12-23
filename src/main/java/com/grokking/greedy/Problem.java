package com.grokking.greedy;

import java.util.Arrays;
import java.util.Comparator;

public class Problem {
    //Jump Game
    public static boolean jumpGame(int[] nums) {
        int n = nums.length;
        int targetIndex = n-1;
        for (int i=n-2;i>=0;i++){
            if(i+nums[i]>=targetIndex){
                targetIndex = i;
            }
        }
        return targetIndex==0;
    }

    public int canCompleteCircuit(int[] gas, int[] cost) {
        if(Arrays.stream(gas).sum() < Arrays.stream(cost).sum()){

        }
            int minFuel = Integer.MAX_VALUE;
        int city=-1;
        int current=0;
        for(int i=0;i<gas.length;i++){
            current = current+gas[i]-cost[i];
            if(current < minFuel){
                minFuel = current;
                city=i;
            }

        }
        return city;

    }


}
