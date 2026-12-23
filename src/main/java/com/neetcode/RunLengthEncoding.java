package com.neetcode;

public class RunLengthEncoding {


    public static String solve(String str){
        char[] result = new char[2*str.length()];
        int k=0;
        int length=1;
        for (int i = 1; i <str.length() ; i++) {
            if(str.charAt(i) != str.charAt(i-1) || length == 9){

                result[k++] =(char) (length+'0');
                result[k++] = str.charAt(i-1);
                length=1;
            }else{
                length++;
            }
        }

        result[k++] =(char) (length+'0');
        result[k++] = str.charAt(str.length()-1);

        StringBuilder sb = new StringBuilder();
        for (int i=0;i<k;i+=2){
            sb.append(result[i]);
            sb.append(result[i+1]);
        }
        return  sb.toString();
    }
}
