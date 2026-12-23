package com.gyan.datastructure.string;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringSearchTest {

    @Test
    void naiveSearch() {
        String text = "TTAAGTAAT";
        String pattern = "AAG";
        System.out.println(StringSearch.naiveSearch(text,pattern));
    }

    @Test
    void hash() {
        String pattern = "AAC";
        System.out.println(StringSearch.hash(pattern));
    }

    @Test
    void getAscii() {
        System.out.println((26*(26%31))%31);
    }

    @Test
    void robinKarpSearch() {
        String text = "TTAAGTAAT";
        String pattern = "AAG";
        System.out.println(StringSearch.robinKarpSearch(text,pattern));
    }

    @Test
    void testRobinKarpSearch() {
        String text = "AABAABBAABABBAAAB!";
        String pattern = "AAAB";
        System.out.println(StringSearch.robinKarpSearch(text,pattern));
    }

    @Test
    void createPartialTable() {
        int[] table = StringSearch.createPartialTable("AAFABAAFAB");
        Utility.printArray(table);
    }

    @Test
    void KMP() {
        String text = "AABAABBAABABBAAAB!";
        String pattern = "AAAB";
        System.out.println(StringSearch.KMP(text,pattern));
    }
    @Test
    void substring() {

        String pattern = "abcd";
        System.out.println(pattern.substring(0,1));
    }

    @Test
    void testNaiveSearch() {
        String text = "aabbaaabab";
        String pattern="aaba";
        System.out.println(StringSearch.naiveSearch(text,pattern));
    }

    @Test
    void generateSubstring() {
        System.out.println(StringSearch.generateSubstring("abc"));
    }

    @Test
    void generateSubstringV1() {
        System.out.println(StringSearch.generateSubstringV1("abc"));
    }
}
