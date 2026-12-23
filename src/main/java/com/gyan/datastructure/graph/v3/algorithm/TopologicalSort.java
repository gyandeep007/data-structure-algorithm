package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;

import java.util.*;

public class TopologicalSort {

    //topological sort using dfs
    // approach is after exploring all the neighbour push source to stack

    public static void solve1Util(Graph graph, int source, boolean[] visited, Stack<Integer> stack){
        visited[source] = true;
        for (Edge edge : graph.getNeighbours(source)) {
            if(!visited[edge.neighbour]){
                solve1Util(graph, edge.neighbour, visited,stack);
            }
        }
        stack.push(source);
    }
    public static List<Integer> solve1(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        List<Integer> topologicalOrder = new ArrayList<>();
        for (Integer vertex : graph.getVertices()) {
            if(!visited[vertex]){
                solve1Util(graph,vertex,visited,stack);
            }
        }
        while (!stack.isEmpty()){
            topologicalOrder.add(stack.pop());
        }
        return topologicalOrder;
    }

    //topological sort using bfs kahn's algorithm
    public static List<Integer> solve2(Graph graph){
        Queue<Integer> queue = new ArrayDeque<>();
        int[] inDegree = new int[graph.size()];
        List<Integer> topologicalOrder = new ArrayList<>();
        for (int i = 0; i <graph.size() ; i++) {
            for (Edge edge : graph.getNeighbours(i)) {
                inDegree[edge.neighbour]++;
            }
        }
        for (int i = 0; i <inDegree.length ; i++) {
            if(inDegree[i] == 0){
                queue.add(i);
            }
        }
        if(queue.isEmpty())
            return Collections.emptyList();

        while (!queue.isEmpty()){
            int current = queue.poll();
            topologicalOrder.add(current);
            for (Edge edge : graph.getNeighbours(current)) {
                inDegree[edge.neighbour]--;
                if(inDegree[edge.neighbour] == 0)
                    queue.add(edge.neighbour);
            }
        }
        if(topologicalOrder.size() != graph.size())
            return Collections.emptyList();
        return topologicalOrder;
    }

    //all possible topological order
    public static void solve3(Graph graph){
        int n =graph.size();
        boolean[] visited = new boolean[n];
        int[] inDegree = new int[n];
        Stack<Integer> path = new Stack<>();
        for (int i = 0; i <n ; i++) {
            for (Edge edge : graph.getNeighbours(i)) {
                inDegree[edge.neighbour]++;
            }
        }

        solve3Util(graph,inDegree,visited,path,n);

    }

    public static void solve3Util(Graph graph,int[] inDegree,boolean[] visited,Stack<Integer> stack,int n){
        for (int i=0;i<n;i++){
            if(!visited[i] && inDegree[i] == 0){

                for (Edge edge : graph.getNeighbours(i)) {
                    inDegree[edge.neighbour]--;
                }
                visited[i] = true;
                stack.push(i);
                solve3Util(graph,inDegree,visited,stack,n);
                for (Edge edge : graph.getNeighbours(i)) {
                    inDegree[edge.neighbour]++;
                }
                visited[i] = false;
                stack.pop();
            }
        }
        if(stack.size() == n){
            System.out.println(stack);
        }
    }


}
