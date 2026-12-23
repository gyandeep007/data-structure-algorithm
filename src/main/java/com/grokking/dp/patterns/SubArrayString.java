package com.grokking.dp.patterns;

public class SubArrayString {

    public static int subString(String str){
        int count=0;

        for (int i=0;i<str.length();i++){
            for (int j=1;j<=str.length()-i;j++){
                if(isPalindrome(str.substring(i,i+j))){
                    count++;
                }
            }
        }
        return count;
    }

    public static boolean isPalindrome(String s){
        int i=0;
        int j=s.length()-1;
        while (i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }


    public static void generateSubsetMethod1(String input){
        for (int i=0;i<input.length();i++){
            for (int j=i+1;j<=input.length();j++){
                System.out.println(input.substring(i,j));
            }
        }
    }

    public static void generateSubsetMethod2(String input){
        for (int i=input.length();i>0;i--){
            for (int j=i-1;j>=0;j--){
                System.out.println(input.substring(j,i));
            }
        }
    }

}
