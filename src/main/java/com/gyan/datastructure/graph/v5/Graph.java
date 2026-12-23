package com.gyan.datastructure.graph.v5;

import java.util.List;

public interface Graph {

    List<Integer> getVertices();

    List<Neighbour> getNeighbours(int src);
    void addEdge(int vertex,int neighbour,int weight);
    default void addEdge(int vertex,int neighbour){
        addEdge(vertex,neighbour,1);
    }
}
