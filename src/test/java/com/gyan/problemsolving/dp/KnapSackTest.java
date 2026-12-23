package com.gyan.problemsolving.dp;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KnapSackTest {

    @Test
    void solve1() {
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        int n =4;
        int W = 7;
        System.out.println(KnapSack.solve1(wt,val,n,W));
    }

    @Test
    void solve2() {
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        int n =4;
        int W = 7;
        ArrayUtil.fill2DArray(KnapSack.t,-1);
        System.out.println(KnapSack.solve2(wt,val,n,W));
    }

    @Test
    void solve3() {
        int[] wt = {1,3,4,5};
        int[] val = {1,4,5,7};
        int n =4;
        int W = 7;
        System.out.println(KnapSack.solve3(wt,val,n,W));
    }

    @Test
    void solve4() {
        int[] arr = {3,34,4,12,5,9};
        int n = arr.length;
        int sum = 7;
        System.out.println(KnapSack.solve4(arr,n,sum,""));
    }

    @Test
    void solve5() {
        int[] arr = {3,34,4,12,5,9};
        int n = arr.length;
        int sum = 19;
        ArrayUtil.fill2DArray(KnapSack.t,-1);
        System.out.println(KnapSack.solve5(arr,n,sum));
    }

    @Test
    void solve6() {
        int[] arr = {3,34,4,12,5,9};
        int n = arr.length;
        int sum = 19;
       System.out.println(KnapSack.solve6(arr,n,sum));
    }

    @Test
    void solve7() {
        int[] arr = {1,6,11,5};
        int n = arr.length;
        System.out.println(KnapSack.solve7(arr,n));
    }

    @Test
    void solve8() {
        int[] arr = {1,2,3,1,2};
        int n=arr.length;
        int k =1;
        System.out.println(KnapSack.solve8(arr,n,k));
    }
}
