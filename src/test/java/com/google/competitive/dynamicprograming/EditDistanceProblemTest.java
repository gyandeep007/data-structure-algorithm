package com.google.competitive.dynamicprograming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EditDistanceProblemTest {

    @Test
    void solve() {
        String s1 = "table";
        String s2 = "tbres";
        System.out.println(EditDistanceProblem.solve(s1,0,s2,0));
    }
}
