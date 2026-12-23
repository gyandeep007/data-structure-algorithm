package com.neetcode;

public class MaximumSumSubmatrix {

    int[][] prefixSum;
    int[][] matrix ;

    public MaximumSumSubmatrix(int[][] matrix){
        prefixSum = new int[matrix.length][matrix[0].length];
        this.matrix = matrix;
        initializePrefixSum();

    }

    public void initializePrefixSum(){
        prefixSum[0][0] = matrix[0][0];
        for (int i=1;i<prefixSum.length;i++){
            prefixSum[i][0] = prefixSum[i-1][0]+matrix[i][0];
        }
        for (int i=1;i<prefixSum[0].length;i++){
            prefixSum[0][i] = prefixSum[0][i-1]+matrix[0][i];
        }

        for (int i=1;i<matrix.length;i++){
            for (int j=1;j<matrix[0].length;j++){
                prefixSum[i][j] = prefixSum[i-1][j]+prefixSum[i][j-1]-prefixSum[i-1][j-1]+matrix[i][j];
            }
        }
    }


    public  int getSubMatrixSum(int startRow,int startCol,int endRow,int endCol){
        int sum = 0;
        sum += prefixSum[endRow][endCol];
        if(startRow-1>=0){
            sum-=prefixSum[startRow-1][endCol];
        }
        if(startCol-1>=0){
            sum-=prefixSum[endRow][startCol-1];
        }
        if(startRow-1>=0 && startCol-1>=0){
            sum+=prefixSum[startRow-1][startCol-1];
        }
        return sum;
    }

    //find max sum of submatrix of size k
    public int solve(int k){
        int maxSum = Integer.MIN_VALUE;
        for (int i=0;i<matrix.length-k+1;i++){
            for (int j=0;j<matrix[0].length-k+1;j++){
                int currentSum = getSubMatrixSum(i,j,i+k-1,j+k-1);
                maxSum = Math.max(maxSum,currentSum);
            }
        }
        return maxSum;
    }



}
