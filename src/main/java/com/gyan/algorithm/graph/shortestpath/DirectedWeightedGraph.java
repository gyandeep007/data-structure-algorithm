package com.gyan.algorithm.graph.shortestpath;

import com.gyan.datastructure.graph.generic.AdjacencySetWeightedGraph;
import com.gyan.datastructure.graph.generic.Graph;
import com.gyan.datastructure.graph.generic.WeightedGraph;

import java.util.*;

public class DirectedWeightedGraph {

    // finding shortest path in directed weighted graph- Dijkstra's Algorithm
    public static Map<Character, DistanceInfo> buildDistanceTable(WeightedGraph graph, char source) {
        PriorityQueue<VertexInfo> queue = new PriorityQueue<>(Comparator.comparingInt(v -> v.distance));
        Map<Character, DistanceInfo> distanceTable = new HashMap<>();
        Map<Character,VertexInfo> vertexInfoMap = new HashMap<>();
        for (char eachVertex : graph.getVertices()) {
            distanceTable.put(eachVertex, new DistanceInfo());
        }

        distanceTable.get(source).distance = 0;
        distanceTable.get(source).lastVertex = source;
        VertexInfo sourceVertex = new VertexInfo(source, 0);
        queue.add(sourceVertex);
        vertexInfoMap.put(source,sourceVertex);
        while (!queue.isEmpty()) {
            VertexInfo current = queue.remove();
            for (char adjacentVertex : graph.getAdjacentVertices(current.vertex)) {
                int newDistance = distanceTable.get(current.vertex).distance + graph.getEdgeWeight(current.vertex, adjacentVertex);
                if (newDistance < distanceTable.get(adjacentVertex).distance) {
                    distanceTable.get(adjacentVertex).distance = newDistance;
                    distanceTable.get(adjacentVertex).lastVertex = current.vertex;

                    VertexInfo vertexInfo = vertexInfoMap.get(adjacentVertex);
                    if(vertexInfo != null){
                        queue.remove(vertexInfo);
                    }
                    vertexInfo = new VertexInfo(adjacentVertex,newDistance);
                    queue.add(vertexInfo);
                    vertexInfoMap.put(adjacentVertex,vertexInfo);
                }
            }
        }

        return distanceTable;
    }

    public static void shortestPathWeightedGraph(WeightedGraph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source);
        Stack<Character> stack = new Stack<>();
        stack.push(destination);
        char previousVertex = distanceTable.get(destination).lastVertex;
        while (previousVertex != ' ' && source != previousVertex){
            stack.push(previousVertex);
            previousVertex = distanceTable.get(previousVertex).lastVertex;
        }

        if(previousVertex == ' '){
            System.out.println("There is no path from "+source+" to "+destination);
        }else{
            System.out.print("Shortest path is "+source);
            while (!stack.isEmpty()){
                System.out.print("-->"+stack.pop());
            }
            System.out.println("\n shortest path for weighted graph Done!");
        }
    }

    public static void main(String[] args) {
        WeightedGraph graph = new AdjacencySetWeightedGraph(5);
        graph.addEdge('A', 'B', 16);
        graph.addEdge('A', 'C', 3);
        graph.addEdge('B', 'D', 2);
        graph.addEdge('C', 'E', 6);
        graph.addEdge('E', 'B', 5);
        graph.addEdge('E', 'D', 9);

        shortestPathWeightedGraph(graph,'A','D');

    }

    public static void printDistanceTable(Map<Character, DistanceInfo> distanceTable) {
        System.out.println("\tVertex\t\tDistance\t\tLastVertex");
        Iterator<Character> itr = distanceTable.keySet().iterator();
        while (itr.hasNext()) {
            char vertex = itr.next();
            System.out.println("\t" + vertex + "\t\t\t" + distanceTable.get(vertex));
        }
    }

    static class VertexInfo implements Comparable {

        char vertex;
        int distance;

        public VertexInfo(char vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public String toString() {
            return "VertexInfo{" +
                    "vertex=" + vertex +
                    ", distance=" + distance +
                    '}';
        }

        @Override
        public int compareTo(Object o) {
            if (!(o instanceof VertexInfo))
                throw new ClassCastException("Unable to cast " + o.getClass() + " " + this
                        .getClass());
            VertexInfo other = (VertexInfo) o;
            return this.distance > other.distance ? 1 : -1;
        }
    }

    static class DistanceInfo {
        int distance;
        char lastVertex;

        public DistanceInfo(int distance, char lastVertex) {
            this.distance = distance;
            this.lastVertex = lastVertex;
        }

        public DistanceInfo() {
            this(Integer.MAX_VALUE, ' ');
        }

        @Override
        public String toString() {
            return "\t" + distance + "\t\t\t\t" + lastVertex;
        }
    }
}
