package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;

import java.util.*;

public class  ShortestPath {

    //shortest path in unweighted graph
    public static DistanceInfo buildDistanceTable1(Graph graph, int source) {
        int n = graph.size();
        int[] distance = new int[n];
        int[] parent = new int[n];
        Arrays.fill(distance, -1);
        Arrays.fill(parent, -1);
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        distance[source] = 0;
        parent[source] = 0;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (Edge neighbour : graph.getNeighbours(current)) {
                if (distance[neighbour.neighbour] == -1) {
                    distance[neighbour.neighbour] = distance[current] + 1;
                    parent[neighbour.neighbour] = current;
                    queue.add(neighbour.neighbour);
                }
            }
        }
        return DistanceInfo.of(distance, parent);
    }

    //shortest path from source to all vertices with positive weight
    //Dijkstra's algorithm
    public static DistanceInfo buildDistanceTable2(Graph graph, int source) {
        int n = graph.size();
        int[] distance = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        distance[source] = 0;
        parent[source] = 0;
        PriorityQueue<Neighbour> pq = new PriorityQueue<>(Comparator.comparingInt(neighbour -> neighbour.weight));
        Neighbour sourceNeighbour = new Neighbour(source, 0);

        pq.add(sourceNeighbour);
        while (!pq.isEmpty()) {
            Neighbour current = pq.poll();
            visited[current.vertex] = true;
            for (Edge neighbour : graph.getNeighbours(current.vertex)) {
                if (!visited[neighbour.neighbour]) {
                    int newDistance = distance[current.vertex] + neighbour.weight;
                    if (newDistance < distance[neighbour.neighbour]) {

                        distance[neighbour.neighbour] = newDistance;
                        parent[neighbour.neighbour] = current.vertex;
                        pq.add(new Neighbour(neighbour.neighbour, newDistance));
                    }
                }
            }
        }
        return DistanceInfo.of(distance, parent);
    }

    static class Neighbour {
        int vertex;
        int weight;

        public Neighbour(int vertex, int weight) {
            this.vertex = vertex;
            this.weight = weight;
        }
    }
    //bellman ford algorithm
    public static DistanceInfo buildDistanceTable3(Graph graph,int source){
        int n = graph.size();
        int[] distance = new int[n];
        int[] parent = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        Arrays.fill(parent,-1);
        distance[source] = 0;
        parent[source] = source;

        for (int i = 0; i <n-1 ; i++) {
            for (Edge neighbour : graph.getEdges()) {
                if(distance[neighbour.vertex] != Integer.MAX_VALUE
                        && distance[neighbour.vertex]+ neighbour.weight<distance[neighbour.neighbour]){
                    distance[neighbour.neighbour] = distance[neighbour.vertex]+ neighbour.weight;
                    parent[neighbour.neighbour] = neighbour.vertex;
                }
            }
        }

        for (Edge neighbour : graph.getEdges()) {
            if(distance[neighbour.vertex] != Integer.MAX_VALUE
                    && distance[neighbour.vertex]+ neighbour.weight<distance[neighbour.neighbour]){
               throw new RuntimeException("negative cycle detected");
            }
        }
        return DistanceInfo.of(distance,parent);
    }

    //all pair shortest path Floyd warshal algorithm
    public static int[][] buildDistanceTable4(Graph graph){
        int n = graph.size();
        int[][] matrix = new int[n][n];

        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                if(i==j)
                    matrix[i][j]=0;
                else
                    matrix[i][j] = Integer.MAX_VALUE;
            }
        }
        for (Edge neighbour : graph.getEdges()) {
            matrix[neighbour.vertex][neighbour.neighbour] = neighbour.weight;
        }
        for (int k = 0; k <n ; k++) {
            for (int i = 0; i <n ; i++) {
                for (int j = 0; j <n ; j++) {
                  if(matrix[i][k] != Integer.MAX_VALUE && matrix[k][j] != Integer.MAX_VALUE && matrix[i][k]+matrix[k][j] < matrix[i][j]){
                      matrix[i][j] = matrix[i][k]+matrix[k][j];
                  }
                }
            }
        }
      return matrix;
    }

    //find minimax path
    public static void findMinimaxPath(int[][] mat){

        for (int k=0;k<mat.length;k++){
            for (int i = 0; i <mat.length ; i++) {
                for (int j=0;j<mat.length;j++){
                    mat[i][j] = Math.min(mat[i][j],Math.max(mat[i][k],mat[k][j]));
                }
            }
        }
    }

    static class DistanceInfo {
        int[] distance;
        int[] parent;

        public DistanceInfo(int[] distance, int[] parent) {
            this.distance = distance;
            this.parent = parent;
        }

        static DistanceInfo of(int[] distance, int[] parent) {
            return new DistanceInfo(distance, parent);
        }

        @Override
        public String toString() {
            return "DistanceInfo{" +
                    "distance=" + Arrays.toString(distance) +
                    ", parent=" + Arrays.toString(parent) +
                    '}';
        }
    }

    public static String getPath(int vertex,int[] parent){
        StringBuilder sb = new StringBuilder();
        sb.append(vertex);
        while (vertex != parent[vertex]){
            sb.append(parent[vertex]);
            vertex = parent[vertex];
        }
       return sb.reverse().toString();
    }

}
