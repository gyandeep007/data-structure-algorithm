package com.gyan.datastructure.graph.v4.impl;

import com.gyan.datastructure.graph.v4.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EdgeList implements Graph {
    List<Neighbour> graph;
    int verticesCount;
    GraphType graphType;

    public EdgeList(int verticesCount,GraphType graphType){
        this.verticesCount = verticesCount;
        this.graphType =graphType;
        graph = new ArrayList<>();
    }
    public EdgeList(int verticesCount,int edgeCount,int[][] edge){
        this.verticesCount = verticesCount;
        graph = new ArrayList<>();
        for (int i = 0; i <edgeCount ; i++) {
            graph.add(new Neighbour(edge[i][0],edge[i][1]));
        }
    }
    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,verticesCount).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination, int weight) {
       isValidVertex(source);
       isValidVertex(destination);
       graph.add(new Neighbour(source,destination,weight));
       if(graphType == GraphType.UNDIRECTED){
           graph.add(new Neighbour(destination,source,weight));
       }
    }

    @Override
    public List<Neighbour> getNeighbours(int vertex) {
        isValidVertex(vertex);
        List<Neighbour> neighbours = new ArrayList<>();
        for (Neighbour neighbour : graph) {
            if(neighbour.source == vertex)
                neighbours.add(neighbour);
        }
        return neighbours;
    }

    @Override
    public List<Neighbour> getEdges() {
        return new ArrayList<>(graph);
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
