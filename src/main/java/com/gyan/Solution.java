package com.gyan;

import java.util.*;

class Solution {
    static Map<Integer,Map<Integer,Integer>> map  = new HashMap<>();
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] visited = new boolean[n];
        if(hasPath(edges,source,destination,visited))
            return true;
        return false;
    }

    public boolean hasPath(int[][] edges,int source,int destination,boolean[] visited){
        if(source == destination)
            return true;

        visited[source] = true;
        for(int neighbour:getNeighbours(edges,source)){
            if(!visited[neighbour] && hasPath(edges,neighbour,destination,visited)){
                return true;
            }
        }

        return false;
    }

    public List<Integer> getNeighbours(int[][] edges, int vertex){
        List<Integer> neighbours = new ArrayList();
        Map<Integer,List<Integer>> map = new HashMap<>();

        for(int i=0;i<edges.length;i++){
            if(edges[i][0] == vertex){
                neighbours.add(edges[i][1]);
            }
            if(edges[i][1] == vertex){
                neighbours.add(edges[i][0]);
            }

        }
        return neighbours;
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];

        for(int i = 0; i< prerequisites.length;i++ ){
            if(prerequisites[i][0] == prerequisites[i][1]){
                return false;
            }
            indegree[prerequisites[i][1]]++;

        }
        Queue<Integer> queue = new ArrayDeque();
        for(int i=0;i<numCourses;i++){

            if(indegree[i] == 0){
                queue.add(i);
            }
        }
        if(queue.isEmpty()){
            return false;
        }
        // List<Integer> list = new ArrayList();
        // while(!queue.isEmpty()){
        //     int current = queue.poll();
        //     list.add(current);

        // }
        return true;
    }

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        int[] order = new int[numCourses];
        int k = 0;

        Map<Integer,List<Integer>> neighbors = new HashMap();
        for(int i=0;i<numCourses;i++){
            neighbors.put(i,new ArrayList());
        }
        for(int i = 0; i< prerequisites.length;i++ ) {
            if(prerequisites[i][0] == prerequisites[i][1]){
                return order;
            }
            indegree[prerequisites[i][1]]++;
            neighbors.get(prerequisites[i][0]).add(prerequisites[i][1]);

        }
        Queue<Integer> queue = new ArrayDeque();
        for(int i=0;i<numCourses;i++){

            if(indegree[i] == 0){
                queue.add(i);
            }
        }
        if(queue.isEmpty()){
            return order;
        }
        Stack<Integer> stack = new Stack();

        while(!queue.isEmpty()){
            int current = queue.poll();
            stack.push(current);
            for(int i:neighbors.get(current)){
                indegree[i]--;
                if(indegree[i] == 0)
                    queue.add(i);
            }
        }
        if(numCourses != stack.size()){
            return new int[0];
        }
        while(!stack.isEmpty()){
            order[k++] = stack.pop();
        }
        return order;
    }

    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];
        for(int i = 0;i<n;i++){
            if(colors[i] == 0 && !solve(graph,i,1,colors)){
                return false;
            }
        }
        return true;
    }

    public static boolean solve(int[][] graph,int source,int color,int[] colors){
        Queue<Integer> queue = new ArrayDeque();
        colors[source] = color;
        queue.add(source);
        while(!queue.isEmpty()){
            int current = queue.poll();
            int neighbourColor = colors[current]==1?2:1;
            for(int i=0;i<graph[current].length;i++){
                if(colors[graph[current][i]] != 0 && colors[graph[current][i]] == colors[current])
                    return false;
                if(colors[graph[current][i]] == 0){
                    colors[graph[current][i]] = neighbourColor;
                    queue.add(i);
                }
            }
        }

        return true;
    }

    public static void main(String[] args){
        int[] arr = {4,5, 1, 2, 4, 1, 4, 9, 7, 11, 21, 4};
        fillMap(arr);
        System.out.println(getCount(0,7,4));
    }


    public static void fillMap(int[] arr){
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],new HashMap<>());
                Map<Integer,Integer> temp =   map.get(arr[i]);
                temp.put(i,1);
            }else{
                Map<Integer,Integer> temp =   map.get(arr[i]);
                temp.put(arr[i],temp.size()+1);
            }
        }
    }
    public static int getCount(int start,int end,int key){
        Map<Integer,Integer> table = map.get(key);
        Integer count1 = table.get(start);
        Integer count2 = table.get(end);

        if(count2 != null){
            return count2;
        }
        if(count1 != null){
            return count1;
        }

        return -1;
    }
}
