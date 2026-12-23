package com.gyan.algorithm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringProblemTest {

    @Test
    void canonicalForm() {
        String s = "aaaaabbbbbcccccdddddeeeee";
        String t = "pppppqqqqqrrrrrsssssttttt";
        String s1 = StringProblem.canonicalForm(s);
        String t1 = StringProblem.canonicalForm(t);
        System.out.println(s1==t1);

    }

    @Test
    void isAlienSorted() {
        String[] words = {"hello","leetcode"};
        String order = "hlabcdefgijkmnopqrstuvwxyz";
        System.out.println(StringProblem.isAlienSorted(words,order));
    }



    @Test
    void groupStrings() {
        String[] words = {"abc","bcd","acef","xyz","az","ba","a","z"};
        System.out.println(StringProblem.groupStrings(words));
    }

    @Test
    void testCanonicalForm() {
    }

    @Test
    void solve() {
        System.out.println(StringProblem.solve("a"));
    }

    @Test
    void getSmallerString() {
        StringProblem.getSmallerString("abc");
    }

    @Test
    void testCanonicalForm1() {
        String s = "aaaaabbbbbcccccdddddeeeee";
        System.out.println(Integer.parseInt(StringProblem.canonicalForm(s)));
    }
}
