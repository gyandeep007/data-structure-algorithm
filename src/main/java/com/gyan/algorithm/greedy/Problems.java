package com.gyan.algorithm.greedy;

import java.util.*;

public class Problems {

    //activity selection
    public static int solve1(int[][] activities){
        List<Activity> activityList = new ArrayList<>();
        for (int i = 0; i <activities.length ; i++) {
            activityList.add(new Activity(activities[i][0],activities[i][1]));
        }
        //sort activities in increasing order of finish time
        //for natural sorting i.e increasing order we simply mention field on the basis
        // sorting needed
        //for reverse order (a1,a2)->a2.finish-a1.finish
        Collections.sort(activityList, Comparator.comparingInt(a -> a.finish));
        int count=1;
        int activitySequence = 0;
        for (int i = 1; i <activityList.size() ; i++) {
            if(activityList.get(activitySequence).finish <activityList.get(i).start){
                activitySequence=i;
                count++;
            }
        }
        return count;
    }


    //min absoulte pair difference
    public static int minAbsoluteValue(int[] arr1,int[] arr2){
        int minValue=0;
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for (int i = 0; i <arr1.length ; i++) {
            minValue+=Math.abs(arr1[i]-arr2[i]);
        }

        return minValue;
    }


    //coin change problem(indian currency)
    //minimum number of coins required to change  given sum
    public static Map<Integer,Integer> solve2(int[] coins,int sum){
        Arrays.sort(coins);
        int i = coins.length-1;
        Map<Integer,Integer> output = new HashMap<>();
        while (sum>0 && i>=0){
            if(sum >= coins[i]) {
                output.put(coins[i], sum/coins[i]);
                sum = sum%coins[i];
            }
            i--;
        }
        return output;
    }

    //chocolate cutting  problem
    public static int minCost(int[] horizontalCost,int[] verticalCost){
        Arrays.sort(horizontalCost);
        Arrays.sort(verticalCost);
        int h=horizontalCost.length-1, v=verticalCost.length-1, minCost=0;
        int hp=1;
        int vp=1;
        while (h>=0 && v>=0){
            if(horizontalCost[h] >= verticalCost[v]){//applying horizontal cut
                minCost+=vp*horizontalCost[h];
                h--;
                hp++;//applying horizontal cut will increase hp
            }else {//applying vertical cut
                minCost+=hp*verticalCost[v];
                vp++;
                v--;
            }

        }
        while (h>=0 ){
            minCost+=vp*horizontalCost[h];
            h--;
            hp++;
        }
        while (v>=0 ){
            minCost+=hp*verticalCost[v];
            v--;
            vp++;
        }
        return minCost;
    }




    static class Activity{
        int start;
        int finish;
        public Activity(int start,int end){
            this.start = start;
            this.finish =end;
        }
    }
   //fractional knapsack
    public static int solve3(int[] weight,int[] value,int capacity){
        double[][] valuePerWeight = new double[weight.length][2];

        for (int i = 0; i <weight.length ; i++) {
            valuePerWeight[i][0] = i;
            valuePerWeight[i][1] = value[i]/weight[i];
        }

        Arrays.sort(valuePerWeight, (o1, o2) -> (int)(o2[1]-o1[1]));

        int maxProfit = 0;
        int i = 0;
         while (capacity >0 && i<valuePerWeight.length ){

         int temp = capacity>weight[(int)valuePerWeight[i][0]]?weight[(int)valuePerWeight[i][0]]:capacity;
           maxProfit +=temp*valuePerWeight[i][1];
           capacity = capacity-temp;
           i++;
        }
        return maxProfit;
    }
    public static int solve3(int[][] arr,int capacity){
        Arrays.sort(arr,(arr1,arr2)->arr2[1]/arr2[0]-arr1[1]/arr1[0]);

        int maxProfit = 0;
        for (int i = 0; i <arr.length ; i++) {
            int selectedWeight = capacity>arr[i][0]?arr[i][0]:capacity;
            maxProfit += selectedWeight* arr[i][1]/arr[i][0];
            capacity = capacity-selectedWeight;
            if(capacity == 0)
                break;
        }
        return maxProfit;
    }

    //merge interval
    public static int[][] solve4(int[][] intervals){
        //sort intervals by start time
        Arrays.sort(intervals,Comparator.comparingInt(interval->interval[0]));
        //copy first interval to output
       int[][] output = new int[intervals.length][2];
        output[0] = intervals[0];
        int index=0;
        for (int i = 1; i < intervals.length ; i++) {
            //if start time of current interval is less than or equal to end  time of previous output then merge
            if(intervals[i][0]<= output[index][1]){
                output[index][1] = Math.max(output[index][1],intervals[i][1]);
            }else {
                // else add to output
                output[++index] = intervals[i];
            }
        }
        return output;
    }

    //minimum platform needed
    public static int findPlatform(int arr[], int dep[])
    {
        int n = arr.length;
        // plat_needed indicates number of platforms
        // needed at a time
        int plat_needed = 1, result = 1;

        // run a nested  loop to find overlap
        for (int i = 0; i < n; i++) {
            // minimum platform
            plat_needed = 1;

            for (int j = 0; j < n; j++) {
                if (i != j)
                    // check for overlap
                    if (arr[i] >= arr[j]
                            && dep[j] >= arr[i])
                        plat_needed++;
            }

            // update result
            result = Math.max(result, plat_needed);
        }

        return result;
    }
    static int findPlatformV(int arr[], int dep[]) {
        int maxPlatform = 1;
        int current = 1;
        int n = arr.length;
        for(int i=0;i<n;i++){
            current = 1;
            for(int j=i+1;j<n;j++){
                if(i!=j){
                    if(Math.max(arr[i],arr[j])<=Math.min(dep[i],dep[j])){
                        current++;

                    }

                }
                maxPlatform = Math.max(maxPlatform,current);

            }


        }
        return maxPlatform;
    }

//    static int findPlatformV2(int arr[], int dep[]){
//        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(interval->interval[1]));
//        int n = arr.length;
//        int minPlatform = 1;
//        queue.add(new int[]{arr[0],dep[0]});
//        for (int i = 1; i <n ; i++) {
//            if(queue.peek()[1]<arr[i]){
//
//            }
//        }
//
//    }

    static int findPlatformV3(int arr[], int dep[]) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int i=0;
        int j=0;
        int platform = 0;
        int ans=0;
        while(i<arr.length && j<dep.length){
            if(arr[i]<=dep[j]){
                platform++;
                i++;
            }else{
                platform--;
                j++;
            }
            ans = Math.max(ans,platform);
        }
        return ans;
    }

    public static boolean isOverlap(int[] interval1,int[] interval2){
        return Math.max(interval1[0],interval2[0])<Math.min(interval1[1],interval2[1]);
    }
    //task assignment
    public static List<List<Integer>> solve6(int[] arr,int k){
        List<List<Integer>> list = new ArrayList<>();
        int[][] sortedTask = new int[arr.length][2];
        for (int i = 0; i <arr.length ; i++) {
            sortedTask[i][0] = arr[i];
            sortedTask[i][1] = i;
        }

        Arrays.sort(sortedTask,Comparator.comparingInt(i->i[0]));
        int i=0;
        int j=sortedTask.length-1;
        while (i<j){
            list.add(Arrays.asList(sortedTask[i][1],sortedTask[j][1]));
            i++;
            j--;
        }
        return list;
    }
}
