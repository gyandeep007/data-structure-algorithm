package com.gyan.problemsolving.dp;

import java.util.Arrays;
import java.util.Collections;

public class FractionalKnapsack {

    public static double solve1(double[] wt,double[] val,int n,double W){
        Double[] valuePerUnit = new Double[n];
        for (int i = 0; i <n ; i++) {
            valuePerUnit[i] = Double.valueOf(val[i]/wt[i]);
        }

        Arrays.sort(valuePerUnit,Collections.reverseOrder());
        double maxValue = 0.0;
        for (int i = 0; i <n ; i++) {
            if(W == 0)
                break;
            double j = Math.min(wt[i],W);
            maxValue = maxValue+j*valuePerUnit[i];
            W = W-j;
        }
       return maxValue;
    }
}
