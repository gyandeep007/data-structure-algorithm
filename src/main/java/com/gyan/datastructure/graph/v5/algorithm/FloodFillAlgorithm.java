package com.gyan.datastructure.graph.v5.algorithm;

import java.util.HashSet;
import java.util.Set;

public class FloodFillAlgorithm {

    public static int[][] direction = {
            {-1,0},
            {0,1},
            {1,0},
            {0,-1}
    };

    public static boolean isValidCell(int[][] matrix,int row,int col){
        if(row<0||row>=matrix.length||col<0||col>=matrix[row].length)
            return false;
        return true;
    }

    public static void solve(int[][] matrix,int row,int col,int oldColor,int newColor){
        matrix[row][col] = newColor;
        for (int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValidCell(matrix,newRow,newCol) && matrix[newRow][newCol] == oldColor){
                solve(matrix,newRow,newCol,oldColor,newColor);
            }
        }
    }

    //count sub island
    private static boolean isIsland(int[][] grid1,int[][] grid2,int row,int col,boolean[][] visited,StringBuilder sb){
        if(grid1[row][col] != grid2[row][col])
            return false;
        visited[row][col] = true;
        sb.append("{"+row+","+col+"}");
        for (int i=0;i< direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValidCell(grid2,newRow,newCol) && !visited[newRow][newCol] && grid2[newRow][newCol]==1){
                if(!isIsland(grid1,grid2,newRow,newCol,visited,sb)){
                    return false;
                }
            }
        }
        return true;
    }

    public static int countIsland(int[][] grid1,int[][] grid2){
        int rlen = grid2.length;;
        int clen = grid2[0].length;
        boolean[][] visited = new boolean[rlen][clen];
        int count=0;
        for (int i=0;i<rlen;i++){
            for (int j=0;j<clen;j++){
                StringBuilder sb = new StringBuilder();
                if(!visited[i][j] && grid2[i][j]==1 && isIsland(grid1,grid2,i,j,visited,sb)){
                    System.out.println(sb);
                    count++;
                }
            }
        }
        return count;
    }

    //make biggest island
    public static int makeBiggestIsland(int[][] matrix){
        int n = matrix.length;
        int[] colors = new int[n*n];
        int color=2;
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                if(matrix[i][j] == 1){
                    colorDifferentIsland(matrix,i,j,color,colors);
                    color++;
                }
            }
        }
        int maxIsland = Integer.MIN_VALUE;
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                if(matrix[i][j] == 0){
                    maxIsland = Math.max(maxIsland,findBiggestIsland(matrix,i,j,colors));
                }
            }
        }
      return maxIsland;
    }

    public static int findBiggestIsland(int[][] matrix,int row,int col,int[] colors){

        int ans=1;
        Set<Integer> neighbours = new HashSet<>();
        for (int i=0;i<direction.length;i++){
            int nextRow = row+direction[i][0];
            int nextCol = col+direction[i][1];
            if(isValidCell(matrix,nextRow,nextCol)){
                neighbours.add(matrix[nextRow][nextCol]);
            }
        }
        for(int color:neighbours){
            ans+=colors[color];
        }
        return ans;
    }

    public static void colorDifferentIsland(int[][] mat,int row,int col,int color,int[] colors){
        mat[row][col] = color;
        colors[color]++;
        for (int i=0;i<direction.length;i++){
            int nextRow=row+direction[i][0];
            int nextCol =col+direction[i][1];
            if(isValidCell(mat,nextRow,nextCol) && mat[nextRow][nextCol]==1){
                colorDifferentIsland(mat,nextRow,nextCol,color,colors);
            }
        }
    }

}
