package com.gyan.problemsolving.dp;

public class GeneralDpProblem {
    //staircase problem
    public static int solve(int n){
        int firstChoice=1;
        int secondChoice =1;
        int totalChoice=0;
        for(int i=2;i<n;i++){
            totalChoice = firstChoice+secondChoice;
            secondChoice= firstChoice;
            secondChoice=totalChoice;
        }
        return totalChoice;
    }
}
