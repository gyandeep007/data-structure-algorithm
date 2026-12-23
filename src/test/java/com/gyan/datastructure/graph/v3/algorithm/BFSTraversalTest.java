package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import com.gyan.datastructure.graph.v4.algorithm.BipartiteGraph;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class BFSTraversalTest {

    @Test
    void bfs() {
        Graph graph = new AdjacencyList(7, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addEdge(3, 5);
        graph.addEdge(4, 5);
        graph.addEdge(5, 6);
        BFSTraversal.bfs(graph);
    }

    @Test
    void solve1() {
        Graph graph = new AdjacencyList(4, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(3, 2);
        graph.addEdge(1, 3);
        System.out.println(BipartiteGraph.solve1(graph, 0));
    }

    @Test
    void solve3T1() {
        int grid[][] = {{1, 1, 1, 1},
                {1, 1, 0, 1},
                {1, 1, 1, 1},
                {1, 1, 0, 0},
                {1, 0, 0, 1}};
        int srcX = 0;
        int srcY = 1;
        int destX = 2;
        int destY = 2;

        System.out.println(BFSTraversal.solve3(grid,srcX,srcY,destX,destY));

    }

    @Test
    void solve3T2() {
        int grid[][] = {{1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 0},
                {1, 0, 1, 0, 1}};
        int srcX = 0;
        int srcY = 0;
        int destX = 3;
        int destY = 4;

        System.out.println(BFSTraversal.solve3(grid,srcX,srcY,destX,destY));

    }

    @Test
    void solve3V1T1() {
        int grid[][] = {{1, 1, 1, 1},
                {1, 1, 0, 1},
                {1, 1, 1, 1},
                {1, 1, 0, 0},
                {1, 0, 0, 1}};
        int srcX = 0;
        int srcY = 1;
        int destX = 2;
        int destY = 2;

        System.out.println(BFSTraversal.solve3V1(grid,srcX,srcY,destX,destY));
    }

    @Test
    void solve3V1T2() {
        int grid[][] = {{1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 0},
                {1, 0, 1, 0, 1}};
        int srcX = 0;
        int srcY = 0;
        int destX = 3;
        int destY = 4;

        System.out.println(BFSTraversal.solve3V1(grid,srcX,srcY,destX,destY));
    }

    @Test
    void solve4V1() {
        int[][] heights = {{1,2,2},{3,8,2},{5,3,5}};
        System.out.println(BFSTraversal.solve4V1(heights,0,0,2,2));
    }

    @Test
    void solve5V1() {
        Graph graph = new AdjacencyList(4, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,100);
        graph.addEdge(1,2,100);
        graph.addEdge(2,0,100);
        graph.addEdge(1,3,600);
        graph.addEdge(2,3,200);
        int cost = BFSTraversal.solve5V1(graph, 2, 0, 3);
        System.out.println(cost);
    }

    @Test
    void solve6() {
        int[][] grid = {
                {0,0,0,0},
                {1,1,0,0},
                {0,0,0,1},
                {0,1,0,0}
        };
        int i = BFSTraversal.solve6(grid, 0, 0);
        System.out.println(i);
    }

    @Test
    void solve7() {
     String   beginWord = "hit";
      String  endWord = "cog";
       List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        int i = BFSTraversal.solve7(beginWord, endWord, wordList);
        System.out.println(i);
    }

    @Test
    void generatePossibleWord() {
        System.out.println(BFSTraversal.generatePossibleWord("abc"));
    }
}
