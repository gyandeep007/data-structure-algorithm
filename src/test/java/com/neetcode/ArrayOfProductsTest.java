package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayOfProductsTest {

    @Test
    void solve() {
        int[] arr = {5,1,4,2};
        int[] result = ArrayOfProducts.solve(arr);
        for (int n:result)
            System.out.println(n);
    }

    @Test
    void solve2() {
        int[] arr = {5,1,4,2};
        int[] result = ArrayOfProducts.solve2(arr);
        for (int n:result)
            System.out.println(n);
    }

    @Test
    void testSolve2() {

        System.out.println('e'-'l');
    }
}
