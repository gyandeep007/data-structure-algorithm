package com.gyan.datastructure.graph.v1.algorithms;

import com.gyan.datastructure.graph.v1.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DFSTraversal {

    //preorder
    public static void dfs(Graph graph,int current,boolean[] visited){

        visited[current] = true;
        System.out.print(current+"-->");
        for (int neighbour:graph.getNeighbours(current)) {
            if(!visited[neighbour]) {
                dfs(graph, neighbour, visited);
            }
        }
    }

    //postorder
    public static void dfsV1(Graph graph,int current,boolean[] visited){
        visited[current] = true;
        for (int neighbour:graph.getNeighbours(current)) {
          if(!visited[neighbour]) {
              dfsV1(graph, neighbour, visited);
          }
        }
        System.out.print(current+"-->");
    }

    //given source and destination , find there is a path from source to destination
    public static boolean solve1(Graph graph,int source,int destination,boolean[] visited){
        if(source == destination)
            return true;
        visited[source] = true;
        for (int neighbour: graph.getNeighbours(source)) {
            if(!visited[neighbour] && solve1(graph,neighbour,destination,visited))
                return true;
        }
        return false;
    }

    //cycle detection in unweighted graph
    public static boolean solve2(Graph graph,int source,int parent,boolean[] visited){

        visited[source] = true;
        for (int neighbour: graph.getNeighbours(source)) {
            if(!visited[neighbour]) {
                if(solve2(graph,neighbour,source,visited))
                return true;
            }
            if(visited[neighbour] && neighbour != parent)
                return true;
        }
        return false;
    }

    public static boolean solve2Util(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int i = 0; i <n ; i++) {
            if(!visited[i] && solve2(graph,i,-1,visited))
                return true;
        }
        return false;
    }

    //cycle detection in directed graph
    public static boolean solve3Util(Graph graph){
        int n = graph.getVertices().size();

        boolean[] visited = new boolean[n];
        boolean[] stack = new boolean[n];
        for (int i = 0; i <n ; i++) {
            if(!visited[i]){
                if(solve3(graph,i,visited,stack)){
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean solve3(Graph graph, int src, boolean[] visited, boolean[] stack) {

        visited[src] = true;
        stack[src] =  true;
        for (int neighbour:graph.getNeighbours(src)
             ) {
            if(stack[neighbour]){
                return true;
            }else if(!visited[neighbour]){
                if(solve3(graph,neighbour,visited,stack))
                    return true;
            }
        }
        stack[src] = false;
        return false;
    }

    //topological sort
    public static List<Integer> solve4(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <n ; i++) {
            if(!visited[i]){
                solve4Util(graph,i,visited,stack);
            }
        }
        List<Integer> output = new ArrayList<>();
        while (!stack.isEmpty())
            output.add(stack.pop());
        return output;
    }

    private static void solve4Util(Graph graph, int source, boolean[] visited, Stack<Integer> stack) {

        visited[source] = true;
        for (int neighbour:graph.getNeighbours(source)) {
            if(!visited[neighbour])
                solve4Util(graph,neighbour,visited,stack);
        }
        stack.push(source);
    }
   //print all path for given source and destination
    public static void solve5(Graph graph,int source,int destination,boolean[] visited,String tempOutput,List<String> output){
        if(source == destination){
           tempOutput= tempOutput+destination;
            output.add(tempOutput);
            return;
        }
        visited[source] = true;
        tempOutput = tempOutput+source+"-->";
        for (int neighbour:graph.getNeighbours(source)) {
            if(!visited[neighbour]){
                solve5(graph,neighbour,destination,visited,tempOutput,output);
            }
        }
        visited[source] = false;
    }
}
