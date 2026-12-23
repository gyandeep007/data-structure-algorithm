package com.grokking.dp;

import java.util.*;

public class Solution {
    Trie trie = new Trie();
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(word->word.length()));
        List<String> output = new ArrayList<>();
        for(String word:words){
            if(isConcatenated(word)){
                output.add(word);
            }else{
                trie.insert(word);
            }
        }
        return output;
    }

    public boolean isConcatenated(String word){
        if(word.isEmpty()){
            return true;
        }
        Trie node=trie;
        for(int i=0;i<word.length();i++){
            if(node.children.get(word.charAt(i)) ==null){
                return false;
            }
            node=node.children.get(word.charAt(i));
            if(node.isWord && isConcatenated(word.substring(i+1))){
                return true;
            }
        }
        return false;
    }

    static class Trie{
        boolean isWord=false;
        Map<Character,Trie> children = new HashMap<>();

        public void insert(String word){
            Trie node=this;
            for(char c:word.toCharArray()){
                if(!node.children.containsKey(c)){
                    node.children.put(c,new Trie());
                }
                node = node.children.get(c);
            }
            node.isWord=true;
        }
    }

    public int[] countZeroAndOne(String str){
        int[] count = new int[2];
        for(int i=0;i<str.length();i++){
            ++count[str.charAt(i)-'0'];
        }
        return count;
    }

    public int longestPalindromeSubseq(String s) {
      String t = reverse(s);
      int[][] dp = new int[s.length()+1][s.length()+1];
      for (int i=1;i<s.length()+1;i++){
          for (int j=1;j<s.length()+1;j++){
              if(s.charAt(i)==t.charAt(j)){
                  dp[i][j] = 1+dp[i-1][j-1];
              }else {
                  dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
              }
          }
      }
      return dp[s.length()][s.length()];
    }

    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }



}
