package com.gyan.datastructure.graph.v5.practice;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.impl.AdjacencyList;
import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BFSPracticeTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencyList(7);
        graph.addEdge(1,2);
        graph.addEdge(1,0);
        graph.addEdge(2,3);
        graph.addEdge(0,4);
        graph.addEdge(3,4);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        graph.addEdge(5,6);
        BFSPractice.solve1(graph,1);
    }

    @Test
    void solve2() {
        Graph graph = new AdjacencyList(7);
        graph.addEdge(1,2);
        graph.addEdge(1,0);
        graph.addEdge(2,3);
        graph.addEdge(0,4);
        graph.addEdge(3,4);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        graph.addEdge(5,6);
     int[] distance =    BFSPractice.solve2(graph,1);
        ArrayUtil.printArray(distance);
    }

    @Test
    void solve3() {
        int[][] board1 = {
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,35,-1,-1,13,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,15,-1,-1,-1,-1}
        };
        int[][] board = {
                {-1,-1},
                {-1,3}
        };
        System.out.println(BFSPractice.solve3(board1));
    }


}