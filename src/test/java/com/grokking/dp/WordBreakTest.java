package com.grokking.dp;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordBreakTest {

    @Test
    void wordBreak() {
        List<String> words = Arrays.asList("aaaa","aa");
        String word = "aaaaaaa";
        WordBreak wordBreak = new WordBreak();
        boolean result = wordBreak.wordBreak(word, words);
        System.out.println(result);
    }

    @Test
    void wordBreak1() {
        List<String> words = Arrays.asList("leet","code");
        String word = "leetcode";
        WordBreak wordBreak = new WordBreak();
        boolean result = wordBreak.wordBreak(word, words);
        System.out.println(result);
    }

    @Test
    void wordBreak2() {
        String s = "catsanddog";
        List<String> words = Arrays.asList("cat", "cats", "and", "sand", "dog");
        List<String> list = WordBreak.wordBreak2(s, words);
        System.out.println(list);
    }
}
