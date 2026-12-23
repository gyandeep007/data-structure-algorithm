package com.grokking.dp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void isConcatenated() {
        String[] words = {"cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"};
        Solution solution = new Solution();
        System.out.println(solution.findAllConcatenatedWordsInADict(words));
    }
}
