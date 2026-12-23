package com.gyan.problemsolving;

import com.gyan.algorithm.bitmasking.BitOperation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BitOperationTest {

    @Test
    void checkOdd() {
        assertEquals(true, BitOperation.checkOdd(999));
        assertEquals(false,BitOperation.checkOdd(1000));
    }

    @Test
    void getNthBit() {
        assertEquals(0,BitOperation.getNthBit(5,2));
    }

    @Test
    void setIthBit() {
        int n =15;
        int actual = BitOperation.setIthBit(n,1);
        System.out.println(actual);
    }

    @Test
    void clearIthBit() {
        int n=10;
        int actual = BitOperation.clearIthBit(n, 1);
        assertEquals(8,actual);
    }

    @Test
    void clearBitRange() {
        int n =42;
        int actual = BitOperation.clearBitRange(n, 2, 4);
        assertEquals(34,actual);
    }

    @Test
    void checkPower() {
        int n = 16;
        assertEquals(true,BitOperation.checkPower(n));
        assertEquals(false,BitOperation.checkPower(257));
    }

    @Test
    void countSetBits() {
        assertEquals(4,BitOperation.countSetBits(15));
    }

    @Test
    void exponent() {
        long actual = BitOperation.exponent(2, 32);
        System.out.println(actual);
    }

    @Test
    void checkAnd(){
        int a=5;
        int b = 8;

        System.out.println(a|b);
    }
}
