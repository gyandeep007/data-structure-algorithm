package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FirstDuplicateValueTest {

    @Test
    void solve() {
        int[] arr = {2,1,5,3,3,2,4};
        System.out.println(FirstDuplicateValue.solve(arr));
    }
}
