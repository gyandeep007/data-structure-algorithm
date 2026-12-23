package com.gyan.algorithm.stack;

import com.gyan.algorithm.AlgorithmUtil;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NearestNeighbourTest {

    @Test
    void solve1() {
       // int[] arr = {1,3,0,0,1,2,4};
        int[] arr = {1,3,2,4};
      int[] ngr =  NearestNeighbour.solve1(arr);
        Utility.printArray(ngr);
    }

    @Test
    void solve2() {
        int[] arr = {1,3,2,4};
        System.out.println( NearestNeighbour.solve2(arr));
    }
    @Test
    void solve2V1() {
        int[] arr = {1,3,2,4};
        int[] ngr = NearestNeighbour.solve2V1(arr);
        Utility.printArray(ngr);
    }

    @Test
    void solve3() {
        int[] arr = {1,3,2,4};
        System.out.println( NearestNeighbour.solve3(arr));

    }
    @Test
    void solve3V1() {
        int[] arr = {1,3,2,4};
        int[] ngl = NearestNeighbour.solve3V1(arr);
        Utility.printArray(ngl);
    }

    @Test
    void solve4() {
        int[] arr = {4,5,2,10,8};
        System.out.println( NearestNeighbour.solve4(arr));
    }

    @Test
    void solve4V1() {
        int arr[] = {1, 3, 0, 2, 5};
        int[] nsl = NearestNeighbour.solve4V1(arr);
        Utility.printArray(nsl);
    }

    @Test
    void solve5() {
        int[] arr = {4,5,2,10,8};
        System.out.println( NearestNeighbour.solve5(arr));
    }
    @Test
    void solve5V1() {
        int[] arr = {4,5,2,10,8};
        int[] nsr = NearestNeighbour.solve5V1(arr);
        Utility.printArray(nsr);
    }

    @Test
    void solve6() {
        int[] stocks = {100,80,60,70,60,75,85};
       int[] result = NearestNeighbour.solve6(stocks);
        AlgorithmUtil.printArray(result);
    }




    @Test
    void solve6V1() {
        int[] stocks = {100,80,60,70,60,75,85};
        int[] result = NearestNeighbour.solve6V1(stocks);
        AlgorithmUtil.printArray(result);
    }
}
