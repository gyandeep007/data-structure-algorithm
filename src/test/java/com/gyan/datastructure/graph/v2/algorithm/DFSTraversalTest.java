package com.gyan.datastructure.graph.v2.algorithm;

import com.gyan.datastructure.graph.v2.unweighted.Graph;
import com.gyan.datastructure.graph.v2.unweighted.impl.AdjacencyList;
import com.gyan.datastructure.graph.v2.weighted.impl.AdjacencyEdgeList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DFSTraversalTest {

    @Test
    void preorder() {
        Graph graph = createGraph();
        DFSTraversal.preorder(graph);
    }

    @Test
    void postorder() {
        Graph graph = createGraph();
        DFSTraversal.postorder(graph);
    }

    Graph createGraph() {
        Graph graph = new AdjacencyList(7, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addEdge(3, 5);
        graph.addEdge(4, 5);
        graph.addEdge(5, 6);
        return graph;
    }

    @Test
    void solve2() {
        Graph graph = new AdjacencyList(3, Graph.GraphType.UNDIRECTED);
        boolean[] visited = new boolean[3];
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        boolean cycleExist = DFSTraversal.solve2(graph, 0, -1, visited);
        System.out.println(cycleExist);
    }

    @Test
    void solve3T1() {
        Graph graph = new AdjacencyList(4, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0, 1);
        graph.addEdge(1, 3);
        graph.addEdge(3, 2);
        graph.addEdge(2, 0);
        int[] colors = new int[4];
        boolean isBipartite = DFSTraversal.solve3(graph, 0, 1, colors);
        System.out.println(isBipartite);
    }

    @Test
    void solve3T2() {
        Graph graph = new AdjacencyList(5, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0, 1);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 2);
        graph.addEdge(2, 0);
        int[] colors = new int[5];
        boolean isBipartite = DFSTraversal.solve3(graph, 0, 1, colors);
        System.out.println(isBipartite);
    }

    @Test
    void solve3T3() {
      Graph graph = new AdjacencyList(9, Graph.GraphType.UNDIRECTED);
      graph.addEdge( 0, 1);
      graph.addEdge( 1, 2);
      graph.addEdge( 1, 7);
      graph.addEdge( 2, 3);
      graph.addEdge( 3, 5);
      graph.addEdge( 4, 6);
      graph.addEdge( 4, 8);
      graph.addEdge( 7, 8);
    //  graph.addEdge( 1, 3);
        int[] colors = new int[9];
        boolean isBipartite = DFSTraversal.solve3(graph, 0, 1, colors);
        System.out.println(isBipartite);

    }

    @Test
    void solve4Util() {
        Graph graph = new AdjacencyList(4, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(2,3);
        graph.addEdge(1,3);
        System.out.println(DFSTraversal.solve4Util(graph));
    }

    @Test
    void solve5() {
        Graph graph = new AdjacencyList(6, Graph.GraphType.DIRECTED);
        graph.addEdge(4,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,0);
        graph.addEdge(5,0);
        graph.addEdge(5,2);

        DFSTraversal.solve5(graph);
    }


    @Test
    void solve6() {
        Graph graph = new AdjacencyList(6, Graph.GraphType.DIRECTED);
        graph.addEdge(5,0);
        graph.addEdge(4,0);
        graph.addEdge(5,2);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,1);
        graph.addEdge(0,3);
        List<String> output = new ArrayList<>();
        DFSTraversal.solve6(graph,5,1,"",output);
        System.out.println(output);
    }

    @Test
    void solve7() {
        AdjacencyEdgeList graph = new AdjacencyEdgeList(8, com.gyan.datastructure.graph.v2.weighted.Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,1);
        graph.addEdge(0,2,1);
        graph.addEdge(2,3,1);
        graph.addEdge(2,4,1);
        graph.addEdge(3,1,1);
        graph.addEdge(3,5,1);
        graph.addEdge(4,5,1);
        graph.addEdge(6,7,1);
        DFSTraversal.solve7(graph);
    }
}
