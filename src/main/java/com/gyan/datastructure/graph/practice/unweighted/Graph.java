package com.gyan.datastructure.graph.practice.unweighted;

import java.util.ArrayList;
import java.util.List;

public interface Graph {
    enum GraphType{
        DIRECTED,
        UNDIRECTED
    }
    void addEdge(int v1,int v2);


    default void addEdge(char v1,char v2){
        int v11 = v1-'A';
        int v12 = v2-'A';
        addEdge(v11,v12);
    }
    List<Integer> getNeighbours(int v);
    default List<Character> getNeighbours(char ch){
        int v = ch-'A';
       List<Integer> vertices =  getNeighbours(v);
       List<Character>  charVertices = new ArrayList<>();
        for (int i:vertices) {
            charVertices.add((char)(65+i));
        }
        return charVertices;
    }

    List<Integer> getAllVertices();

    default List<Character> getAllVerticesByName(){
        List<Character> verticesByName  = new ArrayList<>();
        List<Integer>  vertices = getAllVertices();
        for (int i:vertices) {
            verticesByName.add((char)(65+i));
        }
        return verticesByName;
    }
}
