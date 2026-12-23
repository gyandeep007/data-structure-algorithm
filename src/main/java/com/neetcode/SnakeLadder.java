package com.neetcode;

import java.util.*;

public class SnakeLadder {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;

        int[] diff = getDelta(board);
        Graph graph = new Graph(n*n);
        for(int u=1;u<=n*n;u++){
            for(int dice=1;dice<=6;dice++){
                int v = u+dice;
                v+=diff[u];
                if(v<=n*n){
                    graph.addEdge(u,v);
                }
            }
        }


        Queue<Integer> queue = new ArrayDeque<>();
        int[] distance = new int[n*n+1];
        boolean[] visited = new boolean[n*n+1];
        queue.add(1);
        visited[1] = true;
        distance[1] = 0;
        while(!queue.isEmpty()){
            int current = queue.poll();
            for(int neighbour:graph.getNeighbours(current)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.add(neighbour);
                    distance[neighbour]=distance[current]+1;
                }
            }
        }
        return distance[n*n];
    }

    public int[] getDelta(int[][] grid){
        int n = grid.length;
        int[] diff = new int[n*n+1];
        int index=1;
        for(int i = n-1;i>=0;i--){
            if(i%2==0){
                for(int j = 0;j<n;j++){
                    if(grid[i][j] != -1){
                        diff[index] = grid[i][j]-index;
                    }
                    index++;
                }
            }else{
                for(int j = n-1;j>=0;j--){
                    if(grid[i][j] != -1){
                        diff[index] = grid[i][j]-index;
                    }
                    index++;
                }
            }
        }
        return diff;
    }

    public class Graph{
        int[][] matrix ;
        int n ;


        public Graph(int n){
            this.n = n;
            matrix = new int[n+1][n+1];
        }

        public void addEdge(int source,int destination){
            matrix[source][destination] = 1;
        }

        public List<Integer> getNeighbours(int vertex){
            List<Integer> neighbours = new ArrayList<>();
            for(int i=1;i<n+1;i++){
                if(matrix[vertex][i] == 1){
                    neighbours.add(i);
                }
            }
            return neighbours;
        }
    }


}

