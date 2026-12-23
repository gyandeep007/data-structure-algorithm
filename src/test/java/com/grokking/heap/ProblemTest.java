package com.grokking.heap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void mostBookedT1() {
        int[][] meetings = {{0,2},{5,9},{1,4},{8,10}};
        int rooms = 3;
        System.out.println(Problem.mostBooked(meetings,rooms));
    }
    @Test
    void mostBookedT2() {
        int[][] meetings = {{0,5},{5,6},{1,2},{2,3},{3,4}};
        int rooms = 3;
        System.out.println(Problem.mostBooked(meetings,rooms));
    }
    @Test
    void mostBooked3() {
        int[][] meetings = {{0,3},{1,4},{2,5},{3,6},{4,7},{5,8}};
        int rooms = 3;
        System.out.println(Problem.mostBooked(meetings,rooms));
    }
}
