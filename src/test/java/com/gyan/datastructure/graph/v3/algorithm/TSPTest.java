package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TSPTest {

    @Test
    void tsp() {
        int[][] graph =  {
                {0,20,42,25},
                {20,0,30,34},
                {42,30,0,10},
                {25,34,10,0}
        };
        int minimum_cost = TSP.tsp(graph, 1, 0, 4);
        System.out.println(minimum_cost);
    }

    @Test
    void tspDp() {
        int n=4;
        TSP.dp = new int[(int)Math.pow(2,n)][n];
        Utility.fill2DArray(TSP.dp,-1);
        int[][] graph =  {
                {0,20,42,25},
                {20,0,30,34},
                {42,30,0,10},
                {25,34,10,0}
        };
        int minimum_cost = TSP.tspDp(graph, 1, 0, n);
        System.out.println(minimum_cost);

    }
}
