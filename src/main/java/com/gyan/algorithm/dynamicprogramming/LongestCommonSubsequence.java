package com.gyan.algorithm.dynamicprogramming;

import com.gyan.algorithm.AlgorithmUtil;
import com.gyan.algorithm.sorting.SortingUtil;

public class LongestCommonSubsequence {

     static int[][] t =null;

    //find length of longest common subsequence of two string
    public static int solve1(String input1,String input2,int n,int m){
        if(n==0 || m == 0){
            return 0;
        }

        if(input1.charAt(n-1) == input2.charAt(m-1)){
            return 1 + solve1(input1,input2,n-1,m-1);
        }else {
            return Math.max(solve1(input1,input2,n-1,m),solve1(input1,input2,n,m-1));
        }
    }

    // adding memoization to longest common subsequence problem
    public static int solve2(String input1,String input2,int m,int n){
        if(m==0 || n == 0){
            return 0;
        }

        if(t[m][n] != -1){
            return t[m][n];
        }

        if(input1.charAt(m-1) == input2.charAt(n-1)){
            return t[m][n] = 1 + solve2(input1,input2,m-1,n-1);
        }else{
            return t[m][n] = Math.max(solve2(input1,input2,m-1,n),solve2(input1,input2,m,n-1));
        }
    }

    // adding tabulation method to longest common subsequence (Bottom Up Approach)
    public static int solve3(String input1,String input2,int m,int n){
        t = new int[m+1][n+1];

        for (int i = 0; i <m+1 ; i++) {
            for (int j = 0; j <n+1 ; j++) {
                if(i==0 || j == 0){
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i <m+1 ; i++) {
            for (int j = 1; j <n+1 ; j++) {
                if(input1.charAt(i-1) == input2.charAt(j-1)){
                    t[i][j] = 1+ t[i-1][j-1];
                }else{
                    t[i][j] = Math.max(t[i-1][j],t[i][j-1]);
                }
            }
        }

        return t[m][n];
    }

    // program to print longest common subsequence Iterative solution
     public static String solve6(int[][] t,String input1,String input2,int m,int n,StringBuilder output){


        while (m > 0  && n > 0){
            if(input1.charAt(m-1) == input2.charAt(n-1)){
                output.append(input1.charAt(m-1));
                m--;
                n--;
            }else{
                if(t[m-1][n]>= t[m][n-1]){
                    m--;

                }else{
                    n--;
                }
            }
        }
        return output.reverse().toString();
     }
     //recursive solution
    public static String solve7(int[][] t,String input1,String input2,int m,int n,StringBuilder output){

        if(m==0 || n==0){
            return output.reverse().toString();
        }
        if(input1.charAt(m-1) == input2.charAt(n-1)){
            output.append(input1.charAt(m-1));
           return solve7(t,input1,input2,m-1,n-1,output);
        }else{
            if(t[m-1][n] >= t[m][n-1]){
                return solve7(t,input1,input2,m-1,n,output);
            }else {
                return solve7(t,input1,input2,m,n-1,output);
            }
        }

    }

    //find length of longest common substring of two string
    public static int solve4(String input1,String input2,int m, int n,int count,int max){
        if(m ==0 || n == 0) {
            return 0;
        }

        if(input1.charAt(m-1) == input2.charAt(n-1)){


         count=count+1;
         max = Math.max(max,count);
       int result=   solve4(input1,input2,m-1,n-1,count,max);
            return Math.max(result,max);

        }else{
            count = 0;
            max = 0;
          int result =  Math.max(solve4(input1,input2,m-1,n,count,max),
                                 solve4(input1,input2,m,n-1,count,max));
            return Math.max(result,max);

        }

    }
    // tabulation method for finding longest common substring
    public static int solve5(String input1, String input2,int m,int n) {


        for(int i=0;i<m+1;i++){
            for(int j=0;j<n+1;j++){
                if(i == 0 || j == 0){
                    t[i][j] = 0;
                }
            }
        }
        int max1 = Integer.MIN_VALUE;
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(input1.charAt(i-1) == input2.charAt(j-1)){
                    t[i][j] = 1+t[i-1][j-1];
                }else{
                    t[i][j] = 0;
                }
                max1 = Math.max(max1,t[i][j]);
            }
        }

        int max = Integer.MIN_VALUE;
        for(int i=0;i<m+1;i++){
            for(int j=0;j<n+1;j++){
                max = Math.max(max,t[i][j]);
            }
        }
        return max;
    }

    public static void printSubstring(int[][] t,String input1){
        int max = Integer.MIN_VALUE;
        int iIndex = -1;
        int jIndex = -1;
        for(int i=0;i<t.length;i++){
            for(int j=0;j<t.length;j++){
                if(t[i][j] >max){
                    max = t[i][j];
                    iIndex = i;
                    jIndex = j;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while (t[iIndex][jIndex] != 0){
            sb.append(input1.charAt(iIndex-1));
            iIndex--;
            jIndex--;

        }
        System.out.println(sb.reverse().toString());
    }

    // print longest common super sequence recursive solution
    public static String solve8(int[][] t,String input1,String input2,int m,int n,StringBuilder output){
        if(m == 0 && n == 0){
            return output.reverse().toString();

        }

        if(m<0  || n< 0)
            return "";

        if(input1.charAt(m-1) == input2.charAt(n-1)){
            output.append(input1.charAt(m-1));
         return    solve8(t,input1,input2,m-1,n-1,output);
        }else {


            if(t[m-1][n] >= t[m][n-1]){

                output.append(input1.charAt(m-1));
               return solve8(t,input1,input2,m-1,n,output);
            }else{
                output.append(input2.charAt(n-1));
               return solve8(t,input1,input2,m,n-1,output);
            }
        }
    }
    // print longest common super sequence iterative solution
    public static String solve9(int[][] t,String input1,String input2,int m,int n,StringBuilder output){
        while (m >0 && n > 0){
            if(input1.charAt(m-1) == input2.charAt(n-1)){
                output.append(input1.charAt(m-1));
                m--;
                n--;
            }else{
                if(t[m-1][n] >= t[m][n-1]){
                    output.append(input1.charAt(m-1));
                    m--;
                }else{
                    output.append(input2.charAt(n-1));
                    n--;
                }
            }
        }
        while (m>0){
            output.append(input1.charAt(m-1));
            m--;
        }
        while (n>0){
            output.append(input2.charAt(n-1));
            n--;
        }
        return output.reverse().toString();
    }
    public static void main(String[] args) {

        String input1 ="acbcf";
        String input2 = "abcdaf";
        int m = input1.length();
        int n = input2.length();
        StringBuilder sb = new StringBuilder();
        System.out.println("Length of Longest Common subsequence "+solve3(input1,input2,m,n));
        AlgorithmUtil.print2DArray(t,"Input1","Input2");
        System.out.println("Longest Common Super sequence "+solve9(t,input1,input2,m,n,sb));
    }
}
