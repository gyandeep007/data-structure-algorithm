package com.neetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class DiskStacking {

    public static List<int[]> solve(int[][] disks){
        Arrays.sort(disks, Comparator.comparingInt(a->a[2]));
        int[] heights = new int[disks.length];
        int[] parent = new int[disks.length];
        for (int i=0;i<heights.length;i++){
            heights[i]=disks[i][2];
            parent[i]=i;
        }

        for (int i=1;i<disks.length;i++){
            for (int j=0;j<i;j++){
                if(isSmaller(disks[j],disks[i])){
                  //  heights[i]=Math.max(heights[i],disks[i][2]+heights[j]);
                    if(disks[i][2]+heights[j]>heights[i]){
                        heights[i]=disks[i][2]+heights[j];
                        parent[i]=j;
                    }
                }
            }
        }
       return buildSequence(heights,parent,disks);
    }

    private static boolean isSmaller(int[] prev, int[] current) {
        return prev[0]<current[0] && prev[1]<current[1];
    }

    public static List<int[]> buildSequence(int[] heights,int[] parent,int[][] disks){
        int maxIndex = 0;
        for (int i=1;i<heights.length;i++){
            if(heights[i]>heights[maxIndex]){
                maxIndex=i;
            }
        }

        List<int[]> output = new ArrayList<>();
        output.add(disks[maxIndex]);
        while (maxIndex != parent[maxIndex]){
            maxIndex = parent[maxIndex];
            output.add(disks[maxIndex]);
        }
        return output;
    }
}
