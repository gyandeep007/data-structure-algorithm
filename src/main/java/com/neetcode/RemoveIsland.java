package com.neetcode;

public class RemoveIsland {
    static int[][] direction = {
            {0,1},
            {1,0},
            {0,-1},
            {-1,0}
    };

    public static void removeIsland(int[][] matrix){
        int n = matrix.length;
        int m = matrix[0].length;
        boolean[][] visited = new boolean[n][m];

        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if((i==0||i==n-1||j==0||j==m-1) && matrix[i][j]==1){
                   markVisited(matrix,i,j,visited);
                }
            }
        }

        for (int i=1;i<n-1;i++){
            for (int j=1;j<m-1;j++){
                if(!visited[i][j] && matrix[i][j]==1){
                   matrix[i][j] = 0;
                }
            }
        }
    }
    private static boolean isValid(int[][] grid, int row, int col) {
        if( row<0 ||row>= grid.length|| col<0||col>=grid[row].length)
            return false;
        return true;
    }

    public static void markVisited(int[][] grid,int row,int col,boolean[][] visited){
        visited[row][col] = true;
        for (int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(grid,newRow,newCol) && !visited[newRow][newCol] && grid[newRow][newCol] == 1){
              markVisited(grid,newRow,newCol,visited);
            }
        }

    }

    private static void dfs(int[][] matrix,int row,int col,boolean[][] visited){

        visited[row][col] = true;
        matrix[row][col] = 0;
        for (int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(matrix,newRow,newCol)
                && !visited[newRow][newCol] && matrix[newRow][newCol]==1){
               dfs(matrix,newRow,newCol,visited);
            }
        }

    }

    private static boolean isBoundaryCell(int[][] matrix,int row,int col){
        return row==0||row==matrix.length-1||col==0||col==matrix[0].length-1;
    }


    //approach2
    public static void removeIsland2(int[][] matrix){
        int n=matrix.length;
        int m = matrix[0].length;
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if((i==0||i==n-1||j==0||j==m-1) && matrix[i][j]==1){
              markIsLand(matrix,i,j);
                }
            }
        }
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if(matrix[i][j] ==2){
                    matrix[i][j]=1;
                }else if(matrix[i][j] == 1){
                    matrix[i][j]=0;
                }
            }
        }
    }

    private static void markIsLand(int[][] matrix, int row, int col) {

        matrix[row][col] = 2;
        for (int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(matrix,newRow,newCol) && matrix[newRow][newCol]==1){
                markIsLand(matrix,newRow,newCol);
            }
        }
    }
}
