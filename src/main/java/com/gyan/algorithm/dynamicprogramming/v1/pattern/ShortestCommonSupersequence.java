package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.util.Utility;

import java.util.Stack;

public class ShortestCommonSupersequence {

    public static int solve1(String s1,int n1,String s2,int n2){
        if(n1==0 || n2 == 0)
            return n1+n2;

        if(s1.charAt(n1-1) == s2.charAt(n2-1))
            return 1+solve1(s1,n1-1,s2,n2-1);
        return Math.min(1+solve1(s1,n1-1,s2,n2),1+solve1(s1,n1,s2,n2-1));
    }

    public static int[][] solve2(String s1,int n1,String s2,int n2){
        int[][] t = new int[n1+1][n2+1];
        for (int i = 0; i <=n1 ; i++) {
            t[i][0] = i;
        }
        for (int i = 0; i <=n2 ; i++) {
            t[0][i] = i;
        }

        for (int i = 1; i <=n1 ; i++) {
            for (int j = 1; j <=n2 ; j++) {
                if(s1.charAt(i-1)==s2.charAt(j-1))
                    t[i][j] = 1+t[i-1][j-1];
                else
                    t[i][j] = Math.min(1+t[i-1][j],1+t[i][j-1]);
            }
        }
        Utility.print2DArray(t,"s1","s2");
        return t;
    }

    public static String printSuperSequence(String s1,int n1,String s2,int n2){
        int[][] matrix = solve2(s1,n1,s2,n2);
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        while (n1>0 && n2>0){
            if(s1.charAt(n1-1)==s2.charAt(n2-1)){
                stack.push(s1.charAt(n1-1));
                n1--;
                n2--;
            }else{
                if(matrix[n1-1][n2]<=matrix[n1][n2-1]){
                    stack.push(s1.charAt(n1-1));
                    n1--;
                }else {
                    stack.push(s2.charAt(n2-1));
                    n2--;
                }
            }
        }
        while (n1>0){
            stack.push(s1.charAt(n1-1));
            n1--;
        }
        while (n2>0){
            stack.push(s2.charAt(n2-1));
            n2--;
        }
        while (!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }
}
