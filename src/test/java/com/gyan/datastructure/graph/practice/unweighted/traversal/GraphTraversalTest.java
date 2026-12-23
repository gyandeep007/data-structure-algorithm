package com.gyan.datastructure.graph.practice.unweighted.traversal;

import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;

import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class GraphTraversalTest {

    @Test
    void preorder() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('B','E');
        graph.addEdge('C','D');
        boolean[] visited = new boolean[5];
       GraphTraversal.preorder(graph,visited,'A');
    }
    @Test
    void postorder() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('B','E');
        graph.addEdge('C','D');
        boolean[] visited = new boolean[5];
        GraphTraversal.postorder(graph,visited,'A');
    }

    @Test
    void bfs() {
        Graph graph = new AdjacencySet(5, Graph.GraphType.DIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('B','E');
        graph.addEdge('C','D');
        boolean[] visited = new boolean[5];
        GraphTraversal.bfs(graph,visited,'A');

    }
}
