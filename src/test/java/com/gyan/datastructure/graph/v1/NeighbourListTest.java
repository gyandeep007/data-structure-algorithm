package com.gyan.datastructure.graph.v1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NeighbourListTest {

    @Test
    void getAllVertex() {
        Graph graph = new EdgeList();
        graph.addEdge(0,1);
        graph.addEdge(2,3);
        graph.addEdge(3,1);
        graph.addEdge(1,2);

        for (int i = 0; i <graph.getVertices().size() ; i++) {
            System.out.println("Neighbour of vertex "+i+" :"+graph.getNeighbours(i));

        }
    }
}
