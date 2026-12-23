package com.gyan.problemsolving;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class StringProblemTest {

    @Test
    void solve2() {
        String s1="abcd";
        String s2 = "da";
        System.out.println(StringProblem.solve2(s1,s2));
    }

    @Test
    void solve3() {
        String s1 = "abaac";
        String s2 = "aacba";
        System.out.println(StringProblem.solve3(s1,s2));
    }

    @Test
    void solve3V1() {
        String s1 = "abaac";
        String s2 = "aacba";
        System.out.println(StringProblem.solve3V1(s1,s2));
    }

    @Test
    void solve4V1T1() {
        String text = "abababcd";
        String pat = "ab";
        StringProblem.solve4V1(text,pat);
    }
    @Test
    void solve4V1T2() {
        String text = "abcabcd";
        String pat = "abcd";
        StringProblem.solve4V1(text,pat);
    }

    @Test
    void solve4V2() {
        String text = "abcabcd";
        String pat = "abcd";
        StringProblem.solve4V2(text,pat);
    }

    @Test
    void solve5() {
        String s1 = "abcd";
        String s2 = "cdab";
        System.out.println(StringProblem.solve5(s1,s2));
    }

    @Test
    void areAnagram() {
        String text = "geeksforgeeks";
        String pat = "frog";
  //      System.out.println(StringProblem.areAnagram(text,pat));
        LinkedList<Integer> list = new LinkedList<>();
        list.remove(new Integer(5));

    }

    @Test
    void groupAnagram() {
        String[] words = {"yo","act","flop","tac","cat","oy","olfp"};
        System.out.println(StringProblem.groupAnagram(words));
    }

    @Test
    void getLocation() {
        String text = "testthis is a testtest to see if testestest it works";
        String pattern = "test";
        System.out.println(StringProblem.getLocation(text,pattern));
    }

    @Test
    void underScorifySubstring() {
        String text = "testthis is a testtest to see if testestest it works";
        String pattern = "test";
        System.out.println(StringProblem.underScorifySubstring(text,pattern));
    }

    @Test
    void solve11() {
        String pattern = "xxyxxy";
        String text = "gogopowerrangergogopowerranger";
        System.out.println(StringProblem.solve11(pattern,text));
    }

    @Test
    void canonical() {
       // String input = "xcxyxx";
        String input = "acabaa";
        System.out.println(StringProblem.canonical(input));
    }

    @Test
    void solve17() {
        StringProblem.solve17("abca");
    }

    @Test
    void getSmallerString() {

        System.out.println('d'-3);
        System.out.println(StringProblem.getSmallerString("he","hello"));
        System.out.println(StringProblem.getSmallerString("hello","zz"));
        System.out.println(StringProblem.getSmallerString("hea","hex"));
    }

    @Test
    void solve19() {
        System.out.println(StringProblem.solve19("daze"));
    }

    @Test
    void solve20() {
        String[] words = {"abc","bcd","acef","xyz","az","ba","a","z"};
        System.out.println(StringProblem.solve20(words));
    }

    @Test
    void testSolve19() {
        System.out.println(StringProblem.solve19("foo"));
    }

    @Test
    void testSolve191() {
    }

    @Test
    void longestBalanceParenthesisV1() {
        System.out.println(StringProblem.longestBalanceParenthesisV1(")()())"));
    }

    @Test
    void solve21() {
        System.out.println(StringProblem.solve21("1201234"));
    }

    @Test
    void testSolve11() {
    }
}
