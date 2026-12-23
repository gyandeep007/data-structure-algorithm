package com.gyan.algorithm.bitmasking;

public class BitMasking {


    public static void solve1(int i,int n){
        for (int j = 1; j <=n ; j++) {
            System.out.print((i&j)+"\t");
        }
    }
    //number of bits in given number
    public static int solve2(int n){
        int count=0;
        while (n>0){
            count++;
            n=n>>1;
        }
        return count;
    }
}
