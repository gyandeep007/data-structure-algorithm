package com.gyan.algorithm.array.partition.algorithm;

public class RollingHash {
    private static final long p=5;
    private static final long M=(long)1e9+9;

    public long computeHash(String s){
        long hash = 0;
        int n = s.length()-1;
        long p_power=1;
        for(char c:s.toCharArray()){
            hash=(hash+(c)*(int)Math.pow(p,n));
           // p_power = (p_power*p);
            n--;
        }
        return hash;
    }

    public long nextHash(String prev,char next){
        long hashPrev = computeHash(prev);
        int n = prev.length()-1;
        long a = prev.charAt(0);
        long b =(long) Math.pow(p,n);
        long c = (hashPrev-(a*b))*p;
        long hashNext =(long) c+(next);
        return hashNext;
    }

    public static void main(String[] args) {
        RollingHash obj = new RollingHash();
        System.out.println(obj.computeHash("abc"));
        System.out.println(obj.nextHash("abc",'d'));
    }
}
