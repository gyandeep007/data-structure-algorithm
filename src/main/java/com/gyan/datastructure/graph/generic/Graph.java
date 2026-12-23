package com.gyan.datastructure.graph.generic;

import java.util.List;

public interface Graph {


    enum GraphType{
        DIRECTED,
        UNDIRECTED
    }

    void addEdge(char source,char destination);
    List<Character> getAdjacentVertices(char currentVertex);

     boolean isValidVertex(char vertex);
     int getNumOfVertices();
     List<Character> getVertices();

}
