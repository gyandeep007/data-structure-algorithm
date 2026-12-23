package com.gyan.problemsolving;

import com.gyan.util.Utility;

public class StockBuySell {

    //stock buy sell
    public static int solve(int[] arr,int n){
        int profit=0;
        for (int i = 1; i <n ; i++) {
            if(arr[i]>arr[i-1])
                profit += arr[i]-arr[i-1];
        }
        return profit;
    }

    //maximum profit with K transaction
    public static int solve1(int[] arr,int k){
        int[][] profit = new int[k+1][arr.length+1];
          //i for transaction
        for (int i = 1; i <k+1 ; i++) {
            int maxThusFar = Integer.MIN_VALUE;
            //j for price
            for (int j = 1; j <arr.length+1 ; j++) {
                maxThusFar = Math.max(maxThusFar,profit[i-1][j-1]-arr[j-1]);
                profit[i][j] = Math.max(profit[i][j-1],maxThusFar+arr[j-1]);
            }
        }
        Utility.print2DArray(profit,"","");
        return profit[k][arr.length];
    }

    public static int solve1V1(int[] price,int k){
        int n = price.length;
        int[] previousProfit = new int[n+1];
        int[] currentProfit = new int[n+1];

        for (int tran = 1; tran <k+1 ; tran++) {
            int maxProfitSoFar = Integer.MIN_VALUE;
            for (int day=1;day<n+1;day++){
                maxProfitSoFar = Math.max(maxProfitSoFar,previousProfit[day-1]-price[day-1]);
                currentProfit[day] = Math.max(currentProfit[day-1],maxProfitSoFar+price[day-1]);
                previousProfit=currentProfit;
            }
        }


        Utility.printArray(currentProfit);
        return currentProfit[n];
    }
}
