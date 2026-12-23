package com.gyan.algorithm.stack;

import com.gyan.algorithm.AlgorithmUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaximumAreaHistogramTest {

    @Test
    void NSL() {
        int[] arr = {6,2,5,4,5,1,6};
        int[] NSL = MaximumAreaHistogram.NSL(arr);
        System.out.println("\nPrinting NSL\n");
        AlgorithmUtil.printArray(NSL);
    }

    @Test
    void NSR() {
        int[] arr = {6,2,5,4,5,1,6};
        int[] NSR = MaximumAreaHistogram.NSR(arr);
        System.out.println("\nPrinting NSR\n");
        AlgorithmUtil.printArray(NSR);
    }

    @Test
    void width() {
        int[] arr = {6,2,5,4,5,1,6};
        int[] NSL = MaximumAreaHistogram.NSL(arr);
        int[] NSR = MaximumAreaHistogram.NSR(arr);
        int[] width = MaximumAreaHistogram.width(NSL,NSR);
        System.out.println("\nPrinting width array\n");
        AlgorithmUtil.printArray(width);
    }

    @Test
    void maxAreaHistogram() {
        int[] arr = {6,2,5,4,5,1,6};
        System.out.println("\nMax Area = "+MaximumAreaHistogram.maxAreaHistogram(arr));
    }

    @Test
    void maxAreaBinaryRectangle() {
        int[][] arr = {
                {0,1,1,0},
                {1,1,1,1},
                {1,1,1,1},
                {1,1,0,0}
        };
        System.out.println("Maximum area in Binary Matrix "+MaximumAreaHistogram.maxAreaBinaryRectangle(arr));
    }


    @Test
    void testMaxAreaHistogram() {
        int[] arr = {6,2,5,4,5,1,6};
        System.out.println("\nMax Area = "+MaximumAreaHistogram.maxAreaHistogram(arr,arr.length));
    }
}
