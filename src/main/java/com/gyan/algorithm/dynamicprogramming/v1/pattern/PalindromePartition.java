package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.Utility;

import java.util.Arrays;

public class PalindromePartition {
    public static int minCut(String s) {
        return minCuts(s,0,s.length()-1);
    }

    public static int minCuts(String s,int start,int end){
        if(start>=end || isPalindrome(s,start,end)){
            return 0;
        }

        int minimumCuts = Integer.MAX_VALUE;
        for(int i=start;i<end;i++){
            int ans = 1+minCuts(s,start,i)+minCuts(s,i+1,end);
            minimumCuts = Math.min(ans,minimumCuts);
        }
        return minimumCuts;
    }

    public static boolean isPalindrome(String s,int i,int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void partitionString(String s,int start,int end){
        for (int i = start; i <end ; i++) {
            System.out.println(getString(s,start,i+1)+":"+getString(s,i+1,end+1));
        }
    }
    public static String getString(String s,int start,int end){
       return s.substring(start,end);

    }

    public static int solve(String input){
        int n=input.length();
        boolean[][] cache = new boolean[n][n];
        Utility.fill2DArray(cache,true);
        for (int i = n-1; i >=0 ; i--) {
            for (int j = i; j <n ; j++) {
                if(i==j){
                    cache[i][j] = true;
                }
                else if(input.charAt(i) == input.charAt(j)){
                    cache[i][j] = cache[i+1][j-1];
                }else {
                    cache[i][j] = false;
                }

            }
        }
        Utility.print2DArray(cache,"start","end");

        int[] cuts = new int[n];
        Arrays.fill(cuts,Integer.MAX_VALUE);
        cuts[0] = 0;
        for (int i = 0; i <cuts.length ; i++) {
            if(cache[0][i])
                cuts[i] = 0;
            else{
                cuts[i] = 1+cuts[i-1];
                for (int j = 1; j <i ; j++) {
                    if(cache[j][i] && cuts[j-1]+1<cuts[i]) {
                        cuts[i] =  1 + cuts[j-1];
                    }
                }
            }

        }
        Utility.printArray(cuts);
        return cuts[n-1];
    }
}
