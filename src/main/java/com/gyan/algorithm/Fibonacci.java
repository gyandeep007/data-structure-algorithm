package com.gyan.algorithm;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

public class Fibonacci {
    static int size;
    static long[] result ;

    public static void prepareResultMatrix(int n){
        result = new long[n+1];
        Arrays.fill(result,-1);
    }

    // recursive solution to fibonacci series
    public static long fib(long n){
        if(n==0 || n==1)
            return n;

        long left = fib(n-2);
        long right = fib(n-1);
        return left+right;
    }

    //dynamic programming solution to fibonacci series using top down approach
     public static long fibTopDown(int n){
        if(n == 0 || n==1)
            return n;

        if(result[n] != -1)
            return result[n];

         long left = fibTopDown(n-2);
         long right = fibTopDown(n-1);
         return left+right;
     }

     public static long fibBottomUp(int n){

        long[] result1 = new long[n+1];
        result1[0] = 0;
        result1[1] = 1;
         for (int i = 2; i <result1.length ; i++) {
             result1[i] = result1[i-2]+result1[i-1];
         }
        return result1[n];
     }

    public static void main(String[] args) throws Exception {
        int key = 8;
        Instant start,end;
        prepareResultMatrix(key);
//        System.out.println("calculating fibonacci using plain recursion ");
//        Instant start = Instant.now();
//        System.out.println("fibonacci of "+key+" is :"+fib(key));
//        Instant end = Instant.now();
//        System.out.println("time elapsed = "+((Duration.between(start,end)).getNano())/1000+" milli seconds");

        System.out.println("calculating fibonacci using bottom up approach ");
         start = Instant.now();
        System.out.println("fibonacci of "+key+" is :"+fibBottomUp(key));
         end = Instant.now();
        System.out.println("time elapsed = "+((Duration.between(start,end)).getNano())+" nano seconds");
    }
}
