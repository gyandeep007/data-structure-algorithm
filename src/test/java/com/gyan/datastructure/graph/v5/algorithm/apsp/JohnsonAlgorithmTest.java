package com.gyan.datastructure.graph.v5.algorithm.apsp;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JohnsonAlgorithmTest {

    @Test
    void sumOfLeafNodes() {
        List<Integer> pre = Arrays.asList(1, 2, 4, 5, 3, 6, 7);
        List<Integer> post = Arrays.asList(4, 5, 2, 6, 7, 3, 1);
        System.out.println(JohnsonAlgorithm.sumOfLeafNodes(pre,post));
    }
}