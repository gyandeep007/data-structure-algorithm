package com.gyan.datastructure.graph.practice.problem;

import com.gyan.algorithm.graph.GraphProblem;
import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;

class GraphProblemTest {

    @Test
    void hasPath() {
        Graph graph = new AdjacencySet(7, Graph.GraphType.UNDIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('C','D');
        graph.addEdge('D','E');
        graph.addEdge('D','F');
        graph.addEdge('E','F');
        graph.addEdge('E','G');
        graph.addEdge('F','G');
        boolean[] visited = new boolean[7];
        System.out.println(GraphProblem.hasPath(graph,'A','G',visited));
    }
}
