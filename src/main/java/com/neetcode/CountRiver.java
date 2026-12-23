package com.neetcode;

import java.util.ArrayList;
import java.util.List;

public class CountRiver {
    static int[][] direction = {
            {0,1},
            {1,0},
            {0,-1},
            {-1,0}
    };
    private static boolean isValid(int[][] grid, int row, int col) {
        if( row<0 ||row>= grid.length|| col<0||col>=grid[row].length)
            return false;
        return true;
    }
    public static int dfs(int[][] mat,int row,int col,boolean[][] visited){
        visited[row][col] = true;
        int ans=1;
        for (int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(mat,newRow,newCol) && !visited[newRow][newCol] && mat[newRow][newCol]==1){
               ans+= dfs(mat,newRow,newCol,visited);
            }
        }
        return ans;
    }

    public static List<Integer> countRiver(int[][] matrix){
        int n=matrix.length;
        int m=matrix[0].length;
        boolean[][] visited = new boolean[n][m];
        List<Integer> output = new ArrayList<>();
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if(!visited[i][j] && matrix[i][j]==1){
                    int ans = dfs(matrix,i,j,visited);
                    output.add(ans);
                }
            }
        }
        return output;
    }
}
