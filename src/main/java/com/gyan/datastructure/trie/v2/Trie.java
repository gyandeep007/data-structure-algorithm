package com.gyan.datastructure.trie.v2;

import javax.sql.rowset.serial.SerialStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Trie {
    Node root = new Node(' ');

    public void insert(String word){
        Node current = root;

        for (int i = 0; i <word.length() ; i++) {
            char val = word.charAt(i);
            if(!current.hasChild(val)){
                current.addChild(val);
            }
            current=current.getChild(val);
        }
        current.isWord=true;
    }

    public boolean search(String word){
        Node current = root;
        for (char c:word.toCharArray()){
            if(!current.hasChild(c)){
                return false;
            }
            current=current.getChild(c);
        }
       return current.isWord();
    }

    public void traverse(){
     traverse(root);
    }

    public void traverse(Node root){
        System.out.println(root.getValue());
        for (Node node:root.getChildren()){
            traverse(node);
        }
    }

    public void remove(String word){
       remove(root,word,0);
    }

    private void remove(Node root,String word,int index){
        if(index == word.length()){
            root.isWord=false;
            return;
        }



        if(root.hasChild(word.charAt(index))){
            remove(root.getChild(word.charAt(index)),word,index+1);
        }
        if(root.getChild(word.charAt(index)).isEmpty() && !root.getChild(word.charAt(index)).isWord() ){
            root.removeChild(word.charAt(index));
        }
    }

    public List<String> findWords(String prefix){
        if(prefix == null)
            return Collections.emptyList();
        Node lastNode = findLastNode(prefix);
        List<String> words = new ArrayList<>();
        findWords(lastNode,prefix,words);
        return words;
    }

    private void findWords(Node lastNode, String prefix, List<String> words) {
        if(lastNode == null)
            return;
        if(lastNode.isWord){
            words.add(prefix);
        }
        for(Node child:lastNode.getChildren()){
            findWords(child,prefix+child.getValue(),words);
        }
    }

    private Node findLastNode(String prefix){
        Node current = root;
        for (char c:prefix.toCharArray()){
            if(!current.hasChild(c))
                return null;
            current = current.getChild(c);
        }
        return current;
    }

    public Node getRoot(){
        return root;
    }

    public boolean hasChild(char val){
        return root.getChild(val) != null;
    }

    public Node getChild(char val){
        return root.getChild(val);
    }
}
