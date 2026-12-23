package com.gyan.datastructure.graph.v1;

import java.util.List;
import java.util.stream.Collectors;

public interface Graph {
    public enum GraphType{
        UNDIRECTED,
        DIRECTED
    }
    void addEdge(int v1,int v2);
    default void addEdge(char v1,char v2){
        int vertex1 = v1-'A';
        int vertex2 = v2-'A';
        addEdge(vertex1,vertex2);
    }
    List<Integer> getNeighbours(int v);
    default List<Character> getNeighbours(char v){
        return getNeighbours(v-65).stream().map(vertex->(char)(vertex+65)).collect(Collectors.toList());
    }
    List<Integer> getAllVertex();

    default List<Character> getVertices(){
        return   getAllVertex().stream().map(v->(char)(v+65)).collect(Collectors.toList());
    }

    default List<Edge> getAllEdges(){
        return null;
    }

}
