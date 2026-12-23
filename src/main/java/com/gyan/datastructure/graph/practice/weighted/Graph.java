package com.gyan.datastructure.graph.practice.weighted;

import java.util.List;
import java.util.stream.Collectors;

public interface Graph {

    enum GraphType{
        UNDIRECTED,
        DIRECTED
    }

     void addEdge(int v1,int v2,int weight);

     List<Integer> getNeighbours(int v);

     default void addEdge(char v1,char v2,int weight){
         int vertex1 = v1-'A';
         int vertex2 = v2-'A';
         addEdge(vertex1,vertex2,weight);
     }
     default List<Character> getNeighboursByName(char v){
         return getNeighbours(v).stream().map(vertex->(char)(vertex-'A')).collect(Collectors.toList());
     }

     List<Integer> getAllVertices();

     default List<Character> getAllVerticesByName(){
       return   getAllVertices().stream().map(v->(char)(v-'A')).collect(Collectors.toList());
     }

}
