package com.gyan.algorithm.bitmasking;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BitOperation {


    // check kth bit is set or not
    public static boolean solve1(int n,int k){
        int mask = (1<<(k-1));
       if((n & mask) != 0){
           return true;
       }
        return false;
    }
    //checking odd using bit operator
    public static boolean checkOdd(int n){
        int bitMask = 1;

        return (n&bitMask) == 1?true:false;

    }

    //get ith bit of a number
    public static int getNthBit(int n,int i){
      int bitMask = 1;
        System.out.println("result"+(n&(bitMask<<i)));
      return (n&(bitMask<<i))==0?0:1;
    }

    //set ith bit of number n
    public static int setIthBit(int n,int bitPosition){
        int bitMask = 1<<bitPosition;

        return n | bitMask;
    }

    //clear ith position bit of a number
    public static int clearIthBit(int n,int bitPosition){
        int bitMask = ~(1<<bitPosition);
        return n & bitMask;
    }

    //clear bit in range
    public static int clearBitRange(int n,int startPosition,int endPosition){
        int a = -1<<endPosition;
        int b = 1<<startPosition-1;
        int bitMask = a|b;
        return n&bitMask;
    }
    //check a number is power of 2 or not
    public static boolean checkPower(int n){
        return (n & (n-1))==0?true:false;
    }
    //count number of set bits in number
    // time complexity proportional to number of bit 32 bit or 64 bit
    public static int countSetBits(int n){
        int count = 0;
        while (n>0){
            if((n&1) == 1)
                count++;
            n=n>>1;
        }
        return count;

    }

    // another way to count number of set bits
    // brian kerningam algorithm
    public static int countSetBitsV1(int n){
        int count = 0;
        while (n>0){
            n= n&(n-1);
            count++;

        }
        return count;
    }

    //fast exponentiation a power of n
    public static long exponent(int a,int n){
        long ans =1;
        while (n>0){
            if((n&1)!= 0){
                ans=ans*a;
            }
            a=a*a;
            n=n>>1;
        }
        return ans;
    }


    //decimal to binary
    public static String toBinaryV1(int n){
        StringBuilder sb = new StringBuilder();
        while (n>0){
            sb.append(n%2);
            n=n>>1;
        }
        return sb.reverse().toString();
    }
    public static int firstSetBit(int n){
        int mask=1;
        for (int i=0;i<=Math.log(n)+1;i++){
            if((n&(mask<<i))>0){
                return i;
            }
        }
        return -1;
    }

    public static void solve(int n){
        Stack<Integer> stack = new Stack<>();
        while (n>0){
            int remainder = n%10;
            stack.push(remainder);
            n = n/10;

        }
        while (!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }

    public static void swap(int[] numbers){
        numbers[0] = numbers[0]^numbers[1];
        numbers[1] = numbers[0]^numbers[1];
        numbers[0] = numbers[0]^numbers[1];
    }

    public static List<List<Character>> solve(String s){
        int n = s.length();
        int count = (int)Math.pow(2,n);
        List<List<Character>> subsets = new ArrayList<>();
        for(int i=0;i<count;i++){
            List<Character> subset = new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j)) != 0){
                   subset.add(s.charAt(j));
                }
            }
            subsets.add(subset);
        }
        return subsets;
    }

    public static int leftShift(int n){
        return n<<1;
    }
    public static int rightShift(int n){
        return n>>1;
    }
}
