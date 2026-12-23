package com.neetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseWordInString {

    public static String solve(String text){
        List<String> words = new ArrayList<>();
        int startOfWord=0;
        for (int i=0;i<text.length();i++){
            if(text.charAt(i) == ' '){
                words.add(text.substring(startOfWord,i));
                startOfWord = i;
            }else if(text.charAt(startOfWord) == ' '){
                words.add(" ");
                startOfWord = i;
            }
        }
        words.add(text.substring(startOfWord));
        Collections.reverse(words);
        return String.join("",words);
    }
}
