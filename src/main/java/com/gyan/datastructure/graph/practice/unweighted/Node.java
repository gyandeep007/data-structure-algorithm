package com.gyan.datastructure.graph.practice.unweighted;

import java.util.*;

public class Node{
    int vertex;
    Set<Integer> vertices = new HashSet<>();

    public Node(int vertex){
        this.vertex=vertex;
    }

    public void addNeighbour(int v){
        vertices.add(v);
    }

    public int getVertex(){
        return vertex;
    }

    public List<Integer> getNeighbours(){
        List<Integer> neighbors = new ArrayList<>();
        for (int i:vertices) {
            neighbors.add(i);
        }
        Collections.sort(neighbors);
        return neighbors;
    }
}
