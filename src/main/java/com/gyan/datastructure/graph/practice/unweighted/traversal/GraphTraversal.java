package com.gyan.datastructure.graph.practice.unweighted.traversal;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;


public class GraphTraversal {

    public static void preorder(Graph graph,boolean[] visited,char currentVertex){
        if(visited[currentVertex-'A'])
            return;

        visited[currentVertex-'A']=true;

        System.out.println(currentVertex);
        for (char neighbour:graph.getNeighbours(currentVertex))
            preorder(graph,visited,neighbour);
    }
    public static void postorder(Graph graph,boolean[] visited,char currentVertex){
        if(visited[currentVertex-'A'])
            return;

        visited[currentVertex-'A']=true;


        for (char neighbour:graph.getNeighbours(currentVertex))
            postorder(graph,visited,neighbour);
        System.out.println(currentVertex);
    }

    public static void bfs(Graph graph,boolean[] visited,char current){
        Queue<Character> queue = new LinkedList<>();
        queue.add(current);
        while (!queue.isEmpty()){
           current =  queue.poll();
           if(visited[current-'A'])
               continue;
          visited[current-'A'] = true;
            System.out.println(current);
            for (char neighbour:graph.getNeighbours(current)) {
                if(!visited[neighbour-'A'])
                    queue.add(neighbour);
            }
        }
    }


}
