package com.grokking.twopointer;

import java.util.HashMap;
import java.util.Map;

public class Problem {
    //reverse word in string
    public static String reverseWords(String sentence) {
        String[] words = sentence.split(" ");
        int i=0;
        int j=words.length-1;
        while(i<j){
            String temp = words[i];
            words[i] = words[j];
            words[j] = temp;
            i++;
            j--;
        }
        // Replace this placeholder return statement with your code
        return String.join(" ",words);
    }


    public static boolean validWordAbbreviation(String word, String abbr) {


        int count=0;

        int i=0;
        while (i<abbr.length()){
            if(Character.isLetter(abbr.charAt(i))){
                count++;
                i++;
            }else if(Character.isDigit(abbr.charAt(i))){
                StringBuilder sb = new StringBuilder();
              while (i<abbr.length() &&!Character.isLetter(abbr.charAt(i))){
                  sb.append(abbr.charAt(i));
                  i++;
              }
              count+=Integer.parseInt(sb.toString());
            }
        }
            return word.length() == count;
    }
    public static boolean validWordAbbreviationV1(String word, String abbr) {

        // Replace the following return statement with your code
        int i=0;
        int j=0;
        while(i<word.length() && j<abbr.length()){
            if(word.charAt(i) == abbr.charAt(j)){
                i++;
                j++;
                continue;
            }
            if(Character.isLetter(abbr.charAt(j)) && word.charAt(i) != abbr.charAt(j)){
                return false;
            }
            if(abbr.charAt(j) == '0'){
                return false;
            }
            StringBuilder sb = new StringBuilder();
            while( j<abbr.length() && abbr.charAt(j)>='0' && abbr.charAt(j)<='9' ){
                sb.append(abbr.charAt(j));
                j++;
            }
            int count = Integer.parseInt(sb.toString());
            i+=count;
        }
        return i == word.length();
    }


    public static boolean isStrobogrammatic (String num)
    {
        Map<String,String> map = new HashMap<>();
        map.put("0","0");
        map.put("1","1");
        map.put("6","9");
        map.put("9","6");
        map.put("8","8");
        int i=0;
        int j=num.length()-1;
        while(i<=j){
            String first = String.valueOf(num.charAt(i));
            String second = map.get(String.valueOf(num.charAt(j)));
            if(!first.equals(second)){
                return false;
            }
            i++;
            j--;
        }


        // Replace this placeholder return statement with your code
        return true;
    }

    public static int minMovesToMakePalindrome(String s) {

        char[] input = s.toCharArray();
        int i=0;
        int j=input.length-1;
        int moves=0;
        while (i<j){
            if(input[i] == input[j]){
                i++;
                j--;
                continue;
            }
            int k=j;
            while (k>i && input[i] != input[k]){
                k--;
            }
            while (k<j){
                char temp = input[k];
                input[k]=input[k+1];
                input[k+1] = temp;
                k++;
                moves++;
            }
            i++;
            j--;
        }
        return moves;
    }


}
