package com.gyan.algorithm.graph.shortestpath;

import com.gyan.datastructure.graph.generic.AdjacencySetWeightedGraph;

import com.gyan.datastructure.graph.generic.WeightedGraph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectedWeightedGraphTest {

    @Test
    void shortestPathWeightedGraph() {
        WeightedGraph graph = new AdjacencySetWeightedGraph(6);
        graph.addEdge('A','B',4);
        graph.addEdge('A','C',5);
        graph.addEdge('B','D',9);
        graph.addEdge('B','D',9);


    }
}
