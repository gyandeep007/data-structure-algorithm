package com.gyan.datastructure.graph.v5.algorithm;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.GraphType;
import com.gyan.datastructure.graph.v5.impl.AdjacencyList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MSTTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencyList(5, GraphType.UNDIRECTED);
        graph.addEdge(0,1,3);
        graph.addEdge(0,4,8);
        graph.addEdge(1,2,4);
        graph.addEdge(1,3,2);
        graph.addEdge(2,3,10);
        graph.addEdge(3,4,11);
        System.out.println(MST.solve1(graph));
    }
}
