package com.gyan.algorithm.bitmasking;

import org.junit.jupiter.api.Test;

import java.util.BitSet;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class BitMaskingTest {

    @Test
    void solve1() {
        BitMasking.solve1(4,8);
    }

    @Test
    void testSolve1() {
        System.out.println(~5);
    }

    @Test
    void testSolve11() {
        BitSet bitSet = new BitSet(3);
        bitSet.set(5);
        System.out.println(bitSet.get(5));
    }

    @Test
    void solve2() {
        System.out.println(BitMasking.solve2(4096));
        System.out.println(Integer.toBinaryString(4096));
    }

    @Test
    void testDouble(){
        double num = -0.125;

        System.out.println(num/2);
        double x = 0.1 + 0.2;
        System.out.println(x);
    }
}
