package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.util.Utility;

import java.util.*;

public class FloodFill {
    static int[][] direction = {
            {-1,0},{1,0},{0,-1},{0,1}
    };
    //count how many island in the grid
    public static int countIsland(int[][] grid){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count = 0;
        for (int i = 0; i <grid.length ; i++) {
            for (int j = 0; j <grid[0].length ; j++) {
                if(!visited[i][j] && grid[i][j] == 1){
                   countIslandUtil(grid,i,j,visited);
                   count++;
                }
            }
        }
        return count;
    }

    public static void countIslandUtil(int[][] grid,int row,int col,boolean[][] visited){

        visited[row][col]=true;
        for (int i = 0; i < direction.length ; i++) {
            int newRow=row+ direction[i][0];
            int newCol=col+ direction[i][1];
            if(isValid(grid,newRow,newCol,visited))
               countIslandUtil(grid,newRow,newCol,visited);
        }
    }
    //give different color to island
    public static void colorIsland(int[][] grid){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count=1;
        for (int i = 0; i <grid.length ; i++) {
            for (int j = 0; j < grid[0].length ; j++) {
                if(grid[i][j]==1 && !visited[i][j]) {

                    colorIslandUtil(grid, i, j,count,visited);
                    count++;
                }
            }
        }
    }

    private static void colorIslandUtil(int[][] grid, int row, int col, int colorCode,boolean[][] visited) {
        grid[row][col]=colorCode;
        visited[row][col] = true;
        for (int i = 0; i < direction.length ; i++) {
            int newRow = row+ direction[i][0];
            int newCol = col+ direction[i][1];
            if(isValid(grid,newRow,newCol,visited)){
                colorIslandUtil(grid,newRow,newCol,colorCode,visited);
            }
        }
    }

    //find biggest island
    public static int countBiggestIsland(int[][] grid){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int[] colcount = new int[grid.length* grid[0].length];
        int colorCode=1;
        for (int i = 0; i <grid.length ; i++) {
            for (int j = 0; j <grid[i].length ; j++) {
                if(!visited[i][j] && grid[i][j] == 1){
                    countBiggestIslandUtil(grid,i,j,colorCode,colcount,visited);
                    colorCode++;
                }
            }
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i <colcount.length ; i++) {
            max = Math.max(max,colcount[i]);
        }
        Utility.printArray(colcount);
        return max;
    }

    private static void countBiggestIslandUtil(int[][] grid, int row, int col, int colorCode, int[] colcount, boolean[][] visited) {
      grid[row][col] = colorCode;
      visited[row][col] = true;
      colcount[colorCode]++;
        for (int i = 0; i < direction.length ; i++) {
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(grid,newRow,newCol,visited)){
                countBiggestIslandUtil(grid,newRow,newCol,colorCode,colcount,visited);
            }
        }
    }

    public static int biggestIsland(int[][] grid){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int max = Integer.MIN_VALUE;
        for (int i = 0; i <grid.length ; i++) {
            for (int j = 0; j <grid[i].length ; j++) {
                if(grid[i][j] == 0) {
                    grid[i][j] =1;
                    Utility.fill2DArray(visited,false);
                    int temp = solve(grid, i, j,visited );
                    max = Math.max(max,temp);

                    grid[i][j] = 0;
                }
            }
        }
        return max;
    }

    public static int solve(int[][] grid,int row,int col,boolean[][] visited){
        if(grid[row][col] == 0)
            return 0;

        visited[row][col] =true;
        int count=1;
        for (int i = 0; i < direction.length ; i++) {
            int newRow = row+ direction[i][0];
            int newCol = col+ direction[i][1];
            if(isValid(grid,newRow,newCol,visited)){
               int temp=solve(grid,newRow,newCol,visited);
                System.out.println("value return by new row and column"+newRow+":"+newCol+" is "+temp);
               count+=temp;
            }
        }
     //   visited[row][col] = false;
        return count;

    }

    public static boolean isValid(int[][] grid,int row,int col,boolean[][] visited){
        if(row<0||row>=grid.length||col<0||col>=grid[row].length||visited[row][col]||grid[row][col]==0)
            return false;
        return true;
    }

    public static boolean isValid(int[][] grid,int row,int col,int colorCode){
        if(row<0||row>=grid.length||col<0||col>=grid[row].length||grid[row][col]==0||grid[row][col]==colorCode)
            return false;
        return true;
    }


    public static void solve(String name, Map<String,List<String>> graph, Set<String> output,Set<String> visited){


        for (String neighbour:graph.get(name)){
            if(!visited.contains(neighbour)) {
                output.add(neighbour);
                visited.add(neighbour);
                solve(neighbour, graph, output, visited);
            }
        }
    }

    public static void sort(List<String> neighbours,Map<String,Integer> rating){
        Collections.sort(neighbours, (o1, o2) -> rating.get(o2)-rating.get(o1));
    }
}
