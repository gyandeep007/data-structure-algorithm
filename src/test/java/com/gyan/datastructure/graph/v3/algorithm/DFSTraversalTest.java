package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DFSTraversalTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencyList(9, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(1,7);
        graph.addEdge(2,3);
        graph.addEdge(3,5);
        graph.addEdge(4,6);
        graph.addEdge(4,8);
        graph.addEdge(7,8);
        boolean isBipartite = DFSTraversal.solve1(graph);
        System.out.println(isBipartite);
    }

    @Test
    void solve8() {
        Graph graph = new AdjacencyList(7, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(2,6);
        graph.addEdge(1,4);
        graph.addEdge(4,6);
        graph.addEdge(5,4);
        graph.addEdge(5,6);
        graph.addEdge(0,3);
        graph.addEdge(3,5);
        DFSTraversal.Pair pair = DFSTraversal.solve8(graph, 0);
        System.out.println(pair);
    }

    @Test
    void solve9() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(0,2);
        graph.addEdge(1,0);
        graph.addEdge(1,3);
        graph.addEdge(2,1);
        graph.addEdge(2,3);
        graph.addEdge(2,4);
        graph.addEdge(4,6);
        graph.addEdge(4,5);
        graph.addEdge(6,4);
        graph.addEdge(6,7);
        graph.addEdge(7,6);
        graph.addEdge(7,5);
        graph.addEdge(5,3);
        graph.addEdge(3,5);
        System.out.println(DFSTraversal.solve9(graph));
    }

    @Test
    void solve10() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
//        graph.addEdge(0,2);
//        graph.addEdge(1,0);
//        graph.addEdge(1,3);
//        graph.addEdge(2,1);
//        graph.addEdge(2,3);
//        graph.addEdge(2,4);
//        graph.addEdge(4,6);
//        graph.addEdge(4,5);
//        graph.addEdge(6,4);
//        graph.addEdge(6,7);
//        graph.addEdge(7,6);
//        graph.addEdge(7,5);
//        graph.addEdge(5,3);
//        graph.addEdge(3,5);
        graph.addEdge(0,1);
        graph.addEdge(1,4);
        graph.addEdge(4,0);
        graph.addEdge(1,5);
        graph.addEdge(1,2);
        graph.addEdge(2,3);
        graph.addEdge(2,6);
        graph.addEdge(3,2);
        graph.addEdge(3,7);
        graph.addEdge(7,3);
        graph.addEdge(7,6);
        graph.addEdge(6,5);
        graph.addEdge(4,5);

        graph.addEdge(5,6);
        System.out.println(DFSTraversal.solve10(graph));
    }

    @Test
    void solve11() {
     Graph graph = new AdjacencyList(4, Graph.GraphType.UNDIRECTED);
     graph.addEdge(0,1);
     graph.addEdge(0,2);
     graph.addEdge(0,3);
     graph.addEdge(1,2);
     graph.addEdge(1,3);
     graph.addEdge(2,3);
        List<List<Integer>> x = DFSTraversal.solve11(graph);
        System.out.println(x);
    }

    @Test
    void findDepth() {
        int n=13;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge(1,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(2,5);
        graph.addEdge(2,6);
        graph.addEdge(3,7);
        graph.addEdge(4,10);
        graph.addEdge(5,8);
        graph.addEdge(7,12);
        graph.addEdge(8,9);
        graph.addEdge(8,11);
        int[] depth = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];
        visited[0] = true;
        DFSTraversal.findDepth(graph,1,0,depth,parent,visited);
        ArrayUtil.printArray(depth);
        ArrayUtil.printArray(parent);

    }

    @Test
    void lca() {
        int n=13;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge(1,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(2,5);
        graph.addEdge(2,6);
        graph.addEdge(3,7);
        graph.addEdge(4,10);
        graph.addEdge(5,8);
        graph.addEdge(7,12);
        graph.addEdge(8,9);
        graph.addEdge(8,11);
        System.out.println(DFSTraversal.lca(graph,9,6,n));
    }

    @Test
    void findAllPaths() {
        int n = 7;
        Graph graph = new AdjacencyList(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        graph.addEdge(5,6);
        boolean[] visited = new boolean[n];
        String path = "";
        List<String> output = new ArrayList<>();
        DFSTraversal.findAllPaths(graph,0,5,visited,path,output);
        System.out.println(output);
    }

    @Test
    void print() {
        int[][] grid= {
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,35,-1,-1,13,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,15,-1,-1,-1,-1}
        };
        int[] ds = DFSTraversal.deltaDiff(grid,6);
        Utility.printArray(ds);
    }

    @Test
    void minDiceThrow() {
        int[][] grid= {
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,35,-1,-1,13,-1},
                {-1,-1,-1,-1,-1,-1},
                {-1,15,-1,-1,-1,-1}
        };
        System.out.println(DFSTraversal.minDiceThrow(grid,6));
    }
    @Test
    void minDiceThrow1() {
        int[][] grid= {
                {-1,-1,-1},{-1,9,8},{-1,8,9}
        };
        System.out.println(DFSTraversal.minDiceThrow(grid,3));
    }

    @Test
    void maxAreaOfIsland() {
        int[][] grid = {
                {0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0},
                {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}
        };
        System.out.println(DFSTraversal.maxAreaOfIsland(grid));
    }
    @Test
    void printTest(){
        for (int i = 0; i <10 ; ++i) {
            System.out.println(i);
        }
    }

    @Test
    void testMinDiceThrow() {
    }
}
