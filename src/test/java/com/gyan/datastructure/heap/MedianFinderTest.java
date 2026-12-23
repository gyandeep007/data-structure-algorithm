package com.gyan.datastructure.heap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedianFinderTest {

    @Test
    void findMedian() {
        MedianFinder medianFinder = new MedianFinder();
        //60 50 10 20 18
        medianFinder.add(60);
        medianFinder.add(50);
        medianFinder.add(10);
        medianFinder.add(20);
        medianFinder.add(18);
        medianFinder.add(70);
        System.out.println(medianFinder.findMedian());
    }
}
