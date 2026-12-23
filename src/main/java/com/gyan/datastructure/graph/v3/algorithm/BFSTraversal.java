package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;
import org.apache.commons.lang3.tuple.Pair;


import java.util.*;

public class BFSTraversal {

  static   int[][] direction = {
            {0,-1},
            {0,1},
            {-1,0},
            {1,0}
    };
    public static void bfs(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (int vertex : graph.getVertices()) {
            if(!visited[vertex]){
                bfsUtil(graph,vertex,visited);
            }
        }
    }

    private static void bfsUtil(Graph graph, int source, boolean[] visited) {

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        visited[source] = true;
        while (!queue.isEmpty()){
            int current = queue.poll();
            System.out.print(current+"-->");
            for (Edge neighbour : graph.getNeighbours(current)) {
                if(!visited[neighbour.neighbour]){
                    visited[neighbour.neighbour]=true;
                    queue.add(neighbour.neighbour);
                }
            }
        }
    }

    // standard bfs iterative
    public static void bfsRecursive(Graph graph){
        int n = graph.size();
        boolean[] visited=new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();
        for (Integer vertex : graph.getVertices()) {
            if(!visited[vertex]){
                queue.add(vertex);
                bfsRecursiveUtil(graph,queue,visited);
            }
        }
    }
    public static void bfsRecursiveUtil(Graph graph,Queue<Integer> queue,boolean[] visited){
        if(queue.isEmpty())
            return;
        int current = queue.poll();
        System.out.print(current+"-->");
        for (Edge neighbour : graph.getNeighbours(current)) {
            if(!visited[neighbour.neighbour]){
                visited[neighbour.neighbour] = true;
                queue.add(neighbour.neighbour);
            }
        }
        bfsRecursiveUtil(graph,queue,visited);
    }

    //Shortest Distance in a Binary Maze
//    Problem Statement:
//
//    Given an n * m matrix grid where each element can either be 0 or 1. You need to find the shortest distance between a given source cell to a destination cell. The path can only be created out of a cell if its value is 1.
//
//    If the path is not possible between the source cell and the destination cell, then return -1.
//
//    Note: You can move into an adjacent cell if that adjacent cell is filled with element 1. Two cells are adjacent if they share a side. In other words, you can move in one of four directions, Up, Down, Left, and Right.
//
//            Examples:
//
//    Example 1:
//
//    Input:
//    grid[][] = {{1, 1, 1, 1},
//        {1, 1, 0, 1},
//        {1, 1, 1, 1},
//        {1, 1, 0, 0},
//        {1, 0, 0, 1}}
//    source = {0, 1}
//    destination = {2, 2}
//    Output:
//            3

    public static int solve3(int[][] mat,int srcX,int srcY,int destX,int destY){
        Queue<Pair<Integer, Pair<Integer,Integer>>> pq = new ArrayDeque();
        pq.add(Pair.of(0,Pair.of(srcX,srcY)));
        int[][] direction = {
                {0,-1},  //left
                {0,1},   //right
                {-1,0},  //up
                {1,0}   //down
        };

        while (!pq.isEmpty()){
            Pair current = pq.poll();
            Pair vertex = (Pair)current.getRight();
            if(destX == (int)vertex.getLeft() && destY == (int)vertex.getRight() ){
                return (int)current.getLeft();
            }
            mat[(int)vertex.getLeft()][(int)vertex.getRight()] = 0;
            for (int i = 0; i <direction.length ; i++) {
                int newX = direction[i][0]+(int)vertex.getLeft();
                int newY = direction[i][1]+(int)vertex.getRight();
                if(isValid(mat,newX,newY)){
                    pq.add(Pair.of(1+(int)current.getLeft(), Pair.of(newX,newY)));
                }
            }
        }
        return -1;

    }

    public static boolean isValid(int[][] mat,int x,int y){
        if(x<0||x>=mat.length||y<0||y>=mat[0].length||mat[x][y]==0)
            return false;
        return true;
    }

