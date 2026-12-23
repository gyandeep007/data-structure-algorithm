package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.algorithm.dynamicprogramming.v1.Constants;

import java.util.List;

import static com.gyan.algorithm.dynamicprogramming.v1.Constants.twoD;

public class LongestCommonSubsequence {

    //given two string s1,s2 having length m,n
    // find the length of longest common subsequence
    public static int LCS(String s1,int m,String s2,int n){
        if(m==0 || n==0)
            return 0;

        if(s1.charAt(m-1) == s2.charAt(n-1))
            return 1+LCS(s1,m-1,s2,n-1);
        else
            return Math.max(LCS(s1,m-1,s2,n),LCS(s1,m,s2,n-1));
    }

    //adding memoize
    public static int LCSV1(String s1,int m,String s2,int n){
        if(m==0 || n==0)
            return 0;

        if(twoD[m][n] != -1)
            return twoD[m][n];

        if(s1.charAt(m-1) == s2.charAt(n-1))
            return  twoD[m][n] =1+LCSV1(s1,m-1,s2,n-1);
        else
            return twoD[m][n] = Math.max(LCSV1(s1,m-1,s2,n),LCSV1(s1,m,s2,n-1));
    }

    //adding tabulation
    public static int[][] LCSV2(String s1,int m,String s2,int n){
        int[][] t = new int[m+1][n+1];
        for (int i = 0; i <=m ; i++) {
            t[i][0] = 0;
        }
        for (int i = 0; i <=n ; i++) {
            t[0][i] = 0;
        }

        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1))
                    t[i][j] = 1+t[i-1][j-1];
                else
                    t[i][j] = Math.max(t[i-1][j],t[i][j-1]);
            }
        }
        return t;
    }

    public static String printLCS(String s1,int m,String s2,int n){
        int[][] LCS = LCSV2(s1,s1.length(),s2,s2.length());

        StringBuilder sb = new StringBuilder();
        while (m>0 && n>0){
            if(s1.charAt(m-1) == s2.charAt(n-1)){
                sb.append(s1.charAt(m-1));
                m--;
                n--;
            }else{
                if(LCS[m][n-1]>=LCS[m-1][n]){
                    n--;
                }else{
                    m--;
                }
            }
        }
        return sb.toString();
    }

    //finding all LCS
    public static void findAllLCS(String s1,int m,String s2,int n,String temp,List<String> output,int[][] LCS){
        if(m==0 || n==0){
            output.add(temp);
            return ;
        }
        if(s1.charAt(m-1) == s2.charAt(n-1))
            findAllLCS(s1,m-1,s2,n-1,temp+s1.charAt(m-1),output,LCS);
        else {
            if(LCS[m-1][n] == LCS[m][n-1]){
                findAllLCS(s1,m-1,s2,n,temp,output,LCS);
                findAllLCS(s1,m,s2,n-1,temp,output,LCS);
            }else{
                if ((LCS[m - 1][n] > LCS[m][n - 1])) {
                    findAllLCS(s1, m - 1, s2, n, temp, output, LCS);
                } else {
                    findAllLCS(s1, m , s2, n-1, temp, output, LCS);
                }
            }
        }
    }

    //longest common sequence of k-string
    public static int LCSKSEQUENCE(String s1,int n1,String s2,int n2,String s3,int n3){
        if(n1 == 0 || n2 == 0 || n3 == 0)
            return 0;
        if(s1.charAt(n1-1) == s2.charAt(n2-1)
          && s2.charAt(n2-1) == s3.charAt(n3-1)
          )
            return 1+LCSKSEQUENCE(s1,n1-1,s2,n2-1,s3,n3-1);
        else
            return Math.max(LCSKSEQUENCE(s1,n1-1,s2,n2,s3,n3),
                    Math.max(LCSKSEQUENCE(s1,n1,s2,n2-1,s3,n3),LCSKSEQUENCE(s1,n1,s2,n2,s3,n3-1)));

    }

    //adding tabulation
    public static int LCSKSEQUENCEV1(String s1,int n1,String s2,int n2,String s3,int n3){
        int[][][] t = new int[n1+1][n2+1][n3+1];
        for (int i = 1; i <=n1 ; i++) {
            for (int j = 1; j <=n2 ; j++) {
                for (int k = 1; k <=n3 ; k++) {
                    if(s1.charAt(i-1) == s2.charAt(j-1) &&
                          s2.charAt(j-1) == s3.charAt(k-1))
                        t[i][j][k] = 1+t[i-1][j-1][k-1];
                    else
                        t[i][j][k] = Math.max(t[i-1][j][k],
                                         Math.max(t[i][j-1][k],t[i][j][k-1]));
                }
            }
        }
        return t[n1][n2][n3];
    }


    //longest palindromic subsequence
    public static String LPS(String s1,int n1){
        StringBuilder sb = new StringBuilder();
        for (int i = n1-1; i >=0 ; i--) {
           sb.append(s1.charAt(i));
        }
        String s2 = sb.toString();
        return printLCS(s1,n1,s2,s2.length());
    }

    //longest repeating subsequence
    public static int[][] solve1(String s1,int n1){
        String s2 = s1;
        int n2 = s2.length();
        int[][] t = new int[n1+1][n2+1];

        for (int i = 1; i <=n1 ; i++) {
            for (int j = 1; j <=n2 ; j++) {
                 if(i!=j && s1.charAt(i-1) == s2.charAt(j-1)){
                    t[i][j] = 1+t[i-1][j-1];
                }else{
                    t[i][j] = Math.max(t[i-1][j],t[i][j-1]);
                }
            }
        }

         return t;
    }
}
