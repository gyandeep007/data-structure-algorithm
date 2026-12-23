package com.gyan.algorithm.dynamicprogramming.v1;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class CombinatoricsTest {

    @Test
    void solve1() {
        System.out.println(Combinatorics.solveV1(5,2));
    }

    @Test
    void solve1V2() {
        int[][] twoD = Constants.getTwoD(6,6);
        ArrayUtil.fill2DArray(twoD,-1);
        System.out.println(Combinatorics.solve1V2(5,2));
    }

    @Test
    void solve1V3() {
        System.out.println(Combinatorics.solve1V3(5,2));
    }

    @Test
    void solve2V1() {
        System.out.println(Combinatorics.solve2V1());
    }

    @Test
    void solve3V1() {
        System.out.println(Combinatorics.solve3V1(3));
    }

    @Test
    void solve3V2() {
        int[] dp = Constants.getOneD(3);
        Arrays.fill(dp,-1);
        System.out.println(Combinatorics.solve3V2(3));
    }

    @Test
    void solve3V3() {
        System.out.println(Combinatorics.solve3V3(3));
    }

    @Test
    void loopTest(){
        for (int i = 0; i <=1 ; ++i) {
            System.out.println(i);
        }
    }
}
