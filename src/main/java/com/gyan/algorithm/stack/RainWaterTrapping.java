package com.gyan.algorithm.stack;

import com.gyan.algorithm.AlgorithmUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RainWaterTrapping {

    // rain water trapping
    public static int solve1(int[]  arr){
        List<List<Integer>> res = new ArrayList<>();

        int n = arr.length;
        int[] maxL = new int[n];
        int[] maxR = new int[n];

        maxL[0] = arr[0];
        for (int i = 1; i <n ; i++) {
            maxL[i] = Math.max(maxL[i-1],arr[i]);
        }

        maxR[n-1] = arr[n-1];
        for (int i = n-2; i >= 0 ; i--) {
            maxR[i] = Math.max(maxR[i+1],arr[i]);
        }
        AlgorithmUtil.printArray(maxL);
        AlgorithmUtil.printArray(maxR);
        int sum =0 ;
        for (int i = 0; i <n ; i++) {
            sum = sum+ Math.min(maxL[i],maxR[i]) - arr[i];
        }
        res.add(Arrays.asList(1,2,3));
        return sum;


    }
}
