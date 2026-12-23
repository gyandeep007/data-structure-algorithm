package com.gyan.datastructure.graph.v1.algorithms;

import com.gyan.datastructure.graph.v1.AdjacencySet;
import com.gyan.datastructure.graph.v1.Graph;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DFSTraversalTest {

    @Test
    void dfs() {
        Graph graph = createGraph();
        boolean[] visited = new boolean[7];
        DFSTraversal.dfs(graph,0,visited);
    }

    @Test
    void dfsV1() {
        Graph graph = createGraph();
        boolean[] visited = new boolean[7];
        DFSTraversal.dfsV1(graph,0,visited);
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

    Graph createGraph1(){
        Graph graph = new AdjacencySet(3);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(2,0);
        return graph;
    }

    @Test
    void solve1() {
        Graph graph = createGraph();
        boolean[] visited = new boolean[7];
        System.out.println(DFSTraversal.solve1(graph,0,8,visited));
    }

    @Test
    void solve2() {
        Graph graph = createGraph1();
        boolean[] visited = new boolean[7];
        System.out.println(DFSTraversal.solve2(graph,0,-1,visited));
    }

    @Test
    void solve3Util() {
        Graph graph = createGraph2();
        System.out.println(DFSTraversal.solve3Util(graph));
    }

    Graph createGraph2(){
        Graph graph = new AdjacencySet(4);
        graph.addEdge(1,0);
        graph.addEdge(3,0);
        graph.addEdge(2,3);
        graph.addEdge(0,2);
        return graph;
    }
    Graph createGraph3(){
        Graph graph = new AdjacencySet(4, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,3);
        return graph;
    }

    @Test
    void solve4() {
        Graph graph = createGraph4V1();
        List<Integer> list =  DFSTraversal.solve4(graph);
        System.out.println(list);
    }

    Graph createGraph4(){
        Graph graph = new AdjacencySet(6, Graph.GraphType.DIRECTED);
        graph.addEdge(5,0);
        graph.addEdge(4,0);
        graph.addEdge(5,2);
        graph.addEdge(4,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        return graph;
    }
    Graph createGraph4V1(){
        Graph graph = new AdjacencySet(3, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(2,0);
        graph.addEdge(1,2);

        return graph;
    }

    @Test
    void solve5() {
        Graph graph = createGraph5();
        int n = graph.getVertices().size();
        List<String> output = new ArrayList<>();
        boolean[] visited = new boolean[n];
        DFSTraversal.solve5(graph,2,1,visited,"",output);
        System.out.println(output);
    }

    Graph createGraph5(){
        Graph graph = new AdjacencySet(6, Graph.GraphType.DIRECTED);
        graph.addEdge(5,0);
        graph.addEdge(4,0);
        graph.addEdge(5,2);
        graph.addEdge(4,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(0,3);
        return graph;
    }
}
