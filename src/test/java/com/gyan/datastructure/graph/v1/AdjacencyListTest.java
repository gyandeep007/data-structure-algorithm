package com.gyan.datastructure.graph.v1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdjacencyListTest {
    Graph graph;
    @Test
    void addEdge() {
        graph.addEdge(0,1);
        graph.addEdge(2,3);
        graph.addEdge(1,2);
        graph.addEdge(1,3);

        for (int i = 0; i <graph.getVertices().size() ; i++) {
            System.out.println("Neighbour of vertex "+i+" :"+graph.getNeighbours(i));

        }
    }

    @Test
    void getNeighbours() {
    }

    @Test
    void getAllVertex() {
        Graph  graph = new AdjacencyList(4);
        List<Integer> vertices = graph.getAllVertex();
        System.out.println(vertices);
    }

    @BeforeEach
    void init(){
        graph = new AdjacencyList(4);

    }
}
