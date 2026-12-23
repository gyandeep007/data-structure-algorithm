package com.gyan.algorithm.dynamicprogramming.v1.pattern;

public class MatrixDp {
     static int[][] t;
    //total cost to reach a particular cell
    public static int solve1(int[][] cost,int m,int n){
        if(m==0 && n==0)
            return cost[m][n];

        if(m==0 && n != 0)
            return solve1(cost,m,n-1)+cost[m][n];
        if(m!=0 && n==0)
            return solve1(cost,m-1,n)+cost[m][n];

        return Math.min(solve1(cost,m-1,n),solve1(cost,m,n-1))+cost[m][n];
    }

    //adding memoization
    public static int solve1V1(int[][] cost,int m,int n){
        if(m==0 && n==0)
            return t[m][n]=cost[m][n];
        if(t[m][n] !=-1)
            return t[m][n];

        if(m==0 && n != 0)
            return t[m][n] =solve1V1(cost,m,n-1)+cost[m][n];
        if(m!=0 && n==0)
            return t[m][n] =solve1V1(cost,m-1,n)+cost[m][n];

        return t[m][n]= Math.min(solve1V1(cost,m-1,n),solve1V1(cost,m,n-1))+cost[m][n];
    }
    //adding tabulation
    public static int solve1V2(int[][] cost,int m,int n){
        int[][] t = new int[m+1][n+1];
        t[0][0] = cost[0][0];
        for (int i = 1; i <m+1 ; i++) {
            t[i][0] = t[i-1][0]+cost[i][0];
        }
        for (int i = 1; i <n+1 ; i++) {
            t[0][i] = t[0][i-1]+cost[0][i];
        }

        for (int i = 1; i <m+1 ; i++) {
            for (int j = 1; j <n+1 ; j++) {
                t[i][j] = Math.min(t[i-1][j],t[i][j-1])+cost[i][j];
            }
        }
        return t[m][n];
    }

    //square of zeros
    public static MatrixInfo[][] precomputedNumberOfZeros(int[][] matrix){
        int n = matrix.length;
        int lastIndex = n-1;
        MatrixInfo[][] matrixInfos = new MatrixInfo[n][n];
        for (int row=lastIndex;row>=0;row--){
            for (int col=lastIndex;col>=0;col--){
                if(matrix[row][col] == 1){
                    matrixInfos[row][col] = new MatrixInfo();
                }else{
                    int numZerosBelow = row == lastIndex?0:matrixInfos[row+1][col].numZerosBelow;
                    int numZerosRight = col == lastIndex?0:matrixInfos[row][col+1].numZerosRight;
                    matrixInfos[row][col] = new MatrixInfo(1+numZerosBelow,1+numZerosRight);
                }
            }
        }
        return matrixInfos;
    }

    //iterative solution

    public static boolean squareOfZeros(int[][] matrix){
        int n = matrix.length;
        MatrixInfo[][] matrixInfos = precomputedNumberOfZeros(matrix);
        for (int topRow=0;topRow<n;topRow++){
            for (int leftCol=0;leftCol<n;leftCol++){
                int squareLength=2;
                while (squareLength<=n-topRow && squareLength<=n-leftCol){
                    int bottomRow = topRow+squareLength-1;
                    int rightCol = leftCol+squareLength-1;
                    if(isSquareOfZeros(matrixInfos,topRow,leftCol,bottomRow,rightCol))
                        return true;
                    squareLength++;
                }
            }
        }
        return false;
    }

    public static boolean isSquareOfZeros(MatrixInfo[][] matrixInfo,int r1,int c1,int r2,int c2){
        int squareLength = c2-c1+1;

        boolean hasTopBorder = matrixInfo[r1][c1].numZerosRight>=squareLength;
        boolean hasLeftBorder = matrixInfo[r1][c1].numZerosBelow>=squareLength;
        boolean hasBottomBorder = matrixInfo[r2][c1].numZerosRight>=squareLength;
        boolean hasRightBorder = matrixInfo[r1][c2].numZerosBelow>=squareLength;
        return hasTopBorder&&hasBottomBorder&&hasLeftBorder&&hasRightBorder;

    }

    public static class MatrixInfo{
        int numZerosBelow;
        int numZerosRight;

        public MatrixInfo() {
        }

        public MatrixInfo(int numZerosBelow, int numZerosRight) {
            this.numZerosBelow = numZerosBelow;
            this.numZerosRight = numZerosRight;
        }
    }
}
