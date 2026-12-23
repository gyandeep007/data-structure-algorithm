package com.gyan.datastructure.graph.v4.algorithm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BipartiteGraphTest {

    @Test
    void isBipartite() {
        int[][] graph = {
                {1,2,3},{0,3,4},{0,3},{0,1,2},{1}
        };
        System.out.println(BipartiteGraph.isBipartite(graph));
    }
}