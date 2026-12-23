package com.gyan.datastructure.graph.v2.unweighted.impl;

import com.gyan.datastructure.graph.v2.unweighted.Graph;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EdgeList implements Graph {
    private List<Edge> edges;
    private GraphType graphType;
    private int numberOfVertices;
    public EdgeList(int numberOfVertices,GraphType graphType) {
        edges = new ArrayList<>();
        this.graphType = graphType;
        this.numberOfVertices = numberOfVertices;
    }

    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,this.numberOfVertices).boxed().collect(Collectors.toList());

    }

    @Override
    public void addEdge(int source, int destination) {
        isValidVertex(source);
        isValidVertex(destination);
        edges.add(new Edge(source,destination));
        if(graphType == GraphType.UNDIRECTED)
            edges.add(new Edge(destination,source));
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
        isValidVertex(vertex);
        List<Integer> neighbours = new ArrayList<>();
        for (Edge edge:edges
             ) {
            if(edge.source == vertex)
                neighbours.add(edge.destination);
        }
        Collections.sort(neighbours);
        return neighbours;
    }

    @Override
    public List<Edge> getEdges() {
        List<Edge> edgeList = new ArrayList<>(edges);
        return edgeList;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
