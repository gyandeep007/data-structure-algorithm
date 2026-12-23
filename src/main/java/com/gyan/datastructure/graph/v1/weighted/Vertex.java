package com.gyan.datastructure.graph.v1.weighted;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Vertex {
    public int data;
    public Map<Integer,Integer> neighbours = new HashMap<>();

    public Vertex(int data) {
        this.data = data;
    }

    public void addNeighbour(int neighbour,int weight){
        neighbours.put(neighbour,weight);
    }

    public List<Integer> getNeighbours(){
       return neighbours.keySet().stream().sorted().collect(Collectors.toList());
    }

    public int getNeighbourWeight(int neighbour){
        return neighbours.get(neighbour);
    }
}

