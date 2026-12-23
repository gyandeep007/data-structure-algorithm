package com.gyan.datastructure.graph.v4.impl;

import com.gyan.datastructure.graph.v4.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyList implements Graph {
    private List<List<Neighbour>> graph;
    int verticesCount;
    GraphType graphType;

    public AdjacencyList(int verticesCount,GraphType graphType){
        this.graphType = graphType;
        this.verticesCount = verticesCount;
        graph = new ArrayList<>();
        for (int i = 0; i <verticesCount ; i++) {
            graph.add(new ArrayList<>());
        }
    }
    public AdjacencyList(int verticesCount){
        this(verticesCount,GraphType.UNDIRECTED);
    }
    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,verticesCount).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination, int weight) {
         isValidVertex(source);
         isValidVertex(destination);
         graph.get(source).add(new Neighbour(source,destination,weight));
         if(graphType == GraphType.UNDIRECTED)
             graph.get(destination).add(new Neighbour(destination,source,weight));
    }

    @Override
    public List<Neighbour> getNeighbours(int vertex) {
       isValidVertex(vertex);
        return graph.get(vertex);
    }

    @Override
    public List<Neighbour> getEdges() {
        List<Neighbour> neighbours = new ArrayList<>();
        for (int i = 0; i <verticesCount ; i++) {
            neighbours.addAll(getNeighbours(i));
        }
        return neighbours;
    }

    @Override
    public int size() {
        return verticesCount;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= verticesCount )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
