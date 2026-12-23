package com.gyan.algorithm.graph.shortestpath;


import com.gyan.datastructure.graph.generic.AdjacencySetGraph;
import com.gyan.datastructure.graph.generic.Graph;

import java.awt.image.ImageProducer;
import java.util.*;

public class DirectedUnweightedGraph {
     //1. initialize and prepare the distance table
     public static Map<Character,DistanceInfo> buildDistanceTable(Graph graph,char source,char destination){
         Map<Character,DistanceInfo> distanceTable = new HashMap<>();
         Queue<Character> queue = new ArrayDeque<>();
         for (char eachVertex: graph.getVertices()){
             distanceTable.put(eachVertex,new DistanceInfo());
         }

         distanceTable.get(source).distance = 0;
         distanceTable.get(source).lastVertex = source;
         queue.add(source);

         while (!queue.isEmpty()){
             char currentVertex = queue.poll();
             for (char adjacentVertex: graph.getAdjacentVertices(currentVertex)){
                 int distance = distanceTable.get(adjacentVertex).distance;
                 if(distance == -1){
                     int updatedDistance = distanceTable.get(currentVertex).distance+1;
                     distanceTable.get(adjacentVertex).distance = updatedDistance;
                     distanceTable.get(adjacentVertex).lastVertex = currentVertex;
                     if(!graph.getAdjacentVertices(adjacentVertex).isEmpty()){
                         queue.add(adjacentVertex);
                     }
                 }
             }
         }
         return distanceTable;
     }

     // 2. implementation of shortest path for directed unweighted graph
      public static void shortestPath(Graph graph,char source,char destination){
         Stack<Character> path = new Stack<>();
         Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source,destination);
         path.push(destination);
         char previousVertex = distanceTable.get(destination).lastVertex;
         while (previousVertex != ' ' && previousVertex != source){
             path.push(previousVertex);
             previousVertex = distanceTable.get(previousVertex).lastVertex;
         }

         if(previousVertex == ' '){
             System.out.println("There is no path from "+source+" to "+destination);
         }else{
             System.out.print("Shortest path is "+source);
             while (!path.isEmpty()){
                 System.out.print("-->"+path.pop());
             }
             System.out.println("\n Shortest path for Unweighted Done!!!");
         }
      }

    public static void main(String[] args) {
         Graph graph = buildGraph();
         char source = 'A';
         char destination = 'D';
         Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source,destination);
         shortestPath(graph,source,destination);
     }

     public static Graph buildGraph(){
         Graph graph = new AdjacencySetGraph( Graph.GraphType.DIRECTED,5);
         graph.addEdge('A','B');
         graph.addEdge('A','C');
         graph.addEdge('B','D');
         graph.addEdge('C','E');
         graph.addEdge('E','B');
         graph.addEdge('E','D');
         return graph;
     }

     public static void printDistanceTable(Map<Character,DistanceInfo> distanceTable ){
         System.out.println("\tVertex\t\tDistance\t\tLastVertex");
         Iterator<Character> itr = distanceTable.keySet().iterator();
         while (itr.hasNext()){
             char vertex = itr.next();
             System.out.println("\t"+vertex+"\t\t\t"+distanceTable.get(vertex));
         }
     }

     static class DistanceInfo{
         char lastVertex;
         int distance;

         public DistanceInfo( int distance,char lastVertex) {
             this.lastVertex = lastVertex;
             this.distance = distance;
         }

         public DistanceInfo(int distance) {
             this(distance,' ');
         }
         public DistanceInfo() {
             this(-1,' ');
         }

         @Override
         public String toString() {
             return "\t"+distance +"\t\t\t\t"+ lastVertex ;
         }
     }
}
