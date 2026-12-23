package com.gyan.util;

public class StringUtil {

    public static String swap(String s,int i,int j){
        char[] charArray = s.toCharArray();
        char temp = charArray[i];
        charArray[i]=charArray[j];
        charArray[j] = temp;
        return new String(charArray);
    }


    public static void main(String[] args) {
        String s = "abc";
        s =swap(s,0,2);
        System.out.println(s);
        s =swap(s,0,2);
        System.out.println(s);
    }
}
