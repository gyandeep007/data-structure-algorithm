package com.gyan.problemsolving;

public class ArrayStringProblem {
    public static void substring(String word){
        for (int i = 0; i <word.length() ; i++) {
            for (int j = i+1; j <=word.length() ; j++) {
                System.out.println(word.substring(i,j));
            }
        }
    }
}
