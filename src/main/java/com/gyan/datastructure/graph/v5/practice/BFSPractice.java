package com.gyan.datastructure.graph.v5.practice;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.Neighbour;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BFSPractice {


    public static void solve1(Graph graph,int src){
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.getVertices().size()];
        queue.add(src);
        int level=0;
        while (true){
            int count = queue.size();
            if(count==0){
                break;
            }
            level++;
            System.out.print("level:"+level+"-->");
            while (count>0){
                int current = queue.poll();
                count--;
                System.out.print("\t"+current);
                for(Neighbour neighbour:graph.getNeighbours(current)){
                    if(!visited[neighbour.vertex]){
                        visited[neighbour.vertex] = true;
                        queue.add(neighbour.vertex);
                    }
                }
            }
            System.out.println();
        }
    }

    //find distance of all vertex from src
    public static int[] solve2(Graph graph,int src){
        int n = graph.getVertices().size();
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[src] = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(src);
        while (!queue.isEmpty()){
            int current = queue.poll();
            for (Neighbour neighbour:graph.getNeighbours(current)){
                if(distance[current]+1<distance[neighbour.vertex]){
                    distance[neighbour.vertex] = distance[current]+1;
                    queue.add(neighbour.vertex);
                }
            }
        }
        return distance;
    }


   // Snakes and Ladders
    public static int solve3(int[][] board){
        int n = board.length;

        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{1,0});
        while (!queue.isEmpty()){
            int[] current = queue.poll();
            if(current[0] == n*n){
                return current[1];
            }
            for (int i=current[0]+1;i<=Math.min(current[0]+6,n*n);i++){
                int val = getVal(board,i);
                if(val != -1 &&  val>current[0]){
                    queue.add(new int[]{val,current[1]+1});
                }else{
                    queue.add(new int[]{i,current[1]+1});
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    private static int getVal(int[][] board, int step) {
        int n = board.length;
        step--;
        int row = step/n;
        int col = step%n;
        if(row %2 == 1){
            col = n-1-col;
        }
        return board[n-1-row][col];
    }
}
