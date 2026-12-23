package com.gyan.datastructure.graph.v1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdjacencyMatrixTest {
    Graph graph = new AdjacencyMatrix(5);
    @Test
    void addEdge() {
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('C','D');
        graph.addEdge('C','E');
        graph.addEdge('D','E');
    }

    @Test
    void getNeighbours() {
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('C','D');
        graph.addEdge('C','E');
        graph.addEdge('D','E');
        List<Character> neighbours = graph.getNeighbours('C');
        System.out.println(neighbours);
    }

    @Test
    void getAllVertex() {
        List<Character> vertices = graph.getVertices();
        System.out.println(vertices);
    }
}
