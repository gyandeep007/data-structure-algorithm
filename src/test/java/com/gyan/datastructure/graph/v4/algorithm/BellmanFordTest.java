package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BellmanFordTest {

    @Test
    void solve() {
        Graph graph = new AdjacencyList(3, Graph.GraphType.DIRECTED);
        graph.addEdge(0,2,4);
        graph.addEdge(2,1,-2);
        graph.addEdge(1,0,1);
        BellmanFord.solve(graph,0);
    }

    @Test
    void detectArbitrage() {
        double[][] graph = {
                {1.0,0.8631,0.5903},
                {1.1586,1.0,.6849},
                {1.6939,1.46,1.0}
        };
        System.out.println(BellmanFord.detectArbitrage(graph));
    }

    @Test
    void testSolve() {
        int n = 6;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge('a','b',-1);
        graph.addEdge('a','d',-3);
        graph.addEdge('b','c',3);
        graph.addEdge('c','d',9);
        graph.addEdge('c','e',2);
        graph.addEdge('d','e',8);
        graph.addEdge('f','a',0);
        graph.addEdge('f','b',0);
        graph.addEdge('f','c',0);
        graph.addEdge('f','d',0);
        graph.addEdge('f','e',0);
        BellmanFord.solve(graph,5);
    }
}
