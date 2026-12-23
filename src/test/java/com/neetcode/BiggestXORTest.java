package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BiggestXORTest {



    @Test
    void solve() {
       // int[] arr = {3,10};
        int[] arr = {3,10,5,8,2,25};
        BiggestXOR obj = new BiggestXOR();
        System.out.println(obj.solve(arr));
    }

    @Test
    void solve1() {
        int i=0;
        System.out.println((1<<2));
    }

    @Test
    void testSolve() {
        BiggestXOR obj = new BiggestXOR();
        String input = "1001";
        System.out.println(obj.solve(input));
    }
}
