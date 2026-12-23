package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.disjointset.DisjointSet;
import com.gyan.datastructure.disjointset.DisjointSetByRank;
import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;
import lombok.AllArgsConstructor;

import java.util.ArrayDeque;
import java.util.Queue;

public class CycleDetection {
    //cycle detection in undirected graph

    //1. using dfs
    public static boolean solve1Util(Graph graph,int source,int parent,boolean[] visited){
        visited[source] = true;
        for (Edge edge : graph.getNeighbours(source)) {
            if(visited[edge.neighbour] && edge.neighbour != parent)
                return true;
            if(!visited[edge.neighbour] && solve1Util(graph, edge.neighbour, source,visited))
                return true;
        }
        return false;
    }

    public static boolean solve1(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (Integer vertex : graph.getVertices()) {
            if(!visited[vertex] && solve1Util(graph,vertex,-1,visited))
                return true;
        }
        return false;
    }

    //2. using bfs
    public static boolean solve2(Graph graph,int source,boolean[] visited){
        Queue<Node> queue = new ArrayDeque<>();
        visited[source] = true;
        queue.add(Node.of(source,-1));
        while (!queue.isEmpty()){
            Node current = queue.poll();
            for (Edge edge : graph.getNeighbours(current.vertex)) {
                if(visited[edge.neighbour] && edge.neighbour != current.parent){
                    return true;
                }
                if(!visited[edge.neighbour]){
                    visited[edge.neighbour] = true;
                    queue.add(Node.of(edge.neighbour, current.vertex));
                }
            }
        }
        return false;
    }
    //3. using union find
    public static boolean solve3(Graph graph){
        DisjointSet ds = new DisjointSetByRank(graph.size());
        for (Edge edge : graph.getEdges()) {
            if(!ds.union(edge.vertex,edge.neighbour)){
                return true;
            }
        }
        return false;
    }

    @AllArgsConstructor
    static class Node{
        int vertex;
        int parent;

       public static Node of(int vertex,int parent){
            return new Node(vertex,parent);
        }
    }

    //cycle detection in directed graph
    //1. approach keep track of active nodes in path
    public static boolean solve4Util(Graph graph,int source,boolean[] visited,boolean[] stack){
        visited[source]= true;
        stack[source] = true;
        for (Edge edge : graph.getNeighbours(source)) {
            if(visited[edge.neighbour] && stack[edge.neighbour])
                return true;
            if(!visited[edge.neighbour] && solve4Util(graph,edge.neighbour,visited,stack))
                return true;
        }
        stack[source] = false;
        return false;

    }
    public static boolean solve4(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        boolean[] stack = new boolean[n];
        for (Integer vertex : graph.getVertices()) {
            if(!visited[vertex] && solve4Util(graph,vertex,visited,stack))
                return true;
        }
        return false;
     }

     //print cycle in undirected graph
    public static String printCycle(Graph graph,int source,int parent,int[] parentArray,boolean[] visited){
        visited[source] = true;
        parentArray[source] = parent;

        for (Edge edge : graph.getNeighbours(source)) {
            if(visited[edge.neighbour] && edge.neighbour != parent){
               StringBuilder sb = new StringBuilder();
               sb.append(edge.neighbour);
               while (parentArray[source] != edge.neighbour){
                   sb.append(source);
                   source = parentArray[source];
               }
               return sb.toString();
            }
            if(!visited[edge.neighbour]){
                return printCycle(graph, edge.neighbour,source,parentArray,visited);
            }
        }
        return null;
    }

}
