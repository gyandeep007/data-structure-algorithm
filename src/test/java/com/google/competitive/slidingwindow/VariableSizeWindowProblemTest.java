package com.google.competitive.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariableSizeWindowProblemTest {

    @Test
    void solve4V2() {
        String input = "abcabcbb";
        System.out.println(VariableSizeWindowProblem.solve4V2(input));
    }
}
