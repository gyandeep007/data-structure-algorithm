package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TopologicalSortTest {

    @Test
    void topologicalSort() {
        int n=6;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
        List<List<Integer>> lists = TopologicalSort.topologicalSort(graph);
        System.out.println(lists);
    }

    @Test
    void topologicalSort1() {
        int n=6;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
        List<Integer> lists = TopologicalSort.topologicalOrder(graph);
        System.out.println(lists);
    }

    @Test
    void printAllTopologicalPath() {
        int n=6;
        Graph graph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);
         TopologicalSort.printAllTopologicalPath(graph);

    }

    @Test
    void testTopologicalSort1() {
    }
}
