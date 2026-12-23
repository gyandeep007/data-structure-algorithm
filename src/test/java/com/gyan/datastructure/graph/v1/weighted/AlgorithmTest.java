package com.gyan.datastructure.graph.v1.weighted;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B',2);
        graph.addEdge('A','C',3);
        graph.addEdge('B','D',13);
        graph.addEdge('C','E',6);
        graph.addEdge('E','B',5);
        graph.addEdge('E','D',4);
        Algorithm.solve1(graph,'A','D');
    }

    @Test
    void solve2() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B',2);
        graph.addEdge('A','C',3);
        graph.addEdge('B','D',13);
        graph.addEdge('C','E',6);
        graph.addEdge('E','B',-5);
        graph.addEdge('E','D',-6);
        Algorithm.solve1(graph,'A','D');
    }
}
