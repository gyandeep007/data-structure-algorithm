package com.gyan.algorithm.numbertheory;

public class NumberTheory {
    //find gcd of two number
    public static int solve(int a,int b){
        if(b==0)
            return a;
        return solve(b,a%b);
    }

    //check prime number
    public static boolean solve2(int n){
        if(n==1)
            return false;
        if(n==2)
            return true;
        if(n%2 == 0)
            return false;
        for (int i = 3; i*i <=n ; i+=2) {
            if(n%i == 0)
                return false;
        }
        return true;
    }
}
