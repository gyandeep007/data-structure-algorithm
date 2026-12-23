package com.neetcode;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GroupAnagramsTest {

    @Test
    void sort() {

        String[] words = {"yo","act","flop","tac","cat","oy","olfp"};
        System.out.println();
        ArrayUtil.printArray(words,0,words.length-1);
        GroupAnagrams.sort(words);
        System.out.println();
        ArrayUtil.printArray(words,0,words.length-1);
    }
}
