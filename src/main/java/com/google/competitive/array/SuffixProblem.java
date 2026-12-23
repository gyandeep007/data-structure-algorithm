package com.google.competitive.array;

import java.util.BitSet;

public class SuffixProblem {

    public static String[] allSuffixes(String s){
        int length=s.length();
        int index=0;
        String[] suffixes = new String[length];
        while (index<length){

            suffixes[index]=s.substring(index);
            index++;
        }
        return suffixes;
    }

    public static String compareString(String s1,String s2){
        int i = 0;
        int j = 0;

        while (i<s1.length() && j<s2.length()){
            if(s1.charAt(i) < s2.charAt(j))
                return s1;
            else if(s1.charAt(i)>s2.charAt(j))
                return s2;
            else
            {
                i++;
                j++;
            }
        }
        if(i==s1.length())
            return s1;
        if(j==s2.length())
            return s2;
        return null;
    }

    public static void getBitMap(){
        BitSet bitSet = new BitSet();
        bitSet.set(2,true);
        System.out.println(bitSet.get(4));
    }
}
