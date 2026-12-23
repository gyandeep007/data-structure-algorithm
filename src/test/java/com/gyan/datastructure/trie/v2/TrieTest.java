package com.gyan.datastructure.trie.v2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    void traverse() {
        Trie trie = new Trie();
        trie.insert("care");
        trie.insert("car");
        trie.insert("careful");
        trie.insert("egg");
        System.out.println(trie.findWords(""));
    }
}
