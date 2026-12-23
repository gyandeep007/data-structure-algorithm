package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class StronglyConnectedComponentTest {

    @Test
    void kosaraju() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,4);
        graph.addEdge(1,5);
        graph.addEdge(1,2);
        graph.addEdge(2,3);
        graph.addEdge(2,6);
        graph.addEdge(3,2);
        graph.addEdge(3,7);
        graph.addEdge(7,3);
        graph.addEdge(7,6);
        graph.addEdge(6,5);
        graph.addEdge(4,5);
        graph.addEdge(4,0);
        graph.addEdge(5,6);
        List<List<Integer>> kosaraju = StronglyConnectedComponent.kosaraju(graph);
        for (List<Integer> temp : kosaraju){
            System.out.println(temp);
        }
    }

    @Test
    void tarjan() {
        int[] lowlink = new int[8];
        boolean[] visited = new boolean[8];
        Arrays.fill(lowlink,-1);
        Stack<Integer> stack = new Stack<>();
        List<List<Integer>> output = new ArrayList<>();
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
//        graph.addEdge(0,1);
//        graph.addEdge(1,4);
//        graph.addEdge(4,0);
//        graph.addEdge(1,5);
//        graph.addEdge(1,2);
//        graph.addEdge(2,3);
//        graph.addEdge(2,6);
//        graph.addEdge(3,2);
//        graph.addEdge(3,7);
//        graph.addEdge(7,3);
//        graph.addEdge(7,6);
//        graph.addEdge(6,5);
//        graph.addEdge(4,5);
//
//        graph.addEdge(5,6);
        graph.addEdge(0,2);
        graph.addEdge(1,0);
        graph.addEdge(1,3);
        graph.addEdge(2,1);
        graph.addEdge(2,3);
        graph.addEdge(2,4);
        graph.addEdge(4,6);
        graph.addEdge(4,5);
        graph.addEdge(6,4);
        graph.addEdge(6,7);
        graph.addEdge(7,6);
        graph.addEdge(7,5);
        graph.addEdge(5,3);
        graph.addEdge(3,5);
        StronglyConnectedComponent.tarjan(graph,8);
        System.out.println(output);
    }

    @Test
    void testTarjan() {
        Graph graph = new AdjacencyList(7, Graph.GraphType.DIRECTED);
        graph.addEdge(0,4);
        graph.addEdge(4,1);
        graph.addEdge(1,0);
        graph.addEdge(5,4);
        graph.addEdge(5,1);
        graph.addEdge(2,1);
        graph.addEdge(2,3);
        graph.addEdge(3,2);
        graph.addEdge(5,6);
        graph.addEdge(6,5);
        graph.addEdge(6,2);

        List<List<Integer>> lists = StronglyConnectedComponent.tarjan(graph, graph.size());
        System.out.println(lists);

    }
}
