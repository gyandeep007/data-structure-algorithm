package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromePartitionTest {

    @Test
    void minCut() {
      //  System.out.println(PalindromePartition.minCut("eegiicgaeadbcfacfhifdbiehbgejcaeggcgbahfcajfhjjdgj"));
        System.out.println(PalindromePartition.minCut("ab"));
    }

    @Test
    void partitionString() {
        PalindromePartition.partitionString("abcd",0,3);
    }

    @Test
    void solve() {
        int noonabbad = PalindromePartition.solve("aab");
        System.out.println(noonabbad);
    }

    @Test
    void testSolve() {
        int noonabbad = PalindromePartition.solve("aab");
        System.out.println(noonabbad);
    }
}
