package com.gyan.datastructure.graph.v1.algorithms;

import com.gyan.datastructure.graph.v1.AdjacencySet;
import com.gyan.datastructure.graph.v1.EdgeList;
import com.gyan.datastructure.graph.v1.Graph;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BFSTraversalTest {

    @Test
    void bfs() {
        Graph graph = createGraph();
        boolean[] visited = new boolean[7];
        BFSTraversal.bfs(graph,0,visited);
    }

    Graph createGraph(){
        Graph graph = new AdjacencySet(7);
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
    void solve1() {
        Graph graph = createGraph1();
        System.out.println(BFSTraversal.solve1(graph));
    }

    Graph createGraph1(){
        Graph graph = new AdjacencySet(4);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,3);
      //  graph.addEdge(3,4);
        return graph;
    }

    @Test
    void solve2() {
        Graph graph = new EdgeList(Graph.GraphType.DIRECTED);
        graph.addEdge(5,0);
        graph.addEdge(4,0);
        graph.addEdge(5,2);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(4,1);
        List<Integer> sort = BFSTraversal.solve2(graph);
        System.out.println(sort);
    }

    @Test
    void buildDistanceTable(){
        com.gyan.datastructure.graph.v1.weighted.Graph graph = new com.gyan.datastructure.graph.v1.weighted.AdjacencySet(6, com.gyan.datastructure.graph.v1.weighted.Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,2);
        graph.addEdge(0,2,4);
        graph.addEdge(1,2,1);
        graph.addEdge(1,3,7);
        graph.addEdge(2,4,3);
        graph.addEdge(4,3,2);
        graph.addEdge(3,5,1);
        graph.addEdge(4,5,5);
        System.out.println("vertex"+"\t"+"distance"+"\t"+"last vertex");
        Map<Integer, BFSTraversal.DistanceInfo> integerDistanceInfoMap = BFSTraversal.buildDistanceTable(graph, 0);
        for (Map.Entry<Integer, BFSTraversal.DistanceInfo> entry:integerDistanceInfoMap.entrySet()) {
            System.out.println(entry.getKey()+"\t\t"+entry.getValue().distance+"\t\t\t"+entry.getValue().lastVertex);
        }

    }
}
