package com.gyan.algorithm.dynamicprogramming;

public class MatrixChainMultiplication {
    public static int[][] t = new int[1001][1001];

    // program to find the minimum cost needed to multiply multiple matrices
    public static int solve1(int[] arr, int start, int end) {
        if (start >= end) {
            return 0;
        }


        int min = Integer.MAX_VALUE;

        for (int k = start; k < end; k++) {
            int tempAns = solve1(arr, start, k) + solve1(arr, k + 1, end) + arr[start-1] * arr[k] * arr[end];

            if (tempAns < min) {
                min = tempAns;
            }
        }
        return min;
    }

    //adding memoization to Matrix chain multiplication problem
    public static int  solve2(int[] arr, int i, int j) {
        if (i >= j) {
            return 0;
        }

        if (t[i][j] != -1)
            return t[i][j];

        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int tempAns = solve2(arr, i, k) + solve2(arr, k + 1, j) + (arr[i-1] * arr[k] * arr[j]);
            if (tempAns < min) {
                min = tempAns;
            }

        }
        return t[i][j] = min;


    }



    // program to find the minimum number of partition required to break a string into palindrome substring
    public static int solve3(String s,int startIndex,int endIndex){
        if(startIndex >= endIndex)
            return 0;
        if(isPalindrome(s,startIndex,endIndex)){
            return 0;
        }

        int min = Integer.MAX_VALUE;

        for (int k = startIndex; k < endIndex; k++) {
            int ans = solve3(s,startIndex,k)+solve3(s,k+1,endIndex)+1;

            if(ans<min){
                min = ans;
            }
        }
        System.out.println("Calculated result for"+s.charAt(startIndex)+"-"+s.charAt(endIndex));
        return min;
    }
    public static boolean isPalindrome(String input,int i,int j){

        if(i==j){
            return true;
        }
        if(i > j)
            return true;
        while (i<j){
            if(input.charAt(i) != input.charAt(j)){
                return false;
            }

            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println(solve3("aitin",0,4));
    }
}
