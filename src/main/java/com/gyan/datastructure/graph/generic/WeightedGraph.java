package com.gyan.datastructure.graph.generic;


import java.util.List;

public interface WeightedGraph {
    enum GraphType{
        DIRECTED,
        UNDIRECTED
    }

    void addEdge(char source,char destination,int weight);
    List<Character> getAdjacentVertices(char currentVertex);
     int getEdgeWeight(char source,char destination);

    boolean isValidVertex(char vertex);
    int getNumOfVertices();
    List<Character> getVertices();
}
