package com.gyan.datastructure.graph.v2.unweighted.impl;

import com.gyan.datastructure.graph.v2.unweighted.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyMatrix implements Graph {

    private int[][] matrix;
    private GraphType graphType;
    int numberOfVertices;
    public AdjacencyMatrix(int numberOfVertices,GraphType graphType){
        this.numberOfVertices = numberOfVertices;
        matrix = new int[numberOfVertices][numberOfVertices];
        this.graphType = graphType;
    }
    public AdjacencyMatrix(int numberOfVertices){
        this(numberOfVertices,GraphType.UNDIRECTED);
    }


    @Override
    public List<Integer> getVertices() {
        return IntStream.range(0,this.numberOfVertices).boxed().collect(Collectors.toList());
    }

    @Override
    public void addEdge(int source, int destination) {
        isValidVertex(source);
        isValidVertex(destination);

        matrix[source][destination] = 1;
        if(graphType == GraphType.UNDIRECTED){
            matrix[destination][source]=1;
        }
    }

    @Override
    public List<Integer> getNeighbours(int vertex) {
        isValidVertex(vertex);
        List<Integer> neighbours = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            if(matrix[vertex][i] == 1)
                neighbours.add(i);
        }
        return neighbours;
    }

    @Override
    public List<Edge> getEdges() {
        List<Edge> edgeList = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            for (int j = 0; j <numberOfVertices ; j++) {
                if(matrix[i][j] == 1){
                    edgeList.add(new Edge(i,j));
                }
            }
        }
        return edgeList;
    }

    public void isValidVertex(int vertex){
        if(vertex<0 || vertex >= numberOfVertices )
            throw new IllegalArgumentException("vertex is not valid :"+vertex);
    }
}
