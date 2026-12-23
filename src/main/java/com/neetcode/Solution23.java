package com.neetcode;

public class Solution23 {
    public static String solve1(String str){
        int i=0;
        int count=0;
        StringBuilder sb = new StringBuilder();
        while (i<str.length()){
            int j=i+1;
            count=1;
            while (count<9 && j< str.length() && str
                    .charAt(i) == str.charAt(j)){
                count++;
                j++;
            }
            sb.append(count);
            sb.append(str.charAt(i));
            i=j;


        }
        return sb.toString();
    }
}
