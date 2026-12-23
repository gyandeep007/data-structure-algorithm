package com.gyan.datastructure.graph.practice.unweighted.impl;

import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;


class AdjacencySetTest {

    @Test
    void addEdge() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','E');
        graph.addEdge('C','D');
        System.out.println(graph.getNeighbours('E'));
    }
}
