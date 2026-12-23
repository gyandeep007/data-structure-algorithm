package com.grokking.stack;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void exclusiveTime() {
        List<Integer> result = Problem.exclusiveTime(4, null);
        System.out.println(result);
        result.remove(result.size()-1);
        System.out.println(result);
    }
}
