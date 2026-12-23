package com.gyan.datastructure.graph.v2.unweighted.impl;

import com.gyan.datastructure.graph.v2.unweighted.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyArrayList implements Graph {
    List<List<Integer>> vertices;
    private int numberOfVertices;
    private GraphType graphType;

    public AdjacencyArrayList(int numberOfVertices, GraphType graphType) {
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
         vertices = new ArrayList<>(numberOfVertices);
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(new ArrayList<>());
        }

    }

    @Override
    public List<Integer> getVertices() {
         return IntStream.range(0,this.numberOfVertices).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination) {
   isValidVertex(source);
   isValidVertex(destination);
       vertices.get(source).add(destination);
       if(graphType == GraphType.UNDIRECTED)
           vertices.get(destination).add(source);
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
        return vertices.get(vertex);
    }

    @Override
    public List<Edge> getEdges() {

        List<Edge> edgeList = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            for (int neighbour:getNeighbours(i)
                 ) {
                edgeList.add(new Edge(i,neighbour));
            }
        }

        return edgeList;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
