package com.gyan.problemsolving.maths;

import java.util.ArrayList;
import java.util.List;

public class Problem {
    //find gcd or hcf of 2 number

    private static int solve(int a,int b){
        if(a%b == 0){
            return b;
        }
        return solve(b,a%b);
    }
    public static int gcd(int a,int b){
        return a>b ? solve(a,b):solve(b,a);
    }

    //check if given number is prime
    public static boolean isPrime(int n){
        if(n==1)
            return false;
        if(n==2 || n==3)
            return true;
        if(n%2 == 0 || n%3 == 0)
            return false;
        for(int i=5;i*i<=n;i=i+6){
            if(n%i == 0 || n%(i+2) == 0)
                return false;
        }
        return true;
    }

    //find all prime factor
    public static List<Integer> primeFactors(int n){
        List<Integer> result = new ArrayList<>();
        for(int i=2;i<n;i++){
            if(isPrime(i)){
                int x = i;
                while (n%x==0){
                    result.add(i);
                    x = x*i;
                }
            }
        }
        return result;
    }
    //optimized
    public static List<Integer> primeFactorsV1(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i=2;i*i<=n;i++){
            while (n%i==0){
                result.add(i);
                n=n/i;
            }
        }
        if(n>1){
            result.add(n);
        }
        return result;
    }
    //further optimization
    public static List<Integer> primeFactorsV2(int n) {
        List<Integer> result = new ArrayList<>();
        while (n%2==0){
            result.add(2);
            n=n/2;
        }
        while (n%3==0){
            result.add(3);
            n=n/3;
        }
        for (int i=5;i*i<=n;i=i+6){
            while (n%i==0){
                result.add(i);
                n=n/i;
            }
            while (n%i+2==0){
                result.add(i);
                n=n/i+2;
            }
        }
        if(n>3){
            result.add(n);
        }
        return result;
    }
}
