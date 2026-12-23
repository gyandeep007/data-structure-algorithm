package com.neetcode;

public class InterweavingStrings {

    public static boolean solve(String s1,int idx1,String s2,int idx2,String s3,int idx3){
        if(idx3 == s3.length()){
            return true;
        }
        boolean first = false;
        if(idx1<s1.length() && s1.charAt(idx1) == s3.charAt(idx3)){
            first = solve(s1,idx1+1,s2,idx2,s3,idx3+1);
        }
        boolean second = false;
        if(idx2<s2.length() && s2.charAt(idx2) == s3.charAt(idx3)){
            second = solve(s1,idx1,s2,idx2+1,s3,idx3+1);
        }
        return first||second;
    }
}
