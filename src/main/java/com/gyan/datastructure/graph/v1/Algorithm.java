package com.gyan.datastructure.graph.v1;

import java.util.*;

import static com.gyan.datastructure.graph.v1.GraphUtil.*;
public class Algorithm {

    // dfs preorder
    public static void solve1(Graph graph,boolean[] visited,int currentVertex){
        if(visited[currentVertex]){
            return;
        }

        visited[currentVertex] = true;
        System.out.println(convertToChar(currentVertex));
        for (int neighbour:graph.getNeighbours(currentVertex)) {
            solve1(graph,visited,neighbour);
        }
    }
    public static void solve1(Graph graph,boolean[] visited,char currentVertex){
      solve1(graph,visited,convertToInt(currentVertex));
    }

    // dfs postorder
    public static void solve2(Graph graph,boolean[] visited,int currentVertex){
        if(visited[currentVertex]){
            return;
        }

        visited[currentVertex] = true;

        for (int neighbour:graph.getNeighbours(currentVertex)) {
            solve2(graph,visited,neighbour);
        }
        System.out.println(convertToChar(currentVertex));
    }
    public static void solve2(Graph graph,boolean[] visited,char currentVertex){
        solve2(graph,visited,convertToInt(currentVertex));
    }

    //bfs
    public static void solve3(Graph graph,boolean[] visited,int currentVertex){
        Queue<Integer> queue = new ArrayDeque<>();
        visited[currentVertex] = true;
        queue.add(currentVertex);
        while (!queue.isEmpty()){
            int current = queue.poll();
            System.out.println(convertToChar(current));
            for (int neighbour:graph.getNeighbours(current)) {
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
            }
        }
    }

    public static void solve3(Graph graph,boolean[] visited,char currentVertex){
        solve3(graph,visited,convertToInt(currentVertex));
    }

    // bfs for disconnected graph
    public static void solve5(Graph graph){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int vertex: graph.getAllVertex()
             ) {
            if(!visited[vertex]){
                solve3(graph,visited,vertex);
            }
        }
    }

    //topological sort
    public static List<Integer> solve4(Graph graph){
        List<Integer> list = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        Map<Integer,Integer> inDegreeMap = new HashMap<>();
        for (int vertex: graph.getAllVertex()) {
            int inDegree = getInDegree(graph,vertex);
            inDegreeMap.put(vertex,inDegree);
            if(inDegree == 0)
                queue.add(vertex);
        }

        while (!queue.isEmpty()){
            int current = queue.poll();
            list.add(current);
            for (int neighbour: graph.getNeighbours(current)) {


                int updatedIndegree = inDegreeMap.get(neighbour);
                updatedIndegree = updatedIndegree - 1;
                if (updatedIndegree == 0) {
                    queue.add(neighbour);
                }
                inDegreeMap.put(neighbour,updatedIndegree);
            }
        }
        return list;
    }

    private static int getInDegree(Graph graph,int current){
        int count = 0;
        for (int vertex: graph.getAllVertex()) {
            if(graph.getNeighbours(vertex).contains(current))
                count++;
        }
        return count;
    }

    //topological sort using stack
    public static void solve6(Graph graph){
        Stack<Integer> stack = new Stack<>();
        List<Integer> vertices = graph.getAllVertex();
        boolean[] visited = new boolean[vertices.size()];
        for (int vertex:vertices
             ) {
            if(!visited[vertex]){
                dfs(graph,visited,vertex,stack);
            }
        }
        while (!stack.isEmpty())
            System.out.println(stack.pop());
    }

    public static void dfs(Graph graph,boolean[] visited,int source,Stack<Integer> stack){
        visited[source] = true;
        for (int neighbour:graph.getNeighbours(source)
             ) {
            if(!visited[neighbour]){
                dfs(graph,visited,neighbour,stack);
            }
        }
        stack.push(source);
    }

}
