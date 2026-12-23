package com.gyan.datastructure.graph.v5.impl;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.GraphType;
import com.gyan.datastructure.graph.v5.Neighbour;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EdgeList implements Graph {
    private int vertexCount;
    private List<Edge> graph;
    private GraphType graphType;

    public EdgeList(int[][] edges,GraphType graphType,int vertexCount){
        this.vertexCount=vertexCount;
        for (int i = 0; i <edges.length ; i++) {
            this.addEdge(edges[i][0],edges[i][1]);
        }

    }
    @Override
    public List<Integer> getVertices() {
        return  IntStream.range(0,vertexCount).boxed().collect(Collectors.toList());
    }

    @Override
    public List<Neighbour> getNeighbours(int src) {
        validVertex(src);
        List<Neighbour> neighbours = new ArrayList<>();
        for (Edge edge:graph){
            if(edge.vertex ==src){
                neighbours.add(new Neighbour(edge.neighbour, edge.weight));
            }
        }
      return   neighbours.stream().sorted().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int vertex, int neighbour, int weight) {
    validVertex(vertex);
    validVertex(neighbour);
      graph.add(new Edge(vertex,neighbour,weight));
      if(graphType == GraphType.UNDIRECTED){
          graph.add(new Edge(neighbour,vertex,weight));
      }
    }

    private void validVertex(int vertex){
        if(vertex<0 || vertex>=vertexCount)
            throw new IllegalArgumentException("vertex is not valid:"+vertex+" size:"+vertexCount);
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Edge{
        int vertex;
        int neighbour;
        int weight;
    }
}
