package com.gyan.algorithm.dynamicprogramming;

import com.gyan.algorithm.AlgorithmUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Array2D {

    public static void printColumnWise(int[][] matrix){
      int[][] transpose = new int[matrix.length][matrix.length];

        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix.length ; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
       print2DMatrix(transpose);
    }

    public static void print2DMatrix(int[][] matrix){
        int row = matrix.length;
        int column = matrix.length;
        String header = "row/column";
        AlgorithmUtil.changeColor(AlgorithmUtil.ConsoleColors.RED);
        System.out.print(header+"\t");
        for (int i=0;i< column;i++)
            System.out.print(i+"\t");
        System.out.println();
        AlgorithmUtil.changeColor(AlgorithmUtil.ConsoleColors.RESET);

        int n = header.length()+1;
        String s = String.format("%1$"+n+"s", "");
         for (int i = 0; i <row ; i++) {
             AlgorithmUtil.changeColor(AlgorithmUtil.ConsoleColors.RED);
             System.out.print(i);
             System.out.print(s);
             AlgorithmUtil.changeColor(AlgorithmUtil.ConsoleColors.BLUE);
             for (int j = 0; j <column ; j++) {
                 System.out.print(matrix[i][j]+"\t");
            }
             System.out.println();
        }
    }

    public static int[][] prefixSum(int[][] matrix){
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] prefixSum = new int[n][m];
        prefixSum[0][0] = matrix[0][0];
        //initialize first row;
        for (int i = 1; i <m ; i++) {
            prefixSum[0][i] = prefixSum[0][i-1]+matrix[0][i];
        }
        //initialize first col
        for (int i = 1; i <n ; i++) {
            prefixSum[i][0] = prefixSum[i-1][0]+matrix[i][0];
        }

        for (int i=1;i<n;i++){
            for (int j = 1; j <m ; j++) {
                prefixSum[i][j] = prefixSum[i-1][j]+prefixSum[i][j-1]-prefixSum[i-1][j-1]+matrix[i][j];
            }
        }
        return prefixSum;
    }


    public static int rangeQueryInMatrix(int[][] matrix,int x1,int y1,int x2,int y2){
        int[][] prefixSum = prefixSum(matrix);
        int sum = prefixSum[x2][y2];
        if(x1>0)
           sum-=prefixSum[x1-1][y2];
        if(y1>0)
           sum-=prefixSum[x2][y1-1];
        if(x1>0 && y1>0)
           sum+=prefixSum[x1-1][y1-1];
        return sum;
    }

    //generate all submatrices of a matrix
    public static void allSubmatrix(int[][] matrix){
        int rows = matrix.length;
        int cols = matrix[0].length;
        List<List<Integer>> output  = new ArrayList<>();

        for (int r1=0;r1<rows;r1++){
            for (int r2=r1;r2<rows;r2++){
                for (int c1 = 0; c1 <cols ; c1++) {
                    for (int c2 = c1; c2 <cols ; c2++) {
                        List<Integer> submatrix = new ArrayList<>();
                        for (int row=r1;row<=r2;row++){
                            for (int col=c1;col<=c2;col++){
                                submatrix.add(matrix[row][col]);
                            }
                        }
                        output.add(submatrix);
                    }
                }
            }
        }
        for (List<Integer> item:output){
            System.out.println(item);
        }
    }

    //sub matrix having maximum sum
    //O(n4)
    public static int solve(int[][] matrix){
        int[][] prefixSum = prefixSum(matrix);

        int rows = matrix.length;
        int cols =matrix[0].length;
        int maxSum = Integer.MIN_VALUE;
        for (int r1=0;r1<rows;r1++){
            for (int r2 = r1; r2 <rows ; r2++) {
                for (int c1=0;c1<cols;c1++){
                    for (int c2=c1;c2<cols;c2++){
                        maxSum=Math.max(maxSum,rangeQueryInMatrix(matrix,r1,c1,r2,c2));
                    }
                }
            }
        }
        return maxSum;
    }

    //count subarray with given sum
    public static int solve2(int[] arr,int sum){
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int maxLength=Integer.MIN_VALUE;
        int currSum=0;
        for (int i=0;i<arr.length;i++){
            currSum+=arr[i];
            if(map.containsKey(currSum-sum)){
                maxLength = Math.max(maxLength,i-map.get(currSum));
            }
            map.putIfAbsent(currSum,i);
        }
        return maxLength;
    }

    public static int  subarraySum(int[] nums, int k) {

        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int curr=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            curr+=nums[i];
            if(map.containsKey(curr-k)){
                count+=map.get(curr-k);
            }
            map.put(curr,map.getOrDefault(curr,0)+1);
        }
        return count;
    }

    //Problem: Maximum Submatrix Sum
    public static int maximumSubmatrixSum(int[][] arr) {
        int rows = arr.length;
        int cols = arr[0].length;
        int maxSum=Integer.MIN_VALUE;
        for (int r1 = 0; r1 < rows; r1++) {
            int[] temp = new int[cols];
            for (int r2 = r1; r2 < rows; r2++) {
                if (r2 == r1) {
                    temp = arr[r1];
                } else {
                    for (int col = 0; col < cols; col++) {
                        temp[col] = temp[col] + arr[r2][col];
                    }

             maxSum = Math.max(maxSum,kadane(temp));
                }
            }
        }
       return maxSum;
    }

    public static int kadane(int[] arr){
        int maxSoFar = Integer.MIN_VALUE;
        int currSum=0;
        for (int i = 0; i <arr.length ; i++) {
          currSum = Math.max(currSum+arr[i],arr[i]);
          maxSoFar=Math.max(maxSoFar,currSum);
        }
        return maxSoFar;
    }
    public static void main(String[] args) {
        int[][] matrix= { {1,2,3},
                          {4,5,6},
                          {7,8,9}
                        };
        print2DMatrix(matrix);
        printColumnWise(matrix);
    }
}
