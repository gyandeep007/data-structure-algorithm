package com.gyan.algorithm.graph;

import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraphProblemTest {

    @Test
    void checkBipartite() {
        Graph graph = createGraph();
        int[] colors = new int[]{-1,-1,-1,-1,-1};
        Assertions.assertEquals(false,GraphProblem.checkBipartite(graph,colors,0,0));
    }

    Graph createGraph(){
        Graph graph = new AdjacencySet(5, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(3,4);
        graph.addEdge(2,4);
        return graph;
    }

    @Test
    void printAllPath() {
        Graph graph = createGraph1();
        boolean[] visited = new boolean[graph.getAllVertices().size()];
        GraphProblem.printAllPath(graph,5,1,"5");

    }
    Graph createGraph1(){
        Graph graph = new AdjacencySet(6, Graph.GraphType.DIRECTED);
        graph.addEdge(0,3);
        graph.addEdge(3,1);
        graph.addEdge(2,3);
        graph.addEdge(4,0);
        graph.addEdge(4,1);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
        return graph;
    }
}
