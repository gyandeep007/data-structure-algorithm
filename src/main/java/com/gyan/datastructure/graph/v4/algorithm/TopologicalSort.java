package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.Neighbour;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class TopologicalSort {

    public static void topologicalSortUtil(Graph graph, int source,
                                           boolean[] visited, Stack<Integer> stack){
        visited[source] = true;
        for (Neighbour neighbour:graph.getNeighbours(source)){
            if(!visited[neighbour.destination]){
                topologicalSortUtil(graph,neighbour.destination,visited,stack);
            }
        }
        stack.push(source);
    }

    public static List<List<Integer>> topologicalSort(Graph graph){
        Stack<Integer> stack = new Stack<>();
        int n = graph.size();
        boolean[] visited = new boolean[n];
        List<List<Integer>> output = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            int count=0;
            for (int j = i; count <n ; j=(j+1)%n,count++) {
                if(!visited[j])
                    topologicalSortUtil(graph,j,visited,stack);
            }
            List<Integer> temp = new ArrayList<>();
            while (!stack.isEmpty())
                temp.add(stack.pop());
            output.add(temp);
            Arrays.fill(visited,false);
        }
        return output;
    }

    public static List<Integer> topologicalOrder(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        List<Integer> topologicalOrder = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <n ; i++) {
            if(!visited[i]) {
                topologicalSortUtil(graph, i, visited, stack);
            }
        }
        while (!stack.isEmpty()){
            topologicalOrder.add(stack.pop());
        }
        return topologicalOrder;
    }

    public static void printAllTopologicalPath(Graph graph){
        int[] indegree = new int[graph.size()];
        for (Neighbour neighbour: graph.getEdges()){
            indegree[neighbour.destination]++;
        }
        boolean[] visited = new boolean[graph.size()];
        Stack<Integer> stack = new Stack<>();
        printAllTopologicalPathUtil(graph,indegree,visited,stack);
    }

    private static void printAllTopologicalPathUtil(Graph graph, int[] indegree, boolean[] visited, Stack<Integer> stack) {

        for (int i=0;i<graph.size();i++){
            if(indegree[i] == 0 && !visited[i]){
                for (Neighbour neighbour:graph.getNeighbours(i)){
                    indegree[neighbour.destination]--;
                }

                visited[i]=true;
                stack.push(i);
                printAllTopologicalPathUtil(graph,indegree,visited,stack);
                for (Neighbour neighbour:graph.getNeighbours(i)){
                    indegree[neighbour.destination]++;
                }
                visited[i]=false;
                stack.pop();
            }
        }
        if(stack.size()== graph.size()){
            System.out.println(stack);
        }

    }
}
