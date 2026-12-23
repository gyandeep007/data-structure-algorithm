package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DijkstraAlgorithmTest {

    @Test
    void solve() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,5);
        graph.addEdge(0,7,8);
        graph.addEdge(0,4,9);
        graph.addEdge(1,3,15);
        graph.addEdge(1,2,12);
        graph.addEdge(1,7,4);
        graph.addEdge(2,3,3);
        graph.addEdge(2,6,11);
        graph.addEdge(3,6,9);
        graph.addEdge(4,5,4);
        graph.addEdge(4,6,20);
        graph.addEdge(4,7,5);
        graph.addEdge(5,6,13);
        graph.addEdge(5,2,1);
        graph.addEdge(7,2,7);
        graph.addEdge(7,5,6);
        DijkstraAlgorithm.solve(graph,0);
    }

    @Test
    void testSolve() {
        Graph graph = new AdjacencyList(5, Graph.GraphType.DIRECTED);
        graph.addEdge(0,2,6);
        graph.addEdge(0,3,6);
        graph.addEdge(1,0,3);
        graph.addEdge(2,3,2);
        graph.addEdge(3,1,1);
        graph.addEdge(3,2,1);
        graph.addEdge(4,1,4);
        graph.addEdge(4,3,2);
        DijkstraAlgorithm.solve(graph,4);
    }
}
