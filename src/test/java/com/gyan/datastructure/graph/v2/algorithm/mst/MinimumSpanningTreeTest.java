package com.gyan.datastructure.graph.v2.algorithm.mst;

import com.gyan.datastructure.graph.v2.weighted.Graph;
import com.gyan.datastructure.graph.v2.weighted.impl.EdgeList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinimumSpanningTreeTest {

    @Test
    void prims() {
    }

    @Test
    void kruskal() {
        Graph graph = new EdgeList(7, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1,2);
        graph.addEdge(0,2,6);
        graph.addEdge(0,4,5);
        graph.addEdge(0,5,10);
        graph.addEdge(1,3,3);
        graph.addEdge(1,4,3);
        graph.addEdge(2,3,1);
        graph.addEdge(2,5,2);
        graph.addEdge(3,4,4);
        graph.addEdge(3,6,5);
        graph.addEdge(5,6,5);
        MinimumSpanningTree.MST kruskal = MinimumSpanningTree.kruskal(graph);
        System.out.println("cost :"+kruskal.cost);
        System.out.println("vertices :"+kruskal.vertices);
    }
}
