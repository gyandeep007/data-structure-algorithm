package com.gyan.algorithm.graph.mst;

import com.gyan.algorithm.graph.shortestpath.DirectedWeightedGraph;
import com.gyan.datastructure.graph.generic.AdjacencySetWeightedGraph;
import com.gyan.datastructure.graph.generic.WeightedGraph;

import java.util.*;

public class PrimsAlgorithm {
    //prims algorithm is applicable for Undirected weighted graph
    // we can choose any vertex as source vertex in the graph
      public static Map<Character,DistanceInfo> prims(WeightedGraph graph,char source){
          Map<Character,DistanceInfo> distanceTable = new HashMap<>();
          Map<Character,VertexInfo> vertexInfoMap = new HashMap<>();
          PriorityQueue<VertexInfo> queue = new PriorityQueue<>();
          for (char vertex: graph.getVertices()){
              distanceTable.put(vertex,new DistanceInfo());
          }

          distanceTable.get(source).distance=0;
          distanceTable.get(source).lastVertex = source;
          VertexInfo sourceVertexInfo = new VertexInfo(source,0);
          printDistanceTable(distanceTable);
          queue.add(sourceVertexInfo);
          vertexInfoMap.put(source,sourceVertexInfo);
          Set<String> spanningTree = new HashSet<>();
          Set<Character> visitedVertices = new HashSet<>();
          while (!queue.isEmpty()){
              VertexInfo vertexInfo = queue.poll();
              char currentVertex = vertexInfo.vertexNumber;
              if(visitedVertices.contains(currentVertex)){
                  continue;
              }
              visitedVertices.add(currentVertex);
              if(currentVertex != source){
                  String edge = String.valueOf(currentVertex)+"-->"+String.valueOf(distanceTable.get(currentVertex).lastVertex);
                  if(!spanningTree.contains(edge)){
                      spanningTree.add(edge);
                  }
              }
              for (char neighbour: graph.getAdjacentVertices(currentVertex)){
                  int newDistance=graph.getEdgeWeight(currentVertex,neighbour);
                  if(distanceTable.get(neighbour).distance > newDistance){
                      distanceTable.get(neighbour).distance = newDistance;
                      distanceTable.get(neighbour).lastVertex = currentVertex;

                      VertexInfo neighbourVertexInfo = vertexInfoMap.get(neighbour);
                      if(neighbourVertexInfo != null){
                          queue.remove(neighbourVertexInfo);
                      }

                      neighbourVertexInfo = new VertexInfo(neighbour,newDistance);
                      queue.add(neighbourVertexInfo);
                      vertexInfoMap.put(neighbour,neighbourVertexInfo);
                  }
              }
              printDistanceTable(distanceTable);
          }
          System.out.println(" Edges included in minimum spanning trees are");
          int totalCost = 0;
          for (String edge:spanningTree){
              int edgeWeight = graph.getEdgeWeight(edge.charAt(0),edge.charAt(edge.length()-1));
              totalCost+=edgeWeight;
              System.out.println(edge+" having edge weight "+edgeWeight);
          }
          System.out.println("Total Cost :"+totalCost);
       //   printDistanceTable(distanceTable);
          return distanceTable;
      }

    public static void main(String[] args) {
        WeightedGraph graph = new AdjacencySetWeightedGraph(6, WeightedGraph.GraphType.UNDIRECTED);
        graph.addEdge('A','E',5);
        graph.addEdge('A','C',15);
        graph.addEdge('A','B',3);
        graph.addEdge('E','D',11);
        graph.addEdge('E','F',4);
        graph.addEdge('E','B',5);
        graph.addEdge('B','F',8);
        graph.addEdge('B','C',2);
        graph.addEdge('C','F',9);
        graph.addEdge('F','D',4);
        prims(graph,'F');
    }
    public static void printDistanceTable(Map<Character, DistanceInfo> distanceTable) {
        System.out.println("\tVertex\t\tDistance\t\tLastVertex");
        Iterator<Character> itr = distanceTable.keySet().iterator();
        while (itr.hasNext()) {
            char vertex = itr.next();
            System.out.println("\t" + vertex + "\t\t\t" + distanceTable.get(vertex));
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

    static class VertexInfo implements Comparable{
          char vertexNumber;
          int distance;

        public VertexInfo(char vertexNumber, int distance) {
            this.vertexNumber = vertexNumber;
            this.distance = distance;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            VertexInfo that = (VertexInfo) o;
            return distance == that.distance;
        }

        @Override
        public int hashCode() {
            return Objects.hash(distance);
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
}
