package com.grokking.graph.bfs;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void numSteps() {
        String target_combo = "0202";
      List<String> trapped_combos = Arrays.asList("0201","0101","0102","1212","2002");
    int steps=  Problem.numSteps(target_combo,trapped_combos);
        System.out.println(steps);
    }
}