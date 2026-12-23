package com.gyan.algorithm.dynamicprogramming.v1;

import static com.gyan.algorithm.dynamicprogramming.v1.Constants.oneD;
import static com.gyan.algorithm.dynamicprogramming.v1.Constants.twoD;

public class Combinatorics {

    //find binomial coefficient
    public static int solveV1(int n,int k){
        if(k==0 || k==n){
            return 1;
        }
        return solveV1(n-1,k)+solveV1(n-1,k-1);
    }
    //applying memoization
    public static int solve1V2(int n,int k){
        if(k==0 || k==n)
            return 1;

        if(twoD[n][k] != -1){
            System.out.println("getting value from cache :"+n+"-"+k);
            return twoD[n][k];
        }
        return twoD[n][k] = solve1V2(n-1,k)+solve1V2(n-1,k-1);
    }
    //adding tabulation
    public static int  solve1V3(int n,int k) {
        int[][] dp = new int[n+1][n+1];
        for (int i = 0; i <=n ; i++) {
            for (int j = 0; j <=Math.min(i,k) ; j++) {
                if(j==0 || j==i)
                    dp[i][j] = 1;
                else
                    dp[i][j] = dp[i-1][j]+dp[i-1][j-1];
            }
        }
        return dp[n][k];
    }

    //birthday paradox problem
    //find minimum number of people in hall so that 50% chance of having same b'day
    public static int solve2V1(){
        int numberOfPeople = 1;
        float numerator = 356;
        float denominator = 356;
        float prob_diff_bday =1;
        while (prob_diff_bday>0.5){
            numerator = numerator-1;
            prob_diff_bday = prob_diff_bday*numerator/denominator;

            numberOfPeople++;
        }
        return numberOfPeople;
    }

    //count how many bst is possible from given n nodes 1.....n
    public static int solve3V1(int n){
        if(n==0 || n==1)
            return 1;

        int ans=0;
        for (int i = 1; i <=n ; i++) {
            int leftCount = solve3V1(i-1);
            int rightCount = solve3V1(n-i);
            ans+=leftCount*rightCount;
        }
        return ans;
    }

    //adding memoization
    public static int solve3V2(int n){
        if(n==0 || n==1)
            return 1;
        if(oneD[n] != -1) {
            System.out.println("getting value from cache :"+n);
            return oneD[n];
        }

        int ans = 0;
        for (int i = 1; i <=n ; i++) {
            ans+= solve3V2(i-1)*solve3V2(n-i);
        }
        return oneD[n] = ans;
    }
    //adding tabulation
    public static int solve3V3(int n){
        int[] dp = new int[n+1];
        dp[0] = dp[1] = 1;
        for (int i = 2; i <=n ; i++) {
            for (int j = 1; j <=i ; j++) {
             dp[i] += dp[j-1]*dp[i-j];
            }
        }
        return dp[n];
    }
}
