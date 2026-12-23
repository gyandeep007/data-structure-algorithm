package com.gyan.datastructure.graph.v2.weighted.impl;

import com.gyan.datastructure.graph.v2.weighted.Graph;
import com.gyan.datastructure.graph.v2.weighted.impl.Edge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyArrayList implements Graph {
    List<Map<Integer,Integer>> vertices;
    private int numberOfVertices;
    private GraphType graphType;

    public AdjacencyArrayList(int numberOfVertices, GraphType graphType) {
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
         vertices = new ArrayList<>(numberOfVertices);
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(new HashMap<>());
        }

    }

    @Override
    public List<Integer> getVertices() {
         return IntStream.range(0,this.numberOfVertices).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination,int weight) {
   isValidVertex(source);
   isValidVertex(destination);
       vertices.get(source).put(destination,weight);
       if(graphType == GraphType.UNDIRECTED)
           vertices.get(destination).put(source,weight);
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
        return vertices.get(vertex).keySet().stream().collect(Collectors.toList());
    }

    @Override
    public int getEdgeWeight(int source, int destination) {
        isValidVertex(source);
        isValidVertex(destination);
        return vertices.get(source).get(destination);
    }

    @Override
    public List<Edge> getEdges() {

        List<Edge> edgeList = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            for (int neighbour:getNeighbours(i)
                 ) {
                edgeList.add(new Edge(i,neighbour,getEdgeWeight(i,neighbour)));
            }
        }

        return edgeList;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
