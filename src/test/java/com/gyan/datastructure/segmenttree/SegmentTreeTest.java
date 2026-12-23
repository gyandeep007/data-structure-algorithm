package com.gyan.datastructure.segmenttree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SegmentTreeTest {

    @Test
    void initialize() {
        int[] arr = {10,20,30,40};
        SegmentTree segmentTree = new SegmentTree(arr);
        System.out.println(segmentTree.getSum(0,2));
        segmentTree.updateSum(1,25);
        System.out.println(segmentTree.getSum(0,2));
    }
}
