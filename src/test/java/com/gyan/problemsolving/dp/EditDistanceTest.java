package com.gyan.problemsolving.dp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EditDistanceTest {

    @Test
    void solve() {
        String s1 = "saturday";
        String s2 = "sunday";

        System.out.println(EditDistance.solve1(s1,s1.length(),s2,s2.length()));
    }

    @Test
    void solve2() {
        String s1 = "saturday";
        String s2 = "sunday";

        System.out.println(EditDistance.solve2(s1,s1.length(),s2,s2.length()));
    }
}
