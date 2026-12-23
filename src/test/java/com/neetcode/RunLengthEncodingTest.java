package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RunLengthEncodingTest {

    @Test
    void solve() {
        String str = "AAAAAAAAAAAAABBCCCCDD";
        System.out.println(RunLengthEncoding.solve(str));
    }
}
