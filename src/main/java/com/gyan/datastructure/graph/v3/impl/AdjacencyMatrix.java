package com.gyan.datastructure.graph.v3.impl;


import com.gyan.datastructure.graph.v3.Graph;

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
    public List<Edge> getNeighbours(int vertex) {
      List<Edge> neighbours = new ArrayList<>();
        for (int i = 0; i <graph[vertex].length ; i++) {
            if(graph[vertex][i] != 0) {
                neighbours.add(new Edge(vertex, i, graph[vertex][i]));
            }
        }
        return neighbours;
    }

    @Override
    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i <graph.length ; i++) {
            edges.addAll(getNeighbours(i));
        }
        return edges;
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
