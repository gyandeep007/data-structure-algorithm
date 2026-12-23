package com.gyan.problemsolving.recursion;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecursionTest {

    @Test
    void solve1() {
        int n=7;
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <=n ; i++) {
            list.add(i);
        }
        int k=3;
        System.out.println( Recursion.solve1(list,0,k));
    }

    @Test
    void solve2() {
        int N =5;
        int k =2;
        System.out.println(Recursion.solve2(N,k));
    }

    @Test
    void solve3() {
        Recursion.solve3(4,0,0,"");
    }

    @Test
    void solve4() {
        Recursion.solve4(3,3,"");
    }

    @Test
    void solve5() {
        Recursion.solve5("ab",0,"");
    }

    @Test
    void solve6() {
      //  System.out.println(Math.pow(2,3));
        System.out.println(Recursion.solve6(2,2));
    }

    @Test
    void solve7() {
        Recursion.solve7(20,'A','B','C');
    }

    @Test
    void solve8() {
        List<List<Character>> output = new ArrayList<>();
        char[] arr = {'a','b','c'};
        Recursion.solve8(arr,0,output);
        System.out.println(output);
    }
}
