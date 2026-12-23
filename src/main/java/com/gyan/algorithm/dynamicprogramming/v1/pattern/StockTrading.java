package com.gyan.algorithm.dynamicprogramming.v1.pattern;

public class StockTrading {

    //1. Single Transaction
    public static int solve1V1(int[] price){
        int maxProfit = 0;
        int buy_price = Integer.MAX_VALUE;
        for (int p : price) {
            buy_price = Math.min(buy_price,p);
            maxProfit = Math.max(maxProfit,p-buy_price);
        }
        return maxProfit;
    }
    public static int solve1V11(int[] price){
        int profit=0;
        int buyPrice = price[0];

        for (int i = 1; i <price.length ; i++) {
            if(price[i]<buyPrice){
                buyPrice = price[i];
            }else {
                profit = Math.max(profit,price[i]-buyPrice);
            }
        }
        return profit;
    }
    //unlimited transaction
    public static int solve1V2(int[] price){
        if(price == null||price.length == 0)
            return 0;
        int maxProfit = 0;
        for (int i = 1; i <price.length ; i++) {
            if(price[i]>price[i-1]){
                maxProfit+=price[i]-price[i-1];
            }
        }
        return maxProfit;
    }
    //stock trading with transaction fee
    public static int solve1V3(int[] prices, int fee) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        int cash = 0;  // Maximum profit if we don't have stock
        int hold = -prices[0];  // Maximum profit if we hold a stock

        for (int i = 1; i < prices.length; i++) {
            cash = Math.max(cash, hold + prices[i] - fee);  // Sell stock today
            hold = Math.max(hold, cash - prices[i]);  // Buy stock today
        }

        return cash;
    }
}
