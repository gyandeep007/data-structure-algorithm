package com.neetcode;

public class CaesarCipherEncryptor {


    public static String solve(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c:input.toCharArray()){
            sb.append(encrypt(c,2));
        }
        return sb.toString();
    }


    private static char encrypt(char c,int converter){
        int index = c-'a';
        return (char)('a'+(index+converter)%26);
    }
}
