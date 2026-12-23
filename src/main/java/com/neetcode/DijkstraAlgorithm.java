package com.neetcode;

import java.util.ArrayList;
import java.util.List;

public class DijkstraAlgorithm {
    List<List<Neighbour>> graph;
    int n;

    public DijkstraAlgorithm(int[][] matrix,int n){
        this.n=n;
        for (int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        initializeGraph(matrix);
    }

    private void initializeGraph(int[][] matrix){
        for (int i=0;i<matrix.length;i++){
            graph.get(matrix[i][0]).add(Neighbour.of(matrix[i][1],matrix[i][2]));
        }
    }


    public List<Neighbour> getNeighbour(int source){
        return graph.get(source);
    }

    public static class Neighbour{
        int neighbour;
        int weight;

        public Neighbour(int neighbour, int weight) {
            this.neighbour = neighbour;
            this.weight = weight;
        }

        public static Neighbour of(int neighbour,int weight){
            return new Neighbour(neighbour,weight);
        }
    }
}
