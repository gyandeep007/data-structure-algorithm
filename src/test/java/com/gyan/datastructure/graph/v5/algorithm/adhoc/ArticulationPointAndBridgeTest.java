package com.gyan.datastructure.graph.v5.algorithm.adhoc;


import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.GraphType;
import com.gyan.datastructure.graph.v5.impl.AdjacencyList;
import org.junit.jupiter.api.Test;



class ArticulationPointAndBridgeTest {

    @Test
    void solve() {
        Graph graph = new AdjacencyList(8, GraphType.UNDIRECTED);
        graph.addEdge(1,2);
        graph.addEdge(1,3);
        graph.addEdge(2,3);
        graph.addEdge(2,4);
        graph.addEdge(4,5);
        graph.addEdge(5,6);
        graph.addEdge(6,7);
        graph.addEdge(4,7);
        ArticulationPointAndBridge.solve(graph,1);

    }
}