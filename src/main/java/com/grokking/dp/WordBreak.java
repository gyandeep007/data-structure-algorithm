package com.grokking.dp;

import java.util.*;

public class WordBreak {

        public boolean wordBreak(String s, List<String> wordDict) {
            Trie trie = new Trie();
            for(String word:wordDict){
                trie.insert(word);
            }
            Node current = trie.getRoot();
            for(char c:s.toCharArray()){
                if(current==null || !current.hasChild(c)){
                    return false;
                }
                current=current.getChild(c);
                if( current.isWord){
                    current.isWord=true;
                    current=trie.getRoot();
                }

            }
            return current.isWord || current.val == ' ';
        }

        static class Trie{
            Node root;

            public Trie(){
                root = new Node(' ');
            }

            public void insert(String word){
                Node current = root;
                for(char c:word.toCharArray()){
                    if(!current.hasChild(c)){
                        current.addChild(c);
                    }
                    current = current.getChild(c);
                }
                current.isWord=true;
            }

            public Node getRoot(){
                return root;
            }

        }

        static class Node{
            char val;
            Map<Character,Node> children = new HashMap<>();
            boolean isWord=false;
            boolean isUsed=false;

            public Node(char val){
                this.val=val;
            }

            public void addChild(char val){
                children.put(val,new Node(val));
            }
            public boolean hasChild(char val){
                return children.containsKey(val);
            }
            public Node getChild(char val){
                return children.get(val);
            }

        }
      //Given a string s and a dictionary of strings wordDict,
     // return all possible sentences by inserting spaces into s so that each word is in the dictionary.
      public static List<String> wordBreak2(String s, List<String> wordDict) {
          Set<String> wordSet = new HashSet<>(wordDict);
          Map<Integer, List<String>> memo = new HashMap<>();
          return dfs(s, 0, wordSet);
      }
    public static List<String> dfs(String s, int start, Set<String> wordSet){
            List<String> word = new ArrayList<>();
            if(start == s.length()){
                word.add("");
                return  word;
            }

            for (int end=start+1;end<=s.length();end++){
                String prefix = s.substring(start,end);
                if(wordSet.contains(prefix)){
                  List<String> suffixes =  dfs(s,end,wordSet);
                  for (String suffix:suffixes){
                      String sentence = prefix+(suffix.isEmpty()?"":" "+suffix);
                      word.add(sentence);
                  }
                }
            }
            return word;
    }
}
