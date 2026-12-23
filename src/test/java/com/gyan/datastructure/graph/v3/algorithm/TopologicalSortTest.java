package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TopologicalSortTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(5,1);
        graph.addEdge(1,2);
        graph.addEdge(1,6);
        graph.addEdge(1,4);
        graph.addEdge(7,0);
        graph.addEdge(7,1);
        graph.addEdge(0,6);
        graph.addEdge(3,0);
        graph.addEdge(3,4);
        System.out.println(TopologicalSort.solve1(graph));
    }

    @Test
    void solve2() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(5,1);
        graph.addEdge(1,2);
        graph.addEdge(1,6);
        graph.addEdge(1,4);
        graph.addEdge(7,0);
        graph.addEdge(7,1);
        graph.addEdge(0,6);
        graph.addEdge(3,0);
        graph.addEdge(3,4);
        System.out.println(TopologicalSort.solve2(graph));
    }

    @Test
    void solve3() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(5,1);
        graph.addEdge(1,2);
        graph.addEdge(1,6);
        graph.addEdge(1,4);
        graph.addEdge(7,0);
        graph.addEdge(7,1);
        graph.addEdge(0,6);
        graph.addEdge(3,0);
        graph.addEdge(3,4);
        TopologicalSort.solve3(graph);
    }

    @Test
    void solve3T1() {
        Graph graph = new AdjacencyList(6, Graph.GraphType.DIRECTED);
        graph.addEdge(4,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
        TopologicalSort.solve3(graph);
    }

    @Test
    void solve3T2() {
        Graph graph = new AdjacencyList(6, Graph.GraphType.DIRECTED);
        graph.addEdge(4,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
        TopologicalSort.solve3(graph);
    }

}
