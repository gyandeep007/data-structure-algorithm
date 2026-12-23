package com.gyan.algorithm.dynamicprogramming.v1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecursionTest {

    @Test
    void solve1V1() {
        String str = "abc";
        int length = str.length();
        List<String> output = new ArrayList<>();
        Recursion.solve1V1("abc",length,"",output);
        System.out.println(output);
    }
    @Test
    void solve1V2() {
        String str = "abc";
        int length = str.length();
        List<List<Character>> output = new ArrayList<>();
        List<Character> temp = new ArrayList<>();
        Recursion.solve1V2("abc",length,temp,output);
        System.out.println(output);
    }

    @Test
    void solve2V1() {
        Recursion.solve2V1("abc",3,"");
    }

    @Test
    void caseChange(){
        char c = 'a';
        System.out.println(Character.toLowerCase(c));
    }

    @Test
    void solve3V1() {
        Recursion.solve3V1("a1B2",4,"");
    }

    @Test
    void solve4V1() {
        Recursion.solve4V1(3,3,"");
    }

    @Test
    void solve5V1() {
        Recursion.solve5V1(0,0,5,"");
    }

    @Test
    void solve6V1() {
        int n=5;
        List<Integer> soldiers = new ArrayList<>();
        for (int i = 1; i <=n ; i++) {
            soldiers.add(i);
        }
        System.out.println(Recursion.solve6V1(soldiers,1,0));
    }
}
