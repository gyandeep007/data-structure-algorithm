package com.gyan.datastructure.graph.v2.algorithm;

import com.gyan.datastructure.graph.v2.unweighted.Graph;
import com.gyan.datastructure.graph.v2.unweighted.impl.AdjacencyList;
import com.gyan.datastructure.graph.v2.weighted.impl.AdjacencyEdgeList;
import com.gyan.datastructure.graph.v2.weighted.impl.EdgeList;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BFSTraversalTest {

    @Test
    void bfs() {
        Graph graph = createGraph();
        BFSTraversal.bfs(graph,0);
    }

    Graph createGraph(){
        Graph graph = new AdjacencyList(7, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        graph.addEdge(5,6);
        return graph;
    }

    @Test
    void solve3() {
        AdjacencyEdgeList graph = new AdjacencyEdgeList(5, com.gyan.datastructure.graph.v2.weighted.Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,10);
        graph.addEdge(0,4,3);
        graph.addEdge(1,4,4);
        graph.addEdge(4,1,1);
        graph.addEdge(1,2,2);
        graph.addEdge(4,2,8);
        graph.addEdge(4,3,2);
        graph.addEdge(2,3,9);
        graph.addEdge(3,2,7);
        List<BFSTraversal.DistanceInfo> distanceInfos = BFSTraversal.solve3(graph, 0);
        distanceInfos.stream().forEach(vertex-> System.out.println(vertex));
    }

    @Test
    void solve4() {
        com.gyan.datastructure.graph.v2.weighted.Graph graph = new EdgeList(5, com.gyan.datastructure.graph.v2.weighted.Graph.GraphType.DIRECTED);

        graph.addEdge(0, 1, -1);
        graph.addEdge(0, 2, 4);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 2);
        graph.addEdge(1, 4, 2);
        graph.addEdge(3, 2, 5);
        graph.addEdge(3, 1, 1);
        graph.addEdge(4, 3, -3);

         BFSTraversal.solve4(graph,0);
    }

    @Test
    void solve5() {
        AdjacencyEdgeList graph = new AdjacencyEdgeList(4, com.gyan.datastructure.graph.v2.weighted.Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1,10);
        graph.addEdge(0,3,30);
        graph.addEdge(0,2,15);
        graph.addEdge(1,3,40);
        graph.addEdge(2,3,50);
       // System.out.println(BFSTraversal.solve5(graph,2));
    }

    @Test
    void solve6() {
        AdjacencyEdgeList graph = new AdjacencyEdgeList(4, com.gyan.datastructure.graph.v2.weighted.Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,100);
        graph.addEdge(1,2,100);
        graph.addEdge(1,3,600);
        graph.addEdge(2,0,100);
        graph.addEdge(2,3,200);
        int cost = BFSTraversal.solve6(graph, 0, 3, 1);
        System.out.println(cost);
    }
}
