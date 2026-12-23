package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionWinnerTest {

    @Test
    void solve() {
        String[][] competitions = {
                {"HTML","C#"},
                {"C#","PYTHON"},
                {"PYTHON","HTML"}
        };
        int[] results = {0,0,1};
        System.out.println(CompetitionWinner.solve(competitions,results));
    }
}
