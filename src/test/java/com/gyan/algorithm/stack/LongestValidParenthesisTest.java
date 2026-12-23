package com.gyan.algorithm.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestValidParenthesisTest {

    @Test
    void solve1() {
        String input = ")()()(";
        System.out.println(LongestValidParenthesis.solve1(input));
    }
}
