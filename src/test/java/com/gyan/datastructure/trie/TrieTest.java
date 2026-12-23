package com.gyan.datastructure.trie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    void deleteV1() {
        Trie  trie = new Trie();
        trie.insert("bad");
        trie.insert("bat");
        trie.insert("geek");
        trie.insert("zoo");
        System.out.println(trie);
        trie.deleteV1("zoo");
        System.out.println(trie);
        trie.deleteV1("bat");
        System.out.println(trie);

    }

    @Test
    void delete() {
    }
}
