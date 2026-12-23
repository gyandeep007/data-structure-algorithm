package com.gyan.datastructure.graph.v1.algorithms;



import com.gyan.datastructure.graph.v1.Edge;

import com.gyan.datastructure.graph.v1.Graph;


import java.util.*;

public class BFSTraversal {

    public static void bfs(Graph graph,int source,boolean[] visited){
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        visited[source] = true;

        while (!queue.isEmpty()){
            int current = queue.poll();
            System.out.print(current+"-->");
            for (int neighbour:graph.getNeighbours(current)) {
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
            }
        }
    }

    //check given graph is bipartite or not
    public static boolean solve1(Graph graph){
        int n = graph.getVertices().size();
        char[] color = new char[n];
        for (int i = 0; i <n ; i++) {
            if(color[i] == '\u0000' && !solve1Util(graph,i,color)){
                return false;
            }
        }
        return true;
    }

    private static boolean solve1Util(Graph graph, int source, char[] color) {

        Queue<Integer> queue = new ArrayDeque<>();
        color[source] = 'Y';
        queue.add(source);
        while (!queue.isEmpty()){
            int current = queue.poll();
            char neighbourColor = color[source] == 'Y'?'R':'Y';
            for (int neighbour:graph.getNeighbours(current)) {
                if(color[neighbour] == '\u0000'){
                    color[neighbour] = neighbourColor;
                    queue.add(neighbour);
                }else if(color[neighbour] != '\u0000' && color[neighbour] == color[source])
                    return false;

            }
        }
        return true;
    }

    //topological sort (Kahn's algorithm)
    public static List<Integer> solve2(Graph graph){
        Queue<Integer> queue = new ArrayDeque<>();
        int n = graph.getVertices().size();
        int[] indegree = new int[n];
        for (Edge neighbour:graph.getAllEdges()) {
            indegree[neighbour.getDestination()]++;
        }
        for (int i = 0; i <indegree.length ; i++) {
            if(indegree[i] == 0)
                queue.add(i);
        }
        List<Integer> output = new ArrayList<>();
        while (!queue.isEmpty()){
            int current = queue.poll();
            output.add(current);
            for (int neighbour:graph.getNeighbours(current)) {
                int neighbourIndegree = indegree[neighbour];
                neighbourIndegree=neighbourIndegree-1;
                indegree[neighbour] = neighbourIndegree;
                if(neighbourIndegree == 0)
                    queue.add(neighbour);
            }
        }
        return output;

    }

    //find shortest path from given source to all vertices in directed weighted graph
    //Dijkstra's algorithm
    public static Map<Integer, DistanceInfo> buildDistanceTable(com.gyan.datastructure.graph.v1.weighted.Graph graph,int source){
        Map<Integer,DistanceInfo> distanceTable = new HashMap<>();
        for (int vertex: graph.getAllVertex()) {
            distanceTable.put(vertex,new DistanceInfo());
        }
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        distanceTable.get(source).distance=0;
        distanceTable.get(source).lastVertex=source;
        PriorityQueue<EdgeInfo> queue = new PriorityQueue<>((o1, o2) -> o1.distance-o2.distance);
        queue.add(new EdgeInfo(0,source));
        while (!queue.isEmpty()){
            EdgeInfo current = queue.poll();
            visited[current.neighbour] = true;
            for (int neighbour: graph.getNeighbours(current.neighbour)) {
                if (!visited[neighbour]) {
                    int newDistance = distanceTable.get(current.neighbour).distance + graph.getEdgeWeight(current.neighbour, neighbour);
                    if (newDistance < distanceTable.get(neighbour).distance) {
                        distanceTable.get(neighbour).distance = newDistance;
                        distanceTable.get(neighbour).lastVertex = current.neighbour;
                        queue.add(new EdgeInfo(graph.getEdgeWeight(current.neighbour, neighbour), neighbour));
                    }
                }
            }
        }
        return distanceTable;
    }




    static class DistanceInfo {
        public int distance;
        public int lastVertex;

        public DistanceInfo(){
            distance = Integer.MAX_VALUE;
            lastVertex = -1;
        }

        @Override
        public String toString() {
            return "DistanceInfo{" +
                    "distance=" + distance +
                    ", lastVertex=" + lastVertex +
                    '}';
        }
    }
    static class EdgeInfo {
        public int distance;
        public int neighbour;

        public EdgeInfo(int distance,int neighbour){
            this.distance = distance;
            this.neighbour = neighbour;
        }
    }
}
