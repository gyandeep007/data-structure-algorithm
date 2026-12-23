package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.AdjacencyList;
import com.gyan.datastructure.graph.v4.impl.Neighbour;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class StronglyConnectedComponent {

    public static List<List<Integer>> kosaraju(Graph graph){
        int n= graph.size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <n ; i++) {
            if(!visited[i]){
                dfs(graph,i,visited,stack);
            }
        }

        Graph graph1 = transpose(graph);
        Arrays.fill(visited,false);
        List<List<Integer>> output = new ArrayList<>();
        while (!stack.isEmpty()){
            int current = stack.pop();
            if(!visited[current]){
                Stack<Integer> temp = new Stack<>();
                dfs(graph1,current,visited,temp);
                List<Integer> ans = new ArrayList<>();
                while (!temp.isEmpty())
                    ans.add(temp.pop());

                output.add(ans);
            }
        }
        return output;
    }

    private static Graph transpose(Graph graph) {
        Graph graph1 = new AdjacencyList(graph.size(), Graph.GraphType.DIRECTED);
        for (Neighbour neighbour:graph.getEdges()){
            graph1.addEdge(neighbour.destination,neighbour.source);
        }
        return graph1;
    }

    public static void dfs(Graph graph, int source, boolean[] visited, Stack<Integer> stack){
        visited[source]=true;
        for (Neighbour neighbour:graph.getNeighbours(source)){
            if(!visited[neighbour.destination]){
                dfs(graph, neighbour.destination, visited, stack);
            }
        }
        stack.push(source);
    }

    //tarjan algorithm
    public static void tarjanUtil(Graph graph,int src,int time,int[] lowlink,boolean[] visited,List<List<Integer>> output,Stack<Integer> stack){
        stack.push(src);
        lowlink[src] = ++time;
        visited[src] = true;
        boolean isRoot=true;
        for (Neighbour neighbour:graph.getNeighbours(src)){
            if(!visited[neighbour.destination]){
                tarjanUtil(graph, neighbour.destination,time,lowlink,visited,output,stack);
            }
            if(lowlink[src]>lowlink[neighbour.destination]){
                lowlink[src] = lowlink[neighbour.destination];
                isRoot=false;
            }
        }
        if(isRoot){
            List<Integer> list = new ArrayList<>();
            while (true){
                int current = stack.pop();
                list.add(current);
                lowlink[current] = Integer.MAX_VALUE;
                if(current == src)
                    break;
            }
            output.add(list);
        }
    }

    public static List<List<Integer>> tarjan(Graph graph,int n){
        boolean[] visited = new boolean[n];
        int[] lowlink = new int[n];
        List<List<Integer>> output = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for (int i=0;i<n;i++){
            if(!visited[i]){
                tarjanUtil(graph,i,1,lowlink,visited,output,stack);
            }
        }
        return output;
    }
}
