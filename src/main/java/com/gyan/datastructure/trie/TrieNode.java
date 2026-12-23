package com.gyan.datastructure.trie;

import java.util.Arrays;

public class TrieNode {
    TrieNode[] children;
    boolean isWord;

    public TrieNode() {
        this.children = new TrieNode[26];//storing english word a->z
        isWord = false;
    }

    @Override
    public String toString() {
        return "TrieNode{" +
                "children=" + Arrays.toString(children) +
                '}';
    }
}
