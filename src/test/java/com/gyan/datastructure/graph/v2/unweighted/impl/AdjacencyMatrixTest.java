package com.gyan.datastructure.graph.v2.unweighted.impl;

import com.gyan.datastructure.graph.v2.unweighted.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdjacencyMatrixTest {

    @Test
    void getEdges() {
        Graph graph = new AdjacencyMatrix(7, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(4,3);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        graph.addEdge(6,5);
        System.out.println(graph.getEdges());
    }
}
