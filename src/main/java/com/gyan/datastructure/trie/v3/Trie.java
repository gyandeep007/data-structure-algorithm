package com.gyan.datastructure.trie.v3;

import java.util.ArrayList;
import java.util.List;

public class Trie {
    Node root;

    public Trie(){
        root = new Node(' ');
    }

    public void insert(String word){
        Node current=root;
        for (char c:word.toCharArray()){
            if(!current.hasChild(c)){
                current.addChild(c);
            }
            current=current.getChild(c);
        }
        current.setWord(true);
    }

    public boolean lookup(String word){
        Node current = root;
        for (char c:word.toCharArray()){
            if(!current.hasChild(c)){
                return false;
            }
        }
        return current.isWord();
    }
    public void preorder(){
        Node current = root;
        List<String> words = new ArrayList<>();
        for (Node child:current.getChildren()){
            preorder(child,"",words);
        }
        System.out.println(words);
    }
    public void preorder(Node root, String word, List<String> words){
        word = word+root.getValue();
        if(root.isWord()){
            words.add(word);
        }
        for (Node child: root.getChildren())
            preorder(child,word,words);
    }

    public void remove(String word){
        remove(root,word,0);
    }

    private void remove(Node root, String word,int index) {
        if(index == word.length()){
            root.setWord(false);
            return;
        }

        char ch = word.charAt(index);
        Node child = root.getChild(ch);
        if(child == null)
            return;
        remove(child,word,index+1);
        if(!child.hasChildren() && !child.isWord())
            child.removeChild(ch);
    }
}
