package com.gyan.datastructure.graph.v1.unweighted;

import com.gyan.datastructure.graph.v1.AdjacencySet;
import com.gyan.datastructure.graph.v1.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
        graph.addEdge('B','D');
        graph.addEdge('E','D');
        Algorithm.solve1(graph,'A','D');
    }
}
