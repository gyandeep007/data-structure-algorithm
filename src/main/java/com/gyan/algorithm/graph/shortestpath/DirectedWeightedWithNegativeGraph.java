package com.gyan.algorithm.graph.shortestpath;

import com.gyan.datastructure.graph.generic.AdjacencySetWeightedGraph;
import com.gyan.datastructure.graph.generic.WeightedGraph;

import java.util.*;

public class DirectedWeightedWithNegativeGraph {

    //finding shortest path in negative weighted graph also known as Bellman Ford Algorithm

    public static Map<Character,DistanceInfo> buildDistanceTable(WeightedGraph graph,char source){
        Queue<Character> queue = new ArrayDeque<>();
        Map<Character,DistanceInfo> distanceTable = new HashMap<>();
        for(char eachVertex: graph.getVertices()){
            distanceTable.put(eachVertex,new DistanceInfo(10000,' '));
        }

        distanceTable.get(source).distance=0;
        distanceTable.get(source).lastVertex = source;

        for (int numIterations = 0; numIterations < graph.getNumOfVertices()-1 ; numIterations++) {

            for (char vertex: graph.getVertices()){
                queue.add(vertex);
            }
           Set<String> visitedEdges = new HashSet<>();
            while (!queue.isEmpty()){
                char currentVertex = queue.poll();
                for (char adjacentVertex: graph.getAdjacentVertices(currentVertex)){
                    String neighbour = String.valueOf(currentVertex)+String.valueOf(adjacentVertex);
                    if(visitedEdges.contains(neighbour)){
                        continue;
                    }
                    visitedEdges.add(neighbour);
                    int newDistance = distanceTable.get(currentVertex).distance+ graph.getEdgeWeight(currentVertex,adjacentVertex);
                    if(newDistance < distanceTable.get(adjacentVertex).distance){
                        distanceTable.get(adjacentVertex).distance = newDistance;
                        distanceTable.get(adjacentVertex).lastVertex = currentVertex;
                    }
                }
            }
        }
        for (char vertex: graph.getVertices()){
            queue.add(vertex);
        }
        while (!queue.isEmpty()){
            char currentVertex = queue.poll();
            for (char neighbour: graph.getVertices()){
                int distance = distanceTable.get(currentVertex).distance + graph.getEdgeWeight(currentVertex,neighbour);
                if(distanceTable.get(neighbour).distance > distance){
                    throw new IllegalArgumentException("The Graph has a negative cycle");
                }
            }
        }



        return distanceTable;
    }
    public static void shortestPathWeightedNegativeGraph(WeightedGraph graph,char source,char destination){
        Stack<Character> stack = new Stack<>();
        Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source);
        printDistanceTable(distanceTable);
        stack.push(destination);
        char previousVertex = distanceTable.get(destination).lastVertex;
        while (previousVertex != ' ' && previousVertex != source){
            stack.push(previousVertex);
            previousVertex = distanceTable.get(previousVertex).lastVertex;
        }
        if(previousVertex == ' '){
            System.out.println("There is no path from vertex-"+source+" to "+destination);
        }else{
            System.out.print("The shortest path is "+source);
            while (!stack.isEmpty()){
                System.out.print("-->"+stack.pop());
            }
            System.out.println("\n shortest path for negative weighted done!!!!!");
        }


    }
    public static void main(String[] args) {
        WeightedGraph graph = new AdjacencySetWeightedGraph(5);
        graph.addEdge('A', 'B', 2);
        graph.addEdge('A', 'C', 1);
        graph.addEdge('B', 'D', 3);
        graph.addEdge('B', 'E', -2);
        graph.addEdge('C', 'B', -5);
        graph.addEdge('C', 'E', 2);
        graph.addEdge('E', 'D', 1);
        char source = 'A';
        char destination = 'D';
         shortestPathWeightedNegativeGraph(graph,source,destination);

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
            if (!(o instanceof DirectedWeightedGraph.VertexInfo))
                throw new ClassCastException("Unable to cast " + o.getClass() + " " + this
                        .getClass());
            DirectedWeightedGraph.VertexInfo other = (DirectedWeightedGraph.VertexInfo) o;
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
