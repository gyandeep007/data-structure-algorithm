package com.gyan.datastructure.graph.practice.unweighted.unweighted;

import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import com.gyan.datastructure.graph.practice.unweighted.traversal.GraphAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmTest {

    @Test
    void shortestPath() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('B','D');
        graph.addEdge('A','C');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
      //  graph.addEdge('E','D');

        List<Character> result = Algorithm.shortestPath(graph, 'A', 'D');
        System.out.println(result);
    }
}