    //2nd approach
    public static int solve3V1(int[][] grid,int srcX,int srcY,int destX,int destY){
        int[][] distance = new int[grid.length][grid[0].length];
        for (int i = 0; i <distance.length ; i++) {
            Arrays.fill(distance[i],Integer.MAX_VALUE);
        }
        int[][] direction = {
                {0,-1},  //left
                {0,1},   //right
                {-1,0},  //up
                {1,0}   //down
        };
        distance[srcX][srcY] = 0;
        Queue<Pair<Integer,Pair<Integer,Integer>>> queue = new ArrayDeque<>();
        queue.add(Pair.of(0,Pair.of(srcX,srcY)));
        while (!queue.isEmpty()){
            Pair current = queue.poll();
            int dist = (int)current.getLeft();
            Pair vertex = (Pair) current.getRight();
            int r = (int)vertex.getLeft();
            int c = (int)vertex.getRight();
            for (int i = 0; i <direction.length ; i++) {
                int newX = r+direction[i][0];
                int newY = c+direction[i][1];
                if(isValid(grid,newX,newY)&&dist+1<distance[newX][newY]){
                    distance[newX][newY] = 1+dist;
                    if(newX == destX && newY == destY){
                        return dist+1;
                    }
                    queue.add(Pair.of(1+dist,Pair.of(newX,newY)));
                }
            }
        }
        return -1;
    }

//    Path With Minimum Effort
//
//
//31
//
//        1
//    You are a hiker preparing for an upcoming hike. You are given heights, a 2D array of size rows x columns, where heights[row][col] represents the height of the cell (row, col). You are situated in the top-left cell, (0, 0), and you hope to travel to the bottom-right cell, (rows-1, columns-1) (i.e.,0-indexed). You can move up, down, left, or right, and you wish to find a route that requires the minimum effort.
//
//    A route's effort is the maximum absolute difference in heights between two consecutive cells of the route.
//
//    Examples:
//
//    Example 1:
//    Input:
//    heights = [[1,2,2],[3,8,2],[5,3,5]]
//    Output:
//            2
//    Explanation:
//
//    The route of [1,3,5,3,5] has a maximum absolute difference of 2 in consecutive cells.This is better than the route of [1,2,2,2,5], where the maximum absolute difference is 3.

    public static int solve4V1(int[][] grid,int srcX,int srcY,int destX,int destY){
          int[][] effort = new int[grid.length][grid[0].length];

        for (int i = 0; i <effort.length ; i++) {
            Arrays.fill(effort[i],(int)1e9);
        }
        int[][] direction = {
                {0,-1},  //left
                {0,1},   //right
                {-1,0},  //up
                {1,0}   //down
        };
        effort[srcX][srcY] = 0;
        PriorityQueue<Pair<Integer,Pair<Integer,Integer>>> pq = new PriorityQueue<>(Comparator.comparingInt(Pair::getLeft));

        pq.add(Pair.of(0,Pair.of(srcX,srcY)));
        while (!pq.isEmpty()){
            Pair current = pq.poll();

            Pair vertex = (Pair) current.getRight();
            int r = (int)vertex.getLeft();
            int c = (int)vertex.getRight();
            if(r == destX && c == destY)
                return (int)current.getLeft();
            for (int i = 0; i <direction.length ; i++) {
                int newX = r+direction[i][0];
                int newY = c+direction[i][1];
                if(isValid4V1(grid,newX,newY) && Math.abs(grid[newX][newY] - grid[r][c]) < effort[newX][newY]){
                    effort[newX][newY] = Math.abs(grid[newX][newY] - grid[r][c]);
                    pq.add(Pair.of(effort[newX][newY],Pair.of(newX,newY)));
                }
            }
        }

        return -1;
    }

    public static boolean isValid4V1(int[][] mat,int x,int y){
        if(x<0||x>=mat.length||y<0||y>=mat[0].length)
            return false;
        return true;
    }

