package com.gyan.algorithm.graph.cycledetection;

import com.gyan.algorithm.graph.GraphProblem;
import com.gyan.algorithm.graph.GraphTraversal;
import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;
import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CycleDetectionTest {

    @Test
    void hasCycleUtil() {

        Graph graph = createGraph();
        boolean hasCycle = CycleDetection.hasCycleUtil(graph, 'E');
        System.out.println(hasCycle);
    }


    Graph createGraph(){
        Graph graph = new AdjacencySet(5, Graph.GraphType.UNDIRECTED);
        graph.addEdge('A','B');
        graph.addEdge('B','C');
      //  graph.addEdge('A','C');
        graph.addEdge('A','D');
        graph.addEdge('D','E');
   return graph;
    }

    @Test
    void test(){
        int i=1;
        System.out.println(i^1);
    }

    @Test
    void hasCycleDirected() {
        Graph graph = new AdjacencySet(4, Graph.GraphType.DIRECTED);
        graph.addEdge(1,0);
        graph.addEdge(0,2);
        graph.addEdge(2,3);
        graph.addEdge(3,0);
        boolean[] visited = {false,false,false,false};
        boolean[] stack = {false,false,false,false};
        assertEquals(true,CycleDetection.hasCycleDirected(graph,visited,stack,0));
    }
}
