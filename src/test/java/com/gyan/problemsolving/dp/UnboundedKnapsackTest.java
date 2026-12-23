package com.gyan.problemsolving.dp;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnboundedKnapsackTest {

    @Test
    void solve1() {
        int[] price = { 3 , 5, 8, 9, 10, 17};
        int n = price.length;
        int length = price.length;
        int maxProfit = UnboundedKnapsack.solve1(price,n,length);
        System.out.println(maxProfit);
        Assertions.assertEquals(18,maxProfit);
    }

    @Test
    void solve2() {
        int[] price = { 3 , 5, 8, 9, 10, 17};
        int n = price.length;
        int length = price.length;
        ArrayUtil.fill2DArray(UnboundedKnapsack.t,-1);
        int maxProfit = UnboundedKnapsack.solve2(price,n,length);
        System.out.println(maxProfit);
        Assertions.assertEquals(18,maxProfit);
    }

    @Test
    void solve3() {
        int[] price = { 3 , 5, 8, 9, 10, 17};
        int n = price.length;
        int length = price.length;
        int maxProfit = UnboundedKnapsack.solve3(price,n,length);
        System.out.println(maxProfit);
        Assertions.assertEquals(18,maxProfit);
    }

    @Test
    void solve4() {
        int[] coins = {2, 5, 3, 6};
        int sum =10;
        int n = coins.length;
        int maxWays = UnboundedKnapsack.solve4(coins,n,sum);
        System.out.println(maxWays);
        assertEquals(5,maxWays);
    }

    @Test
    void solve5() {
        int[] coins = {2, 5, 3, 6};
        int sum =10;
        int n = coins.length;
        ArrayUtil.fill2DArray(UnboundedKnapsack.t,-1);
        int maxWays = UnboundedKnapsack.solve5(coins,n,sum);
        System.out.println(maxWays);
        assertEquals(5,maxWays);
    }

    @Test
    void solve6() {
        int[] coins = {2, 5, 3, 6};
        int sum =10;
        int n = coins.length;
        int maxWays = UnboundedKnapsack.solve6(coins,n,sum);
        System.out.println(maxWays);
        assertEquals(5,maxWays);
    }

    @Test
    void solve7() {
        int[] coins = {9, 6, 5, 1};
        int sum =19;
        int n = coins.length;
        int minCoins = UnboundedKnapsack.solve7(coins,n,sum);
        System.out.println(minCoins);
        assertEquals(3,minCoins);
    }


    @Test
    void testSolve7() {
        int[] coins = {9, 6, 5, 1};
        int sum =11;
        int n = coins.length;
        int minCoins = UnboundedKnapsack.solve7(coins,n,sum);
        System.out.println(minCoins);
        assertEquals(2,minCoins);
    }

    @Test
    void solve8() {
        int[] coins = {9, 6, 5, 1};
        int sum =11;
        int n = coins.length;
        int minCoins = UnboundedKnapsack.solve8(coins,n,sum);
        System.out.println(minCoins);
    }

    @Test
    void solve9() {
        int[] coins = {3,4,2,1,2,1};
        int n = coins.length;
        int minimumJump = UnboundedKnapsack.solve9(coins,n);
        System.out.println(minimumJump);
    }

    @Test
    void solve9V1() {
        int[] arr = {3,4,2,1,2,1};
        System.out.println(UnboundedKnapsack.solve9V1(arr,0));
    }

    @Test
    void solve9V2() {
        int[] arr = {3,4,2,1,2,3,7,1,1,1,3};
        System.out.println(UnboundedKnapsack.solve9V2(arr,arr.length));
    }

    @Test
    void solve8V1() {
        int amount = 11;
        int[] coins = {1,2,5};
        System.out.println(UnboundedKnapsack.solve8V1(coins,amount));
    }
}
