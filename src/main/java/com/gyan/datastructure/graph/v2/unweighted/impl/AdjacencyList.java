package com.gyan.datastructure.graph.v2.unweighted.impl;

import com.gyan.datastructure.graph.v2.unweighted.Graph;
import lombok.Getter;
import lombok.Setter;

import java.util.*;
import java.util.stream.Collectors;

public class AdjacencyList implements Graph {
    private List<Vertex> vertices;
    private int numberOfVertices;
    private GraphType graphType;

    public AdjacencyList(int numberOfVertices,GraphType graphType){
        vertices = new ArrayList<>(numberOfVertices);
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(new Vertex(i));
        }
    }

    @Override
    public List<Integer> getVertices() {
        return vertices.stream().map(v->v.getVertex()).collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination) {
       isValidVertex(source);
       isValidVertex(destination);
       vertices.get(source).addNeighbour(destination);
       if(graphType == GraphType.UNDIRECTED)
           vertices.get(destination).addNeighbour(source);
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
        return vertices.get(vertex).getNeighbours();
    }

    @Override
    public List<Edge> getEdges() {
        List<Edge> edgeList = new ArrayList<>();
        for (int vertex = 0; vertex <getVertices().size() ; vertex++) {
            for (int neighbour:getNeighbours(vertex)
                 ) {
                edgeList.add(new Edge(vertex,neighbour));
            }
        }
        return edgeList;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }

    @Getter
    @Setter
    static class Vertex{
        int vertex;
        List<Integer> neighbours;

        public Vertex(int vertex){
            this.vertex = vertex;
            neighbours = new ArrayList<>();
        }

        public void addNeighbour(int neighbour){
            neighbours.add(neighbour);
        }

        public List<Integer> getNeighbours(){
            List<Integer> neighbourList = new ArrayList<>(neighbours);
             Collections.sort(neighbourList);
             return neighbourList;
        }

    }
}
