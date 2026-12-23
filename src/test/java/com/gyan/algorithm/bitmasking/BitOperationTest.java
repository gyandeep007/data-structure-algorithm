package com.gyan.algorithm.bitmasking;

import org.junit.jupiter.api.Test;

import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

class BitOperationTest {

    @Test
    void solve1() {
        System.out.println( BitOperation.solve1(5,2));
    }

    @Test
    void countSetBitsV1() {
        System.out.println(BitOperation.countSetBitsV1(5));
    }
    @Test
    void solve(){
        int[] arr = {4,3,4,4,4,5,5,7};
    //    int[] arr = {};
        int result = arr[0];
        for (int i = 1; i <arr.length ; i++) {
            result = result ^ arr[i];
        }
        System.out.println(result);
    }



    @Test
    void testBst(){
        TreeSet<Integer> set = new TreeSet<>();
        set.add(5);
        set.add(2);
        set.add(4);
        set.add(1);
        set.add(3);
        set.add(5);
        System.out.println(set);

    }

    @Test
    void firstSetBit() {
        System.out.println(BitOperation.firstSetBit(8));
    }

    @Test
    void testSolve() {
        BitOperation.solve(6542);
        StringBuilder sb = new StringBuilder();

    }

    @Test
    void leftShift() {
        System.out.println(BitOperation.leftShift(16));
    }
    @Test
    void rightShift() {
        System.out.println(BitOperation.rightShift(16));
    }

    @Test
    void toBinaryV1() {
        System.out.println(BitOperation.toBinaryV1(129));
    }

    @Test
    void swap() {
        int[] arr = {1,2};
        System.out.println(arr[0]+":"+arr[1]);
        BitOperation.swap(arr);
        System.out.println(arr[0]+":"+arr[1]);
    }

    @Test
    void testSolve1() {
        System.out.println(BitOperation.solve("abc"));
    }
}
