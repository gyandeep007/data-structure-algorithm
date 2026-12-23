package com.gyan.datastructure.trie.v1;

import java.util.ArrayList;
import java.util.List;

public class Trie {
    private Node root;

    public Trie(){
        root = new Node("");
    }

    public List<String>  autoComplete(String prefix){
        List<String > autoCompleteList = new ArrayList<>();
        Node current = root;
        for (int i = 0; i <prefix.length() ; i++) {
            char c = prefix.charAt(i);
            int index = c-'a';
            if(current.children[index] == null)
                return autoCompleteList;
            current = current.children[index];
        }
        collect(current,prefix,autoCompleteList);
        return autoCompleteList;
    }

    private void collect(Node node, String prefix, List<String> autoCompleteList) {

        if(node == null)
            return;
        if(node.isLeaf()){
            autoCompleteList.add(prefix);
            //return;
        }
        for (Node child : node.children) {
            if(child == null)
                continue;
            collect(child,prefix+child.getCharacter(),autoCompleteList);
        }
    }

    public List<String> sort(){
        return autoComplete("");
    }

    public void insert(String key){
        Node current = root;
        for (int i = 0; i <key.length() ; i++) {
            char c = key.charAt(i);
            int index = c-'a';
            if(current.getChild(index) == null){
                Node node = new Node(String.valueOf(c));
                current.children[index]=node;
                current = node;
            }else{
               current = current.children[index];
            }
        }
        current.leaf = true;
    }

    public boolean search(String key){
        Node current = root;
        for (int i = 0; i <key.length() ; i++) {
            char c = key.charAt(i);
            int index = c-'a';
            if(current.children[index] == null)
                return false;
            current = current.children[index];
        }
        return current.isLeaf();
    }

    public void remove(String word){
        remove(root,word,0);
    }

    public void remove(Node root,String word,int index){
        if(index == word.length()) {
            System.out.println(root.getCharacter());
            return;
        }

        for (int i = 0; i <26 ; i++) {
            if(root.children[i] != null) {
                remove(root.children[i], word, index + 1);
            }
        }
        System.out.println(root.getCharacter());
    }



    public void traverse(){
        traverse(root);
    }

    public void traverse(Node root){
        System.out.println(root.getCharacter());

        for (int i = 0; i <26 ; i++) {
            if(root.getChild(i) != null){
                traverse(root.getChild(i));
            }
        }
    }
}
