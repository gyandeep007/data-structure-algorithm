package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseWordInStringTest {

    @Test
    void solve() {
        String text = "                         algoexpert  is    the    best!     ";
        System.out.println(ReverseWordInString.solve(text));
    }
}
