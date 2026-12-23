package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.algorithm.dynamicprogramming.v1.Constants;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;



class KnapsackUnboundedTest {

    @Test
    void solve2V1() {
        int price[] = { 1, 5, 8, 9, 10, 17, 17, 20 };

        // rod length
        int n = 4;

        System.out.println("Profit is " + KnapsackUnbounded.solve2V1(price, n));
    }

    @Test
    void solve2V2() {
        int price[] = { 1, 5, 8, 9, 10, 17, 17, 20 };

        // rod length
        int n = 4;

        System.out.println("Profit is " + KnapsackUnbounded.solve2V2(price, price.length,n));
    }

    @Test
    void solve2V3() {
        int price[] = { 1, 5, 8, 9, 10, 17, 17, 20 };

        // rod length
        int L = 4;
        int[][] twoD = Constants.getTwoD(price.length, L);
        ArrayUtil.fill2DArray(twoD,-1);
        System.out.println("Profit is " + KnapsackUnbounded.solve2V3(price, price.length,L));
    }

    @Test
    void solve2V4() {
        int price[] = { 1, 5, 8, 9, 10, 17, 17, 20 };

        // rod length
        int L = 4;
        System.out.println("Profit is " + KnapsackUnbounded.solve2V4(price, price.length,L));
    }
    @Test
    void solve2V6() {
        int price[] = { 1, 5, 8, 9, 10, 17, 17, 20 };

        // rod length
        int n = 4;

        System.out.println("Profit is " + KnapsackUnbounded.solve2V6(price, n));
    }

    @Test
    void solve3V1() {
        int[] coins = { 1, 2, 3 };
        int n = coins.length;

        // total change required
        int target = 4;
        System.out.println("number of ways is " + KnapsackUnbounded.solve3V1(coins,n,target));
    }

    @Test
    void solve3V2() {
        int[] coins = { 1, 2, 3 };
        int n = coins.length;

        // total change required
        int target = 4;
        int[][] t = Constants.getTwoD(n,target);
        ArrayUtil.fill2DArray(t,-1);
        System.out.println("number of ways is " + KnapsackUnbounded.solve3V2(coins,n,target));
        Utility.print2DArray(t,"n","s");
    }

    @Test
    void solve3V3() {
        int[] coins = { 1, 2, 3 };
        int n = coins.length;

        // total change required
        int target = 4;
        System.out.println("number of ways is " + KnapsackUnbounded.solve3V3(coins,n,target));
    }

    @Test
    void solve4V1() {
        int[] coins = { 1, 2, 5, 7 };
        int n = coins.length;

        // total change required
        int target = 7;
        System.out.println("minimum number of coins are " + KnapsackUnbounded.solve4V1(coins,n,target));
    }

    @Test
    void solve4V3() {
        int[] coins = { 1, 2, 5, 7 };
        int n = coins.length;

        // total change required
        int target = 7;
        System.out.println("minimum number of coins are " + KnapsackUnbounded.solve4V3(coins,n,target));

    }


}
