package com.gyan.algorithm.dynamicprogramming.v1;

public class Constants {
    public static int[] oneD;
    public static int[][] twoD;
    public static boolean[] t1;
    public static boolean[][] t2;
    private Constants() {
    }

    public static int[] getOneD(int n){
        return oneD = new int[n+1];
    }

    public static int[][] getTwoD(int n1,int n2){
        return twoD = new int[n1+1][n2+1];
    }
    public static boolean[] getT1(int n){
        return t1 = new boolean[n+1];
    }

    public static boolean[][] getT2(int n1,int n2){
        return t2 = new boolean[n1+1][n2+1];
    }


}
