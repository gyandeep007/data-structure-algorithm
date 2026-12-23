package com.gyan.datastructure.graph.v5.impl;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.GraphType;
import com.gyan.datastructure.graph.v5.Neighbour;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyList implements Graph {
    private int vertexCount;
    private List<List<Neighbour>> graph;
    private GraphType graphType;

    public AdjacencyList(int vertexCount,GraphType graphType){
        this.vertexCount=vertexCount;
        graph = new ArrayList<>();
        for (int i = 0; i <vertexCount ; i++) {
            graph.add(new ArrayList<>());
        }
        this.graphType=graphType;
    }

    public AdjacencyList(int vertexCount){
        this(vertexCount,GraphType.UNDIRECTED);
    }
    @Override
    public List<Integer> getVertices() {
        return  IntStream.range(0,vertexCount).boxed().collect(Collectors.toList());
    }

    @Override
    public List<Neighbour> getNeighbours(int src) {
        validVertex(src);
        return graph.get(src).stream().sorted().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int vertex, int neighbour, int weight) {
      validVertex(vertex);
      validVertex(neighbour);
      graph.get(vertex).add(new Neighbour(neighbour,weight));
      if(graphType==GraphType.UNDIRECTED){
          graph.get(neighbour).add(new Neighbour(vertex,weight));
      }
    }

    private void validVertex(int vertex){
        if(vertex<0 || vertex>=vertexCount)
            throw new IllegalArgumentException("vertex is not valid:"+vertex+" size:"+vertexCount);
    }
}
