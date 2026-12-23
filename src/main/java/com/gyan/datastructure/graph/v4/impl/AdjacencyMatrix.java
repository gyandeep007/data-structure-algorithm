package com.gyan.datastructure.graph.v4.impl;


import com.gyan.datastructure.graph.v4.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyMatrix implements Graph {
    int[][] graph;
    int verticesCount;
    GraphType graphType;

    public AdjacencyMatrix(int verticesCount,GraphType graphType){
        this.verticesCount = verticesCount;
        graph = new int[verticesCount][verticesCount];
        this.graphType = graphType;
    }
    public AdjacencyMatrix(int verticesCount){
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
         graph[source][destination]=weight;

         if(graphType == GraphType.UNDIRECTED){
             graph[destination][source] = weight;
         }
    }

    @Override
    public List<Neighbour> getNeighbours(int vertex) {
      List<Neighbour> neighbours = new ArrayList<>();
        for (int i = 0; i <graph[vertex].length ; i++) {
            if(graph[vertex][i] != 0) {
                neighbours.add(new Neighbour(vertex, i, graph[vertex][i]));
            }
        }
        return neighbours;
    }

    @Override
    public List<Neighbour> getEdges() {
        List<Neighbour> neighbours = new ArrayList<>();

        for (int i = 0; i <graph.length ; i++) {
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
