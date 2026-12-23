package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NonConstructibleChangeTest {

    @Test
    void solve() {
        int[] coins = {5,7,1,1,2,3,22};
        System.out.println(NonConstructibleChange.solve(coins));
    }
}
