package com.gyan.datastructure.graph.v2.weighted.impl;



import com.gyan.datastructure.graph.v2.weighted.Graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EdgeList implements Graph {
    private List<Edge> edges;
    private GraphType graphType;
    private int numberOfVertices;
    public EdgeList(int numberOfVertices, GraphType graphType) {
        edges = new ArrayList<>();
        this.graphType = graphType;
        this.numberOfVertices = numberOfVertices;
    }

    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,this.numberOfVertices).boxed().collect(Collectors.toList());

    }

    @Override
    public void addEdge(int source, int destination,int weight) {
        isValidVertex(source);
        isValidVertex(destination);
        edges.add(new Edge(source,destination,weight));
        if(graphType == GraphType.UNDIRECTED)
            edges.add(new Edge(destination,source,weight));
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
    public int getEdgeWeight(int source, int destination) {
        for (Edge edge:edges
             ) {
            if(edge.source == source && edge.destination == destination){
                return edge.weight;
            }
        }
        return 0;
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
