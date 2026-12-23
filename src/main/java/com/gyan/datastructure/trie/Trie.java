package com.gyan.datastructure.trie;

public class Trie {
    TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    public void insert(String word){
        if(word == null || word.isEmpty())
            throw new IllegalArgumentException("word is empty");
        TrieNode current = root;
        char letter=' ';
        int index = -1;
        for (int i = 0; i <word.length() ; i++) {
            letter = word.charAt(i);
            index = TrieUtil.getIndex(letter);
            if(current.children[index] == null){
                TrieNode node = new TrieNode();
                current.children[index] = node;
                current = node;
            }else{
                current = current.children[index];
            }
        }
        current.isWord = true;
    }

    public boolean search(String word){
        TrieNode current = root;
        char letter=' ';
        int index = -1;
        for (int i = 0; i <word.length() ; i++) {
            letter  = word.charAt(i);
            index = TrieUtil.getIndex(letter);
            if(current.children[index] == null)
                return false;

            current = current.children[index];
        }
        if(current.isWord == true)
            return true;

        return false;

    }
   // we are simple just updating is word to false but not deleting the node;
    public boolean delete(String word) {
        TrieNode current = root;
        char letter = ' ';
        int index = -1;
        for (int i = 0; i < word.length(); i++) {
            letter = word.charAt(i);
            index = TrieUtil.getIndex(letter);
            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }
        if(current.isWord == false)
            return false;

        current.isWord = false;
        return true;
    }

    // with deletion of node
    public void deleteV1(String key){
        root = delete( root, key, 0);
    }

    private TrieNode delete(TrieNode root, String key, int i) {
        if(root == null)
            return null;
        if(i == key.length()){
            root.isWord = false;
            if(isEmpty(root)){
                root = null;
            }
            return root;
        }
        int index = key.charAt(i)-'a';
        root.children[index] = delete(root.children[index],key,i+1);
        if(isEmpty(root)&& !root.isWord)
            root = null;
        return root;
    }

    private boolean isEmpty(TrieNode root) {
        for (int i = 0; i <26 ; i++) {
            if(root.children[i] != null)
                return false;
        }
        return true;
    }




    @Override
    public String toString() {
        return "Trie{" +
                "root=" + root +
                '}';
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("cat");
        trie.insert("dog");
        trie.insert("son");
        trie.insert("so");
        trie.insert("cab");
        String word = "cab";
        System.out.println(word+" found "+trie.search(word));

     //   System.out.println(word+" deleted "+ trie.delete(word));
     //   System.out.println(word+" found "+trie.search(word));
       // System.out.println(trie);


    }
}
