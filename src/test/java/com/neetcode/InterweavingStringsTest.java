package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterweavingStringsTest {

    @Test
    void solve() {
        String s1 = "aaa";
        String s2 = "aaaf";
        String s3 = "aaafaaa";
        System.out.println(InterweavingStrings.solve(s1,0,s2,0,s3,0));
    }

    @Test
    void solve1() {
        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbcbcac";
        System.out.println(InterweavingStrings.solve(s1,0,s2,0,s3,0));
    }
}
