package com.gyan.datastructure.graph.v3;



import com.gyan.datastructure.graph.v3.impl.Edge;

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

    void addEdge(int source, int destination,int weight);

    default void addEdge(char source, char destination,int weight) {
        int sourceTemp = source - 'a';
        int destinationTemp = destination - 'a';
        addEdge(sourceTemp, destinationTemp, weight);
    }

    default void addEdge(char source, char destination) {
        int sourceTemp = source - 'a';
        int destinationTemp = destination - 'a';
        addEdge(sourceTemp, destinationTemp, 1);
    }

    default void addEdge(int source,int destination){
        addEdge(source,destination,1);
    }

    List<Edge> getNeighbours(int vertex);


    List<Edge> getEdges();
    int size();
}