    //cheapest flight with k stops
    public static int solve5V1(Graph graph,int k,int src,int dest){
        PriorityQueue<Pair<Integer,Pair<Integer,Integer>>> pq = new PriorityQueue<>();
        pq.add(Pair.of(0,Pair.of(src,k)));

        while (!pq.isEmpty()){
            Pair current = pq.poll();
            Pair neighbour = (Pair) current.getRight();
            int vertex = (int)neighbour.getLeft();
            if(vertex == dest)
                return (int)current.getLeft();
            k=k-1;
            for (Edge neighbour1 : graph.getNeighbours(vertex)) {

                if(k>=0){
                    pq.add(Pair.of((int)current.getLeft()+neighbour1.weight,Pair.of(neighbour1.neighbour,k)));
                }
            }
        }
        return -1;
    }

    //apply bfs on grid
    public static boolean isValid(int[][] grid,int r,int c ,boolean[][] visited){
        if(r < 0 || r>=grid.length || c <0 || c >= grid.length ||visited[r][c]
          || grid[r][c] == 1)
            return false;
        return true;
    }

    public static int solve6(int[][] grid,int r,int c){
        Queue<Cell> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        queue.add(Cell.of(r,c));
        visited[r][c] = true;
        int length=0;
        while (!queue.isEmpty()){
            int size = queue.size();
            while (size>0) {
                Cell current = queue.poll();
                size--;
                if (current.r == grid.length - 1 && current.c == grid[0].length - 1)
                    return length;

                for (int i = 0; i < direction.length; i++) {
                    int newr = current.r + direction[i][0];
                    int newy = current.c + direction[i][1];
                    if (isValid(grid, newr, newy, visited)) {
                        queue.add(Cell.of(newr, newy));
                        visited[newr][newy] = true;
                    }
                }

            }
            length += 1;
        }

      return -1;
    }

    static class  Cell{
        int r;
        int c;
        public Cell(int r,int c){
            this.r = r;
            this.c = c;
        }

        public static Cell of(int r,int c){
            return new Cell(r,c);
        }
    }

//    Problem: Word Ladder
//    You are given two words, beginWord and endWord, and a dictionary of words, wordList. Find the length of the shortest transformation sequence from beginWord to endWord, such that:
//
//    Only one letter can be changed at a time.
//    Each transformed word must exist in the word list.
//    Return the length of the shortest transformation sequence. If no such sequence exists, return 0.
//
//    Problem Statement:
//    Input: beginWord, endWord, and a list of words (wordList).
//    Output: The minimum number of transformations from beginWord to endWord.
//    Each transformation must be valid by changing exactly one letter and the new word must be present in wordList.
//
//    Example:
//    text
//    Copy code
//    Input:
//    beginWord = "hit"
//    endWord = "cog"
//    wordList = ["hot", "dot", "dog", "lot", "log", "cog"]
//
//    Output: 5
//
//    Explanation:
//            "hit" -> "hot" -> "dot" -> "dog" -> "cog"


    public static int solve7(String startWord,String endWord,List<String> dict){
        Set<String> dictionary = new HashSet<>(dict);
        Queue<Pair<String,Integer>> queue = new ArrayDeque<>();
        queue.add(Pair.of(startWord,1));
        while (!queue.isEmpty()){
            Pair current = queue.poll();
            if(endWord.equals(current.getLeft())){
                return (int)current.getRight();
            }
            for (String next:generatePossibleWord((String) current.getLeft())) {
                if(dictionary.contains(next)){
                    queue.add(Pair.of(next,(int)current.getRight()+1));
                    dictionary.remove(next);
                }
            }
        }
        return 0;
    }

    public static List<String> generatePossibleWord(String input){
        List<String> output = new ArrayList<>();
        char[] wordToChar = input.toCharArray();
        for (int i = 0; i <wordToChar.length ; i++) {
            char original = wordToChar[i];
            for (char c='a' ;c<='z';c++){
                if(c == original)
                    continue;
                wordToChar[i] = c;
                output.add(String.valueOf(wordToChar));

            }
            wordToChar[i] = original;
        }
        return output;
    }



}
