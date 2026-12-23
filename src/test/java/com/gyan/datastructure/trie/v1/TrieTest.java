package com.gyan.datastructure.trie.v1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    void search() {
        Trie trie = new Trie();
        trie.insert("air");
        trie.insert("apple");
        trie.insert("approve");
        System.out.println(trie.sort() );
    }

    @Test
    void traverse() {
        Trie trie = new Trie();
        trie.insert("air");
//        trie.insert("apple");
//        trie.insert("approve");
        trie.traverse();
    }

    @Test
    void remove() {
        Trie trie = new Trie();
        trie.insert("car");
//        trie.insert("apple");
//        trie.insert("approve");
        trie.remove("car");
    }

    @Test
    void sort() {
        Trie trie = new Trie();
        trie.insert("air");
        trie.insert("boy");
        trie.insert("airplane");
        trie.insert("apple");
        trie.insert("approve");
        System.out.println(trie.sort() );
    }
}
