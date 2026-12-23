package com.gyan;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void canFinish() {
        int[][] edges = {{0,2},{1,2},{2,0}};
        boolean result = Solution.canFinish(3, edges);
        System.out.println(result);
    }

    @Test
    void findOrder() {
        int[][] edges = {{0,1},{1,0}};
        int[] result = Solution.findOrder(2, edges);
        for(int i:result) {
            System.out.println(i);
        }
    }

    @Test
    void isBipartite() {
      //  int[][] graph = {{1,2,3},{0,2},{0,1,3},{0,2}};
        int[][] graph = {{1,3},{0,2},{1,3},{0,2}};
        boolean bipartite = Solution.isBipartite(graph);
        System.out.println(bipartite);
    }
}
