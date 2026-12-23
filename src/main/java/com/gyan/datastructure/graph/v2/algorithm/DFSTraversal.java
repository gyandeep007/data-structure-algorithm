package com.gyan.datastructure.graph.v2.algorithm;


import com.gyan.datastructure.graph.v2.unweighted.Graph;
import com.gyan.datastructure.graph.v2.weighted.impl.AdjacencyEdgeList;
import com.gyan.util.Utility;

import java.util.List;
import java.util.Stack;

public class DFSTraversal {

    private static int counter=-1;
    public static void preorderUtil(Graph graph, int source, boolean[] visited) {
        visited[source] = true;
        System.out.print(source + "-->");
        for (int neighbour : graph.getNeighbours(source)) {
            if (!visited[neighbour]) {
                preorderUtil(graph, neighbour, visited);
            }
        }
    }

    public static void preorder(Graph graph) {
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if (!visited[vertex]) {
                preorderUtil(graph, vertex, visited);
            }
        }
    }

    public static void postorderUtil(Graph graph, int source, boolean[] visited) {
        visited[source] = true;
        for (int neighbour : graph.getNeighbours(source)) {
            if (!visited[neighbour]) {
                postorderUtil(graph, neighbour, visited);
            }
        }
        System.out.print(source + "-->");

    }

    public static void postorder(Graph graph) {
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if (!visited[vertex]) {
                postorderUtil(graph, vertex, visited);
            }
        }
    }



    //for a given source and destination, determine there is a path from source to destination
    public static boolean solve1(Graph graph, int source, int destination, boolean[] visited) {
        if (source == destination) {
            return true;
        }

        visited[source] = true;

        for (int neighbour : graph.getNeighbours(source)) {
            if (!visited[neighbour] && solve1(graph, neighbour, destination, visited))
                return true;
        }
        return false;
    }

    //cycle detection in undirected graph
    public static boolean solve2(Graph graph, int source, int parent, boolean[] visited) {
        visited[source] = true;

        for (int neighbour : graph.getNeighbours(source)) {

            if(visited[neighbour] && neighbour != parent)
                return true;
            if(!visited[neighbour] && solve2(graph,neighbour,source,visited)){
                return true;
            }

        }
        return false;
    }
    public static boolean solve2Util(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if(!visited[vertex] && solve2(graph,vertex,-1,visited))
                return true;
        }
        return false;
    }

    //determine given graph bipartite or not
    public static boolean  solve3(Graph graph,int source,int sourceColor,int[] colors){
        colors[source] = sourceColor;
        for (int neighbour : graph.getNeighbours(source)) {
            //colors[neighbour] != 0 means neighbour is visited
            if(colors[neighbour] != 0 && sourceColor == colors[neighbour]){
                return false;
            }
            int neighbourColor = sourceColor == 1?2:1;
            if(colors[neighbour] == 0 && !solve3(graph,neighbour,neighbourColor,colors)){
                return false;
            }

        }
        return true;
    }

    //cycle detection in directed graph
    public static boolean solve4(Graph graph,int source,boolean[] visited,boolean[] stack){
        visited[source] = true;
        stack[source] = true;
        for (int neighbour : graph.getNeighbours(source)) {
            if(stack[neighbour])
                return true;
            if(!visited[neighbour] && solve4(graph,neighbour,visited,stack)){
                return true;
            }
        }
        stack[source] = false;
        return false;
    }

    public static boolean solve4Util(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        boolean[] stack = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if(!visited[vertex] && solve4(graph,vertex,visited,stack))
                return true;
        }
        return false;
    }

    //topological sort using dfs
    public static void solve5Util(Graph graph, int source, boolean[] visited, Stack<Integer> stack){
        visited[source] = true;
        for (int neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour]){
                solve5Util(graph,neighbour,visited,stack);
            }
        }
        stack.push(source);
    }

    public static void solve5(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        for (int vertex : graph.getVertices()) {
            if(!visited[vertex]){
                solve5Util(graph,vertex,visited,stack);
            }
        }
        if(stack.size() != n){
            System.out.println("graph contains cycle");
        }
        while (!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }

    //all path from source to destination
    public static void solve6(Graph graph, int source, int destination, String path, List<String> output){
        if(source == destination){
            path=path+destination;
            output.add(path);
            return;
        }
        path=path+source+"--> ";
        for (int neighbour : graph.getNeighbours(source)) {
            solve6(graph,neighbour,destination,path,output);
        }
    }

    public static void solve7Util(AdjacencyEdgeList graph,int source,int[] arrival,int[] departure,boolean[] visited){
        visited[source] = true;
        arrival[source]=++counter;
        for (int neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour]){
                solve7Util(graph,neighbour,arrival,departure,visited);
            }
        }
        departure[source]=++counter;
    }

    public static void solve7(AdjacencyEdgeList graph){
        int n = graph.getVertices().size();
        int[] arrival = new int[n];
        int[] departure = new int[n];
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if(!visited[vertex]){
                solve7Util(graph,vertex,arrival,departure,visited);
            }
        }
        System.out.println("arrival time");
        Utility.printArray(arrival);
        System.out.println("departure time");
        Utility.printArray(departure);
    }


}
