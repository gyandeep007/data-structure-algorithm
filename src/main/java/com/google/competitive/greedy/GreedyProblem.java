package com.google.competitive.greedy;

import java.util.Arrays;
import java.util.Comparator;

public class GreedyProblem {

    //minimum number of coins
    public static int solve1(int[] coins,int val){
        int count=0;
        for (int i= coins.length-1;i>=0;i--){
            if(coins[i]>val)
                continue;
            int quotient = val/coins[i];
            int remainder = val%coins[i];
            count+=quotient;
            if(remainder == 0)
                return count;
            val = remainder;
        }
        return count;
    }

    // fractional knapsack problem
    public static int solve2(int[][] items,int capacity){
        Comparator<int[]> comparator = Comparator.comparing((int[] item)->-item[0]/item[1]);
        Arrays.sort(items,comparator);
        int i=0;
        int profit=0;
        while (capacity>0 && i < items.length){
            int selectedWeight = Math.min(capacity,items[i][1]);
            profit+=selectedWeight*(items[i][0]/items[i][1]);
            capacity = capacity-selectedWeight;
            if(capacity==0)
                return profit;
            i++;
        }
        return profit;
    }
}
