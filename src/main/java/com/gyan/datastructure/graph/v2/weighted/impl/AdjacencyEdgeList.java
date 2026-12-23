package com.gyan.datastructure.graph.v2.weighted.impl;

import com.gyan.datastructure.graph.v2.weighted.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyEdgeList implements Graph {
    private List<List<Edge>> graph ;
    int numberOfVertices ;
    GraphType graphType;

    public AdjacencyEdgeList(int numberOfVertices, GraphType graphType) {
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
        graph = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            graph.add(new ArrayList<>());
        }
    }



    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,numberOfVertices).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination, int weight) {
        isValidVertex(source);
        isValidVertex(destination);
        graph.get(source).add(new Edge(source,destination,weight));
        if(graphType == GraphType.UNDIRECTED){
            graph.get(destination).add(new Edge(destination,source,weight));
        }
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
       return graph.get(vertex).stream().map(edge->edge.getDestination()).collect(Collectors.toList());

    }

    public List<Edge> getNeighboursWithWeight(int vertex) {
       return graph.get(vertex);

    }

    @Override
    public int getEdgeWeight(int source, int destination) {
        return graph.get(source).stream().filter(edge->edge.destination==destination).findFirst().get().getWeight();
    }

    @Override
    public List<Edge> getEdges() {
        return null;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
