package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringDpTest {

    @Test
    void solve1() {
        System.out.println(StringDp.solve1("abcdce",6,"abc",3));
    }

    @Test
    void solve1V1() {
        String text = "abcdce";
        String pattern = "abc";
        System.out.println(StringDp.solve1V1(text,pattern));
    }
}
