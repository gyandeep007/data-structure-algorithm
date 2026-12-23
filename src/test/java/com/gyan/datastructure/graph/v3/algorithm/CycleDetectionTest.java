package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import com.gyan.datastructure.graph.v3.impl.EdgeList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CycleDetectionTest {

    @Test
    void solve3() {
        int[][] edges = {
                {0,1},
                {1,2}

        };
        Graph graph = new EdgeList(3,2,edges);
        boolean iscycle = CycleDetection.solve3(graph);
        System.out.println(iscycle);
    }

    @Test
    void printCycle() {
        Graph graph = new AdjacencyList(5, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[5];
        int[] parentArray = new int[5];
        parentArray[0] = 0;
        System.out.println(CycleDetection.printCycle(graph,0,0,parentArray,visited));
    }
}
