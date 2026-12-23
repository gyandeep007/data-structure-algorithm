package com.gyan.datastructure.graph.v1.weighted;

import java.util.*;

public class Algorithm {
    //find shortest path from source to destination in directed weighted graph
    // Dijktra's algorithm
    public static Map<Character,DistanceInfo> buildDistanceTable(Graph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = new HashMap<>();
        for (char i: graph.getVertices()) {
            distanceTable.put(i,new DistanceInfo());
        }
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        distanceTable.get(source).distance = 0;
        distanceTable.get(source).lastVertex=source;
        PriorityQueue<EdgeInfo> pq = new PriorityQueue<>((e1,e2)->e1.distance-e2.distance);
        EdgeInfo sourceEdgeInfo = new EdgeInfo(source,0);

        pq.add(sourceEdgeInfo);
        while (!pq.isEmpty()){
            EdgeInfo current = pq.poll();
            visited[current.vertex]=true;
            for (char neighbour: graph.getNeighbours(current.vertex)) {
                if(!visited[neighbour]) {
                    int newDistance = distanceTable.get(current.vertex).distance + graph.getEdgeWeight(current.vertex, neighbour);
                    if (newDistance < distanceTable.get(neighbour).distance) {
                        DistanceInfo neighbourDistanceInfo = distanceTable.get(neighbour);
                        neighbourDistanceInfo.distance = newDistance;
                        neighbourDistanceInfo.lastVertex = current.vertex;
                        distanceTable.put(neighbour, neighbourDistanceInfo);
                        pq.add(new EdgeInfo(neighbour, newDistance));
                    }
                }
            }
        }
        return distanceTable;
    }

    public static void solve1(Graph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source,destination);
        Stack<Character> stack = new Stack<>();
        stack.push(destination);
        char current = distanceTable.get(destination).lastVertex;
        while (current != ' ' && current != source){
            stack.push(current);
            current = distanceTable.get(current).lastVertex;
        }
        System.out.print(source+"-->");
        while (!stack.isEmpty()){
            System.out.print(stack.pop()+"-->");
        }
    }

    //find shortest path in directed graph having negative edge weight
    // Bellmon ford algorithm

    public static Map<Character,DistanceInfo> buildDistanceTableV1(Graph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = new HashMap<>();
        for (char vertex: graph.getVertices()
             ) {
            distanceTable.put(vertex,new DistanceInfo());
        }
        distanceTable.get(source).distance = 0;
        distanceTable.get(source).lastVertex=source;
        Queue<Character> queue = new ArrayDeque<>();
        for (int i = 0; i <graph.getVertices().size()-1 ; i++) {

            for (char vertex:graph.getVertices()
                 ) {
                queue.add(vertex);
            }

            Set<String> visitedEdges = new HashSet<>();
            while (!queue.isEmpty()){
                char current = queue.poll();
                for (char neighbour: graph.getNeighbours(current)
                     ) {
                  String edge = current+"-->"+neighbour;
                  if(visitedEdges.contains(edge)){
                      continue;
                  }
                  visitedEdges.add(edge);
                  int newDistance = distanceTable.get(current).distance+graph.getEdgeWeight(current,neighbour);
                  if(newDistance < distanceTable.get(neighbour).distance){
                      distanceTable.get(neighbour).distance = newDistance;
                      distanceTable.get(neighbour).lastVertex = current;
                  }
                }
            }
        }
        for (char vertex:graph.getVertices()
        ) {
            queue.add(vertex);
        }
        while (!queue.isEmpty()){
            char current = queue.poll();
            for (char neighbour: graph.getNeighbours(current)
                 ) {
                int newDistance = distanceTable.get(current).distance+graph.getEdgeWeight(current,neighbour);
                if(newDistance != distanceTable.get(neighbour).distance)
                    throw new IllegalArgumentException("graph has negative cycle");
            }
        }
      return distanceTable;
    }
    public static void solve2(Graph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = buildDistanceTableV1(graph,source,destination);
        Stack<Character> stack = new Stack<>();
        stack.push(destination);
        char current = distanceTable.get(destination).lastVertex;
        while (current != ' ' && current != source){
            stack.push(current);
            current = distanceTable.get(current).lastVertex;
        }
        System.out.print(source+"-->");
        while (!stack.isEmpty()){
            System.out.print(stack.pop()+"-->");
        }
    }
}
