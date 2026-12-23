package com.gyan.algorithm.divideandconquer;

public class Problems {
    //fibonacci
    public static int solve1(int n){
        if(n<1)
            return -1;
        if(n==1 || n==2)
            return n-1;

       return solve1(n-1)+solve1(n-2);
    }
    //number factor
    //given N, count the number of ways to express N as a sum of 1,3,4

    public static int solve2(int n){
        if(n>=0 && n <=2)
            return 1;
        if(n == 3)
            return 2;
        return solve2(n-1)+solve2(n-3)+solve2(n-4);
    }

    //house thief
    //there are n houses which contains some values
    //a thief is going to maximum value of these houses
    // but he can's steal fro two adjacent houses
    // what is the maximum stolen values
    //input : {6,7,1,30,6,2,4}
    // output: 41
    //thief will steal : 7,30,4

    public static int solve3(int[] arr,int n){
        if(n<1)
            return 0;
//        if(n==1)
//            return arr[n-1];
        return Math.max(arr[n-1]+solve3(arr,n-2),solve3(arr,n-1));
    }

    //Convert one string to another
    // we are given string s1 and s2
    //we need to convert s2 into s1 by deleting, inserting or replacing characters
    //write a function to calculate the count of the minimum number of edit operations
    //input s1:table, s2: tbres
    //output: 3
    //we need to insert a at 2nd position. Replace r with 'l'. delete 's'
    public static int solve4(String s1,int i,String s2,int j){
        if(j>=s2.length()){
            return s1.length()-i; //needs to insert remaining character
        }
        if(i>=s1.length())
            return s2.length()-j;//needs to delete remaining character
        if(s1.charAt(i) == s2.charAt(j))
            return solve4(s1,i+1,s2,j+1);
        return Math.min(1+solve4(s1,i+1,s2,j),
                Math.min( 1+solve4(s1,i+1,s2,j+1), 1+solve4(s1,i,s2,j+1)));
    }

    //minimum cost to reach end of array
    public static int solve5(int[][] arr,int i,int j){
        if(i==0 && j==0)
            return arr[i][j];
        if(i == -1 || j == -1)
            return Integer.MAX_VALUE;

        return arr[i][j] +Math.min(solve5(arr,i-1,j),solve5(arr,i,j-1));
    }

    //num of paths to last cell with given cost
    public static int solve6(int[][] arr,int row,int col,int cost){
        if(cost <0)
            return 0;
        if(row == 0 && col ==0)
            return cost-arr[row][col]==0?1:0;

        if(row == 0)
            return solve6(arr,row,col-1,cost-arr[row][col]);
        if(col == 0)
            return solve6(arr,row-1,col,cost-arr[row][col]);

        return solve6(arr,row-1,col,cost-arr[row][col])
        + solve6(arr,row,col-1,cost-arr[row][col]);
    }
}
