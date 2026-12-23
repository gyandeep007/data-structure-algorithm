package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TournamentWinnerTest {

    @Test
    void solve() {
        String[][] tournaments = {
                {"HTML","C#"},
                {"C#","PYTHON"},
                {"PYTHON","HTML"}
        };
        int[] winner = {0,0,1};
        System.out.println(TournamentWinner.solve(tournaments,winner));
    }
}