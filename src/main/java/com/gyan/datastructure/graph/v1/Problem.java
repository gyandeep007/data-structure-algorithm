package com.gyan.datastructure.graph.v1;

import java.util.List;

public class Problem {
    //count number of connected components
    public static int solve1(Graph graph){
        List<Integer> vertices = graph.getAllVertex();
        boolean[] visited = new boolean[vertices.size()];
        int count=0;
        for (int vertex: graph.getAllVertex()
             ) {
            if(!visited[vertex]){
                Algorithm.solve3(graph,visited,vertex);
                count++;
            }
        }
        return count;
    }

    //detect cycle in undirected graph
    public static boolean solve2(Graph graph){
        List<Integer> vertices = graph.getAllVertex();
        boolean[] visited = new boolean[vertices.size()];
        for (int vertex:vertices
             ) {
            if(!visited[vertex])
                return dfs(graph,visited,vertex,-1);
        }
        return false;
    }

    public static boolean dfs(Graph graph,boolean[] visited,int source,int parent){

        visited[source] = true;
        for (int neighbour: graph.getNeighbours(source)
             ) {
            if(!visited[neighbour])
               return dfs(graph,visited,neighbour,source);
            else{
                if(neighbour != parent)
                    return true;
            }

        }
        return false;
    }

    //detect cycle in directed graph
    public static boolean solve3(Graph graph){
        List<Integer> vertices = graph.getAllVertex();
        boolean[] visited = new boolean[vertices.size()];
        boolean[] activeVertex = new boolean[vertices.size()];
        for (int vertex:vertices
        ) {
            if(!visited[vertex])
                return dfs3(graph,visited,vertex,activeVertex);
        }
        return false;
    }

    public static boolean dfs3(Graph graph,boolean[] visited,int source,boolean[] activeVertex){
        visited[source]=true;
        activeVertex[source] =true;
        for (int neighbour: graph.getNeighbours(source)
             ) {
            if(!visited[neighbour] && dfs3(graph,visited,neighbour,activeVertex))
                return true;
            else{
                if(activeVertex[neighbour])
                    return true;
            }

        }
        activeVertex[source]=false;
        return false;
    }
}
