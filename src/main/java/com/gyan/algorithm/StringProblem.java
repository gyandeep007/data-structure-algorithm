package com.gyan.algorithm;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.*;

public class StringProblem {

    public static int firstNonRepeatingCharacter(String word){
        Map<Character,Integer> map = new HashMap<>();
        char[] charArray = word.toCharArray();

        for(char letter:charArray){
            map.put(letter,map.getOrDefault(letter,0)+1);
        }
        for (int i=0;i<charArray.length;i++){
            if(map.get(charArray[i]) == 1){
                return i;
            }
        }

        return -1;

    }
    public static void totalGeneratedPermutations(String input,String output){
        if(input.length() == 0){
            System.out.println(output);
            return;
        }

        for(int i=0;i<input.length();i++){
            output=output+input.charAt(i);
            totalGeneratedPermutations(input.substring(i+1),output);
        }
    }
    public static void main(String[] args) {
        String word = "xyz";
        totalGeneratedPermutations(word,"");
   }


    public static boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length())return false;

        HashMap<Character,Character> hm1 = new HashMap<>();
        HashMap<Character,Character> hm2 = new HashMap<>();

        for(int i=0;i<s.length();i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            if(hm1.containsKey(ch1) && hm1.get(ch1) != ch2){
                return false;
            }
            if(hm2.containsKey(ch2) && hm2.get(ch2) != ch1){
                return false;
            }
            hm1.put(ch1,ch2);
            hm2.put(ch2,ch1);
        }
        return true;
    }

    public static String canonicalForm(String s){
        Map<Character,Integer> map = new HashMap<>();
        int index=0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <s.length() ; i++) {
            char ch = s.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch,++index);
            }
            sb.append(map.get(ch));
        }
        return sb.toString();
    }

    //alien dictionary
    public static boolean isAlienSorted(String[] words,String order){
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i <order.length() ; i++) {
            map.put(order.charAt(i),i);
        }
        for (int i = 1; i < words.length ; i++) {
            if(words[i-1] != words[i] && !isSmaller(words[i-1],words[i],map ))
                return false;
        }
        return true;
    }
    public static boolean isSmaller(String a,String b,Map<Character,Integer> map){
        int len = Math.min(a.length(),b.length());
        for (int i = 0; i <len ; i++) {
            if(a.charAt(i) != b.charAt(i))
                return map.get(a.charAt(i))<map.get(b.charAt(i));
        }
        return a.length()<b.length();
    }

    public static List<List<String>> groupStrings(String[] strings) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strings) {
            String wordKey = getWordKey(str);
            if (!map.containsKey(wordKey)) {
                map.put(wordKey, new LinkedList<>());
            }
            map.get(wordKey).add(str);
        }
        List<List<String>> result = new ArrayList<>();
        for (String k : map.keySet()) {
            result.add(map.get(k));
        }
        return result;
    }

    private static String getWordKey(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length() - 1; i++) {
            int tmp = str.charAt(i + 1) - str.charAt(i);
            if (tmp < 0) {
                tmp += 26;
            }
            sb.append(tmp);
        }
        return sb.toString();
    }

    //palindrome partitioning minimum cut
    public static   int solve(String input){
        int n = input.length();
        boolean[][] dp = new boolean[n][n];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],true);
        }
        for(int start=n-2;start>=0;start--){
            for(int end=start+1;end<n;end++){
                if(input.charAt(start)==input.charAt(end)){
                    dp[start][end] = dp[start+1][end-1];
                }else{
                    dp[start][end] = false;
                }
            }
        }

        int[] temp = new int[n];

        Arrays.fill(temp,input.length());
        temp[0]=0;
        for(int i=1;i<n;i++){
            temp[i] = 1+temp[i-1];
            for(int j=i-1;j>=0;j--){
                if(dp[j][i]){
                    if(j==0){
                        temp[i] = 0;
                    }else{
                        temp[i] = Math.min(temp[i],1+temp[j-1]);
                    }
                }
            }
        }
        return temp[n-1];
    }

    public static void getSmallerString(String str){
        for (int i=0;i<str.length();i++){
            System.out.println(str.substring(0,i)+str.substring(i+1));
        }
    }

}
