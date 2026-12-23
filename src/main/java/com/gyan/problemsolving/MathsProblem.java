package com.gyan.problemsolving;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class MathsProblem {
    static int[][] t;
    //calculate gcd
     public static int solve1(int a,int b){
         int smaller,bigger;
         if(a<=b){
             smaller = a;
             bigger = b;
         }else{
             smaller = b;
             bigger = a;
         }
         int temp=0;
         while (a>0) {
              temp = a;
             a = b % a;
             b= temp;
         }
         return temp;
     }

     // another way of computing
     public static int solve2(int a,int b){
         if(a==0)
             return b;
         return solve2(b%a,a);
     }

     //calculate binomial coefficient
    public static int solve3(int n,int r){
         if(r == 0 || n == r)
             return 1;
         return solve3(n-1,r-1)+solve3(n-1,r);
    }

    //adding memoization
    public static int solve4(int n,int r){
         if(r==0 || n==r)
             return 1;

         if(t[n][r] != -1) {
             System.out.println("getting value for cache for ["+n+"]"+"["+r+"]");
             return t[n][r];
         }

         return t[n][r] = solve4(n-1,r-1)+solve4(n-1,r);
    }

    //find minimum people to have probability having same birthday
    public static int solve5(){
         int peopleCount = 1;
         float diffBdayProb = 1;
         float num = 365;
         float den = 365;
         while (true){
             diffBdayProb = diffBdayProb*(num/den);
             if(diffBdayProb<0.5){
                break;
             }
             num = num-1;
             peopleCount=peopleCount+1;
         }
         return peopleCount;

    }

    //prime number brute force
    public static boolean solve6V1(int n){
        for (int i = 2; i <n ; i++) {
            if(n%i==0)
                return false;

        }
        return true;
    }
  //optimization
    public static boolean solve6V2(int n){
        for (int i = 2; i <Math.sqrt(n) ; i++) {
            if(n%i==0)
                return false;

        }
        return true;
    }

    //prime factorization
    public static void solve7(int n){
         int[] fac = new int[100];
         int[] exp = new int[100];
         int len=0;
         int d =2;
         while (n>1){
             int k=0;
             while (n%d==0){
                 n = n/d;
                 k++;
             }
             if(k>0){
                 fac[len]=d;
                 exp[len]=k;
                 len++;
             }
             d++;
         }
         StringBuilder sb = new StringBuilder();
        for (int i = 0; i <len ; i++) {
            sb.append(exp[i]+" power of "+fac[i]+" ");
        }
        System.out.println(sb.toString());
    }

    public static void getPermutations(String input,StringBuilder  result,List<String> results){
         if(input.length()==0){
             results.add(result.toString());
             return ;
         }
         for (int i=0;i<input.length();i++){
             result.append(input.charAt(i));
             String temp = input.substring(0,i)+input.substring(i+1);
             getPermutations(temp,result,results);
             result.deleteCharAt(result.length()-1);
         }
    }

    public static void getPermutations(int[] input,int index,int start,int end,List<String> results){
        if(index== end){
            StringBuilder sb = new StringBuilder();
            for (int num:input)
                sb.append(num);
            results.add(sb.toString());
            return ;
        }
        for (int i=start;i<=end;i++){
            swap(input,index,i);
            getPermutations(input,index+1,start+1,end,results);
            swap(input,index,i);
        }
    }

    public static void swap(int[] arr,int i,int j){
         int temp = arr[i];
         arr[i]=arr[j];
         arr[j]=temp;
    }

    //count digits
    public static int solve8(int n){
         return 1+(int)Math.log10(n);
    }

    //print all factors of given number
    public static List<Integer> solve9(int n){
         int limit = (int)Math.sqrt(n);
         List<Integer> factors = new ArrayList<>();
         for (int i=1;i<=limit;i++){
             if(n%i==0){
                 factors.add(i);
                 factors.add(n/i);
             }
         }
         return factors;
    }

    public static String fractionToDecimal(int numr, int denr)
    {
        // Initialize result
        String res = "";

        // Create a map to store already
        // seen remainders. Remainder is
        // used as key and its position in
        // result is stored as value.
        // Note that we need position for
        // cases like 1/6.  In this case,
        // the recurring sequence doesn't
        // start from first remainder.
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.clear();

        // Find first remainder
        int rem = numr % denr;

        // Keep finding remainder until
        //  either remainder becomes 0 or repeats
        while ((rem != 0) && (!mp.containsKey(rem)))
        {
            // Store this remainder
            mp.put(rem, res.length());

            // Multiply remainder with 10
            rem = rem * 10;

            // Append rem / denr to result
            int res_part = rem / denr;
            res += String.valueOf(res_part);

            // Update remainder
            rem = rem % denr;
        }

        if (rem == 0)
            return "";
        else if (mp.containsKey(rem))
            return res.substring(mp.get(rem));

        return "";
    }


    public static double addDecimal(double a ,double b){
         return a*b;
    }

    public static void random(int upperBound){
        Random random = new Random();
         for (int i=0;i<10;i++){
             System.out.println(random.nextInt(upperBound));
         }
    }
}
