package com.gyan.datastructure.trie.v2;

import java.util.HashMap;
import java.util.Map;

public class Node {
    private char value;
    Map<Character,Node> children=new HashMap<>();
    boolean isWord=false;

    public Node(char value){
        this.value=value;
    }

    public void addChild(char value){
        children.put(value,new Node(value));
    }

    public Node getChild(char value){
        return children.get(value);
    }

    public boolean hasChild(char value){
        return children.get(value) != null;
    }

    public void removeChild(char value){
        children.remove(value);
    }

    public Node[] getChildren(){
        return children.values().toArray(new Node[0]);
    }
    public char getValue(){
        return value;
    }

    public boolean isEmpty(){
       return children.size()==0;
    }

    public boolean isWord(){
        return isWord;
    }

}
