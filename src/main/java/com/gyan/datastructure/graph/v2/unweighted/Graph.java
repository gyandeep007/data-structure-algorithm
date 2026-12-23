package com.gyan.datastructure.graph.v2.unweighted;

import com.gyan.datastructure.graph.v2.unweighted.impl.Edge;

import java.util.List;
import java.util.stream.Collectors;

public interface Graph {
    enum GraphType {
        DIRECTED,
        UNDIRECTED
    }

    List<Integer> getVertices();

    default List<Character> getVertexList() {
        return getVertices().stream().map(vertex -> (char) (65 + vertex)).collect(Collectors.toList());
    }

    void addEdge(int source, int destination);

    default void addEdge(char source, char destination) {
        int sourceTemp = source - 'a';
        int destinationTemp = destination - 'a';
        addEdge(sourceTemp, destinationTemp);
    }

    List<Integer> getNeighbours(int vertex);
    default List<Character> getNeighbours(char vertex){
       return getNeighbours(vertex-'a').stream().map(v->(char)(v+65)).collect(Collectors.toList());
    }

    List<Edge> getEdges();
}
