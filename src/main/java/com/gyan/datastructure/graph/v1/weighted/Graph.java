package com.gyan.datastructure.graph.v1.weighted;

import java.util.List;
import java.util.stream.Collectors;

public interface Graph {

    enum GraphType{
        DIRECTED,
        UNDIRECTED
    }

    void addEdge(int source,int destination,int weight);
    default void addEdge(char source,char destination,int weight){
        int vertex1 = source-'A';
        int vertex2 = destination-'A';
        addEdge(vertex1,vertex2,weight);
    }

    List<Integer> getNeighbours(int currentVertex);

    default List<Character> getNeighbours(char currentVertex){
        return getNeighbours(currentVertex-65).stream().map(vertex->(char)(vertex+65)).collect(Collectors.toList());

    }

    List<Integer> getAllVertex();

    default List<Character> getVertices(){
        return   getAllVertex().stream().map(v->(char)(v+65)).collect(Collectors.toList());
    }

    int getEdgeWeight(int source,int destination);
   default int getEdgeWeight(char source,char destination){
       int vertex1 = source-'A';
       int vertex2 = destination-'A';
      return getEdgeWeight(vertex1,vertex2);
    }
}
