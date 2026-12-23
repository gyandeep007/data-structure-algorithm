package com.gyan.datastructure.graph.practice.unweighted.traversal;

import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraphAlgorithmTest {

    @Test
    void topologicalSort() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('E','B');
        graph.addEdge('E','D');
        graph.addEdge('C','E');

        GraphAlgorithm.topologicalSort(graph);
    }
}
