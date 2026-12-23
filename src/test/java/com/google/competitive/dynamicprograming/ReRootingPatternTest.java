package com.google.competitive.dynamicprograming;

import org.junit.jupiter.api.Test;

class ReRootingPatternTest {

    @Test
    void sumOfNodes() {

        int[][] edges  = {{0,1},{0,2},{2,3},{2,4},{2,5}};
        RerootingPattern obj = new RerootingPattern();
        obj.sumOfNodes(edges,6);
    }
}