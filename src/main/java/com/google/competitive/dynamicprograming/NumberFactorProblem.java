package com.google.competitive.dynamicprograming;

public class NumberFactorProblem {
    public static int solve(int n){
        if(n==0||n==1||n==2)
            return 1;
        if(n==3)
            return 2;

        return solve(n-1)+solve(n-3)+solve(n-4);
    }
}
