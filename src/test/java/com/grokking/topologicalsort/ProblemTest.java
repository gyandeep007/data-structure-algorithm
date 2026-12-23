package com.grokking.topologicalsort;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void longestPath() {
        int[] parent = {-1,0,0,1,1};
        String s = "acbde";
        int i = Problem.longestPath(parent, s);
        System.out.println(i);
    }
}
