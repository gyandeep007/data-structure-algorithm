package com.neetcode;

public class MinCostPath {
    static int[][] direction = {
            {0,1},
            {1,0}
    };
    public static int solve1(int[][] cost,int row,int col){
        if(row == cost.length-1 &&
           col == cost[0].length-1){
            return cost[row][col];
        }

        int ans = Integer.MAX_VALUE;
        for (int i=0;i< direction.length;i++){
            int nextRow = row+ direction[i][0];
            int nextCol = col+direction[i][1];
            if(isValid(cost,nextRow,nextCol)){
                ans=Math.min(ans,solve1(cost,nextRow,nextCol));
            }

        }
        return ans+cost[row][col];
    }
    public static boolean isValid(int[][] cost,int row,int col){
        return row>=0 && row<cost.length&&col>=0&&col<cost[0].length;
    }
}
