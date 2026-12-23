package com.gyan.problemsolving.miscelleneous;

import java.util.Arrays;

public class WaterfallStreaming {

    public static int[] solve(int[][] arr,int source){
        int[] rowAbove = arr[0];
        rowAbove[source] = -1;

        for (int row = 1; row <arr.length ; row++) {
            int[] currentRow = arr[row];

            for (int idx = 0; idx <rowAbove.length ; idx++) {
                int valueAbove = rowAbove[idx];

                boolean hasWaterAbove = valueAbove<0;
                boolean hasBlock = currentRow[idx] ==1;

                if(!hasWaterAbove)
                    continue;
                if(!hasBlock) {
                    currentRow[idx] += valueAbove;
                    continue;
                }

                int splitWater = valueAbove/2;
                int rightIndex = idx;
                while (rightIndex+1<rowAbove.length){
                    rightIndex+=1;
                    if(rowAbove[rightIndex]==1)
                        break;
                    if(currentRow[rightIndex] != 1){
                        currentRow[rightIndex]+=splitWater;
                        break;
                    }
                }

                int leftIndex = idx;
                while (leftIndex-1>=0){
                    leftIndex-=1;
                    if(rowAbove[leftIndex]==1)
                        break;
                    if(currentRow[leftIndex] != 1){
                        currentRow[leftIndex]+=splitWater;
                        break;
                    }

                }

            }
            rowAbove = currentRow;
        }
        return rowAbove;
    }
}
