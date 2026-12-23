package com.gyan.datastructure.graph.v2.algorithm;

import com.gyan.datastructure.graph.v2.unweighted.Graph;
import com.gyan.datastructure.graph.v2.weighted.impl.AdjacencyEdgeList;
import com.gyan.datastructure.graph.v2.weighted.impl.Edge;
import lombok.AllArgsConstructor;
import lombok.ToString;
import org.apache.commons.lang3.tuple.Pair;


import java.nio.file.Path;
import java.util.*;

public class BFSTraversal {
    public static void bfsUtil(Graph graph, int source, boolean[] visited) {
        visited[source] = true;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println(current + "-->");
            for (int neighbour : graph.getNeighbours(current)) {
                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
            }
        }
    }

    public static void bfs(Graph graph, int source) {
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if (!visited[vertex]) {
                bfsUtil(graph, vertex, visited);
            }
        }
    }

    //determine given graph bipartite or not using bfs
    public static boolean solve1(Graph graph) {
        Queue<Integer> queue = new ArrayDeque<>();
        int n = graph.getVertices().size();
        int[] colors = new int[n];
        for (int vertex : graph.getVertices()) {
            if (colors[vertex] == 0) {
                queue.add(vertex);
                colors[vertex] = 1;
                while (!queue.isEmpty()) {
                    int current = queue.poll();
                    int neighbourColor = colors[current] == 1 ? 2 : 1;
                    for (int neighbour : graph.getNeighbours(current)) {
                        if (colors[neighbour] == colors[current])
                            return false;
                        if (colors[neighbour] == 0) {
                            colors[neighbour] = neighbourColor;
                            queue.add(neighbour);
                        }

                    }
                }
            }

        }
        return true;
    }

    //topological sort using BFS approach - Kahn's algorithm
    public static void solve2(Graph graph) {
        int n = graph.getVertices().size();
        List<Integer>  list = new ArrayList<>();

        Queue<Integer> queue = new ArrayDeque<>();
        int[] inDegree = new int[n];
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            for (int neighbour : graph.getNeighbours(vertex)) {
                inDegree[neighbour]++;
            }
        }
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
                visited[i] = true;
            }
        }
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println(current+"-->");
            for (int neighbour : graph.getNeighbours(current)) {
                inDegree[neighbour]--;
                if(inDegree[neighbour] == 0)
                    queue.add(neighbour);
            }
        }

    }

    //find shortest path from source to all vertices in weighted graph
    //Dijkstra’s Algorithm
    public static List<DistanceInfo> solve3(AdjacencyEdgeList graph, int source){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        List<DistanceInfo> distanceTable = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            distanceTable.add(new DistanceInfo(-1,Integer.MAX_VALUE));
        }
        distanceTable.get(source).distance=0;
        distanceTable.get(source).lastVertex=source;
        PriorityQueue<EdgeInfo> queue = new PriorityQueue<>((e1,e2)->e1.weight-e2.weight);
        EdgeInfo sourceEdgeInfo = new EdgeInfo(source, 0);
        queue.add(sourceEdgeInfo);
        //this map store edges info
        //if two edges having same vertex with different edge weight
        //then we can remove edge with higher weight
        Map<Integer, EdgeInfo> vertexInfoMap = new HashMap<>();
        vertexInfoMap.put(source,sourceEdgeInfo);
        while (!queue.isEmpty()){
            EdgeInfo current = queue.poll();
                for (Edge edge : graph.getNeighboursWithWeight(current.vertex)) {
                if(!visited[edge.getDestination()]){
                    int newDistance = distanceTable.get(current.vertex).distance+edge.getWeight();
                    if(newDistance < distanceTable.get(edge.getDestination()).distance){
                        distanceTable.get(edge.getDestination()).distance=newDistance;
                        distanceTable.get(edge.getDestination()).lastVertex= current.vertex;
                        EdgeInfo neighbourEdgeInfo = vertexInfoMap.get(edge.getDestination());
                        if(neighbourEdgeInfo != null){
                            System.out.println("removing "+neighbourEdgeInfo+" because new less distance found"+newDistance);
                            queue.remove(neighbourEdgeInfo);
                        }

                         neighbourEdgeInfo = new EdgeInfo(edge.getDestination(), edge.getWeight());
                        queue.add(neighbourEdgeInfo);
                        vertexInfoMap.put(edge.getDestination(),neighbourEdgeInfo);
                    }
                }
            }

        }
        return distanceTable;
    }

    @AllArgsConstructor
    static class DistanceInfo{
        int lastVertex;
        int distance;

        public String toString(){
            return "lastVertex="+(char)(65+lastVertex)+", distance="+distance+"}";
        }

    }
    @AllArgsConstructor
    static class EdgeInfo{
        int vertex;
        int weight;

        @Override
        public String toString() {
            return "EdgeInfo{" +
                    "vertex=" + vertex +
                    ", weight=" + weight +
                    '}';
        }
    }

    //find shortest distance from source to all vertices (-negative edge)
    // Belmon Ford
    public static void solve4(com.gyan.datastructure.graph.v2.weighted.Graph graph, int source){
        int n = graph.getVertices().size();

        int[] parent = new int[n];
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        Arrays.fill(parent,-1);
        distance[source] = 0;
        for (int i = 0; i <n-1 ; i++) {
            for (Edge edge : graph.getEdges()) {
                if(distance[edge.getSource()]!= Integer.MAX_VALUE
                        && distance[edge.getSource()]+ edge.getWeight() < distance[edge.getDestination()]){
                    distance[edge.getDestination()] = distance[edge.getSource()]+ edge.getWeight();
                    parent[edge.getDestination()] = edge.getSource();
                }
            }
        }
        for (int i = 0; i <1 ; i++) {
            for (Edge edge : graph.getEdges()) {
                if(distance[edge.getDestination()] != 0
                && distance[edge.getSource()]+edge.getWeight() < distance[edge.getDestination()]){
                    throw new NoSuchElementException("graph contains negative cycle so shortest path does not exist ");
                }
            }
        }

        for (int i = 0; i <n ; i++) {
            System.out.print(parent[i]+"\t");
        }
        System.out.println();
        for (int i = 0; i <n ; i++) {
            System.out.print(distance[i]+"\t");
        }

    }



    //cheapest flight within k stops
    public static int solve6(AdjacencyEdgeList graph,int source,int destination,int k){
        int minCost = Integer.MAX_VALUE;

        Queue<PathInfo> queue = new ArrayDeque<>();
        queue.add(new PathInfo(source,0,0));
        while (!queue.isEmpty()){
            PathInfo current = queue.poll();
            if(current.vertex == destination){
                minCost = Math.min(minCost,current.weight);

            }
            if(current.stops<=k){
                for (Edge edge : graph.getNeighboursWithWeight(current.vertex)) {
                  queue.add(new PathInfo(edge.getDestination(), current.weight+edge.getWeight(), current.stops+1));

                }
            }
        }
        return minCost == Integer.MAX_VALUE?-1:minCost;
    }


    @AllArgsConstructor
    static class PathInfo{
        int vertex;
        int weight;
        int stops;
    }

}
