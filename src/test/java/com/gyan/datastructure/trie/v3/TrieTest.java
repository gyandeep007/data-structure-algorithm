package com.gyan.datastructure.trie.v3;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    void insert() {
        Trie trie = new Trie();
        trie.insert("cat");
        trie.insert("car");
        trie.insert("boy");
        trie.insert("care");
        trie.preorder();
        trie.remove("car");
        trie.preorder();
    }

    @Test
    void stringOrderTest(){
        String[] words = {"cat","apple","boy"};
        Set<String> set = new HashSet<>();
        for (String word : words){
            set.add(word);
        }
        System.out.println(set);
    }
}
