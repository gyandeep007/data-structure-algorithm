package com.neetcode;

public class CountPathInMatrix {

    static int[][] direction = {
            {0,1},
            {1,0}
    };

    public static int solve(int[][] grid,int row,int col){
        if(row == grid.length-1 && col == grid[0].length-1){
            return 1;
        }

        int ans = 0;
        for (int i=0;i<direction.length;i++){
            int newRow = row +direction[i][0];
            int newCol = col +direction[i][1];
            if(isValid(grid,newRow,newCol)){
                ans+=solve(grid,newRow,newCol);
            }
        }
        return ans;
    }

    private static boolean isValid(int[][] grid, int row, int col) {
        if( row<0 ||row>= grid.length|| col<0||col>=grid[row].length)
            return false;
        return true;
    }
}
