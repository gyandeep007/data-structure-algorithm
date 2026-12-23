package com.google.competitive.array;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MajorityElementProblemTest {

    @Test
    void solve() {
        int[] arr = {5,3,3,5,5,1,5};
        System.out.println(MajorityElementProblem.solve(arr));
    }
}
