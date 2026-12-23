package com.grokking.dp;

import java.util.HashMap;
import java.util.Map;

public class Leetcode688 {
    static int[][] directions = {
            {1,2},
            {-1,2},
            {2,1},
            {2,-1},
            {1,-2},
            {-1,-2},
            {-2,-1},
            {-2,1}
    };

    public static double solve(int row,int col,int n,int k){
        if(k==0){
            return 1.0;
        }
        double probability=0;
        for (int i=0;i< directions.length;i++){
            int nextRow = row+directions[i][0];
            int nextCol = col+directions[i][1];
            if(isValid(nextRow,nextCol,n)){

                probability+=.125*solve(nextRow,nextCol,n,k-1);
            }
        }
        return probability;
    }

    public static boolean isValid(int row,int col,int n){
        if(row<0||row>=n||col<0||col>=n){
            return false;
        }
        return true;
    }


}
