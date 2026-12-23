package com.neetcode;

public class Solution22 {
    public static String solve1(String str,int key){
        int start = 'a';
        key = key%26;
        StringBuilder sb = new StringBuilder();
        for(char c:str.toCharArray()){
         //   int temp = (c+key)
            int next = c+key;
                    if(next<=122){
                        sb.append((char) next);
                    }else {
                        sb.append((char)(96+ next%122));
                    }

        }
        return sb.toString();
    }
}
