package com.gyan.problemsolving.miscelleneous;

import java.util.Arrays;
import java.util.Map;

public class ApartmentHunting {
   //time complexity O(b^2r)
    public static int solve1(Map<String,Boolean>[] blocks,String[] reqs){
        int[] maxDistanceAtBlock = new int[blocks.length];
        Arrays.fill(maxDistanceAtBlock,Integer.MIN_VALUE);
        for (int i = 0; i <blocks.length ; i++) {
            for (int j = 0; j <reqs.length ; j++) {
                int closestDistance = Integer.MAX_VALUE;
                for (int k = 0; k <blocks.length ; k++) {

                    if(blocks[k].get(reqs[j])){
                        closestDistance = Math.min(closestDistance,Math.abs(i-k));
                    }
                }
                maxDistanceAtBlock[i] = Math.max(maxDistanceAtBlock[i],closestDistance);
            }
        }
        return minIndex(maxDistanceAtBlock);
    }

    public static int minIndex(int[] arr){
        int index = -1;
        int minValue = Integer.MAX_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]<minValue){
                minValue = arr[i];
                index = i;
            }
        }
        return index;
    }

    //efficient solution
    public static int[][] solve2(Map<String,Boolean>[] blocks,String[] reqs){
        int[][] temp = new int[blocks.length][reqs.length];

        for (int i = 0; i < reqs.length ; i++) {

            for (int j = 0; j <blocks.length ; j++) {

            }
        }
        return null;
    }

    public static int[]  fillDistance(Map<String,Boolean>[] blocks,String reqs){
        int[] ans = new int[blocks.length];
        int leftIndex = -1;
        for (int i = 0; i <blocks.length ; i++) {
           if(blocks[i].get(reqs)){
               ans[i] = 0;
               leftIndex=0;
           }else{
               ans[i] = leftIndex==-1?-1:++leftIndex;


           }
        }
        return ans;

    }
}
