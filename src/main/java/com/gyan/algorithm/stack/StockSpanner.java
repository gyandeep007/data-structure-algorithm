package com.gyan.algorithm.stack;

class StockSpanner {
    int span;
    int prevPrice;
    public StockSpanner() {
        prevPrice = -1;
        span=1;
    }

    public int next(int price) {
        if(prevPrice == -1 || price<prevPrice){
            prevPrice = price;
            return 1;
        }
        if(price>prevPrice){
            span++;
        }
        prevPrice = price;
        return span;
    }
}
