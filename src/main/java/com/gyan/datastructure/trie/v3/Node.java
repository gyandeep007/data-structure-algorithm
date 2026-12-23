package com.gyan.datastructure.trie.v3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Node {
    private char value;
    private Map<Character,Node> children=new HashMap<>();
    private boolean isWord;

    public Node(char value){
        this.value=value;
    }

    public boolean hasChild(char value){
        return children.containsKey(value);
    }

    public void addChild(char value){
        children.put(value,new Node(value));
    }

    public Node getChild(char value){
        return children.get(value);
    }

    public boolean isWord() {
        return isWord;
    }

    public void setWord(boolean word) {
        isWord = word;
    }

    public char getValue() {
        return value;
    }

    public void removeChild(char value){
        children.remove(value);
    }

    public boolean hasChildren(){
        return children.isEmpty();
    }

    public List<Node> getChildren(){
        return children.values().stream().collect(Collectors.toList());
    }
}
