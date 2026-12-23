package com.gyan.datastructure.graph.v1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmTest {

    @Test
    void solve1() {
        int numberOfVertices = 5;
        Graph graph = new AdjacencySet(numberOfVertices);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(1,4);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[numberOfVertices];
        Algorithm.solve1(graph,visited,0);
    }

    @Test
    void solve2() {
        int numberOfVertices = 5;
        Graph graph = new AdjacencySet(numberOfVertices);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(1,4);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[numberOfVertices];
        Algorithm.solve2(graph,visited,0);
    }

    @Test
    void solve3() {
        int numberOfVertices = 5;
        Graph graph = new AdjacencySet(numberOfVertices);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(1,4);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[numberOfVertices];
        Algorithm.solve3(graph,visited,0);
    }

    @Test
    void solve4(){
        int n = 5;
        Graph graph = new AdjacencySet(n, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('E','D');
        graph.addEdge('E','B');
        graph.addEdge('C','E');
        List<Integer> list = Algorithm.solve4(graph);
        System.out.println(GraphUtil.convertToCharList(list));
    }

    @Test
    void solve6() {
        int n = 5;
        Graph graph = new AdjacencySet(n, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('E','D');
        graph.addEdge('E','B');
        graph.addEdge('C','E');
        Algorithm.solve6(graph);
    }

    @Test
    void testSolve6() {
    }
}
