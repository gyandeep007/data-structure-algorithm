package com.gyan.problemsolving.array;

import com.gyan.util.ArrayUtil;
import org.apache.commons.lang3.tuple.Pair;

import java.text.CollationElementIterator;
import java.util.*;

public class ArrayProblem {
    //wap to reverse an array
    public static void reverse(int[] arr){
        int i=0,j=arr.length-1;

        while (i<j){
          swap(arr,i,j);
          i++;j--;
        }
    }

    //wap to find second maximum
    public static int secondmax(int[] arr){
        int max=Integer.MIN_VALUE;
        int second_max = Integer.MIN_VALUE;

        for (int i = 0; i <arr.length ; i++) {
            if(arr[i] > max){
                second_max = max;
                max = arr[i];
            }else if(arr[i] > second_max && arr[i] != max)
                second_max= arr[i];

        }
        return second_max;
    }
    //wap to move all 0's at the end
    public static void moveZeros(int[] arr){
        int j=0;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i] != 0 && arr[j] == 0)
                swap(arr,i,j);

            if(arr[j] != 0)
                j++;
        }
    }
    public static void moveZerosV1(int[] arr){
        int i=-1;
        for (int j = 0; j <arr.length ; j++) {
            if(arr[j]>0){
                i++;
                swap(arr,i,j);
            }

        }
    }
    //swap array element
    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }






    //wap to rotate array
    public static void solve2V1(int[] arr,int d){
        for (int i=0;i<d;i++){
            int temp =arr[0];
            for (int j=0;j<arr.length-1;j++){
                arr[j] = arr[j+1];
            }
            arr[arr.length-1] = temp;
        }
    }

    //wap to find leader in an array
    // leader element will be the element if it is greater than all elements of its right

    public static void solve3V1(int[] arr,int n){
        for(int i=0;i<n;i++){
            boolean flag = false;
            for (int j = i+1; j <n ; j++) {
                if(arr[i] <= arr[j]){
                    flag=true;
                    break;
                }
            }
            if(!flag)
                System.out.println(arr[i]);
        }
    }

    //find maximum difference arr[j]-arr[i] such that j>i
    //time complexity O(n*n)
    public static int solve4V1(int[] arr){
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i=0;i<n-1;i++){
            for (int j = i+1; j <n ; j++) {
               if((arr[j]-arr[i]) > max){
                   max = arr[j]-arr[i];
               }
            }
        }
        return max;
    }
    //efficient solution
     public static int solve4V2(int[] arr,int n){
        int res = arr[1]-arr[0];
        int min = arr[0];
        for (int j=1;j<n;j++){
            res = Math.max(res,arr[j]-min);
            min = Math.min(min,arr[j]);
        }
        return res;
     }
    //wap to count frequency in sorted array
    public static void solve5V1(int[] arr,int n){
        int i=0;
        while (i<n){
            int j=i;
            int count =0;
            while (j<n-1){
                if(arr[j] == arr[i]){
                    count++;
                    j++;
                }else{
                    System.out.println(count);
                    i=j;
                    break;
                }

            }
            if(j == n-1) {
                if (arr[i] == arr[j]) {
                    System.out.println(++count);
                } else {
                    System.out.println(1);
                }

                break;
            }
        }
    }

    //wap to get number of pairs
    public static int solve6(int[] arr,int n,int sum){
        Map<Integer,Integer> map = new HashMap<>();
        int ans = 0;
        for (int i = 0; i <n ; i++) {
            if(map.containsKey(sum-arr[i]))
               ans += map.get(sum-arr[i]);
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        return ans;
    }

    //maximum consecutive 1's in binary array
    public static int solve(int[] arr,int n){
        int count=0;
        int max=0;
        for (int i = 0; i <n ; i++) {
            if(arr[i]==1)
                count++;
            else
            {
                max= Math.max(max,count);
                count=0;

            }
        }
        return max;
    }
    //print an array
    public static void print(int[] arr){

        System.out.print("[");
        for (int i = 0; i <arr.length ; i++) {
            System.out.print("\t "+arr[i]+"\t");
        }
        System.out.print("]");
        System.out.println();

    }

    //longest mountain in given array
    public static int solve7(int[] arr){
        int start=0,end,idx=0;
        int j=0;
        int n=arr.length;
        int longest=0;
        while (idx<n){
            start = idx;
            while (idx+1<n && arr[idx]<arr[idx+1])
                idx++;
            if(idx==start){
                idx++;
                continue;
            }
            end = idx;
            while (idx+1<n && arr[idx]>arr[idx+1])
                idx++;
            if(idx == end){
                idx++;
                continue;
            }
            longest=Math.max(longest,idx-start+1);
        }
        return longest;
    }
    //two number sum
    public static int[] solve8(int[] arr,int target){
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i <arr.length ; i++) {
            if(map.containsKey(target-arr[i])){
                int[] result = new int[2];
                result[0] = map.get(target-arr[i]);
                result[1] = i;
                return result;
            }
            map.put(arr[i],i);
        }
        return null;
    }

    public static int[] solve8V1(int[] arr,int target){
        Arrays.sort(arr);
        int start = 0;
        int end = arr.length-1;
        while (start<end){
            int temp = arr[start]+arr[end];
            if(temp == target){
                int[] result = new int[2];
                result[0] = arr[start];
                result[1] =arr[end];
                return result;
            }else if(temp > target) {
                end--;
            }else{
                start++;
            }
        }
        return null;
    }

    public static boolean solve9(int[] arr1,int[] arr2){
        int j=0;
        for (int i = 0; i <arr1.length ; i++) {
            if(arr1[i] == arr2[j]){
                j++;
            }

        }
        return j==arr2.length;
    }

    public static String solve10(String[][] competitions,int[] result){
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i <result.length ; i++) {
            int temp = result[i];
            int winnerIndex = temp==1?0:1;
            String winner = competitions[i][winnerIndex];
            map.put(winner, map.getOrDefault(winner,0)+1);
        }
        int max=Integer.MIN_VALUE;

        String winner = "";
        Iterator<Map.Entry<String,Integer>> itr = map.entrySet().iterator();
        while (itr.hasNext()){
            Map.Entry<String,Integer> item = itr.next();
            if(item.getValue()>max){
                winner = item.getKey();
                max = item.getValue();
            }
        }
        return winner;
    }

    //minimum number of change which can't be make given coins
    public static int solve11(int[] arr){
        Arrays.sort(arr);
        int k=0;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>k+1){
                return k+1;
            }
            k+=arr[i];
        }
        return k+1;
    }
    //minimum waiting time
    public static int solve12(int[] arr){
        Arrays.sort(arr);
        int totalElement = arr.length;
        int totalTime = 0;
        for (int i = 0; i <arr.length ; i++) {
            totalElement--;
            totalTime+=arr[i]*totalElement;
        }
        return totalTime;
    }
    //find longest peak
    public static int solve13(int[] arr){
        int maxPeakLength= Integer.MIN_VALUE;
        for (int i = 1; i < arr.length-1 ; i++) {
            if(isPeak(arr,i)){
                maxPeakLength= Math.max(maxPeakLength,peakLength(arr,i));
            }
        }
        return maxPeakLength;
    }

    private static int peakLength(int[] arr, int i) {
        int length = 3;
        int leftIndex = i-1;
        int rightIndex = i+1;
        while (leftIndex>=0 && arr[leftIndex]>arr[leftIndex-1]){
            length++;
            leftIndex--;
        }
        while (rightIndex< arr.length && arr[rightIndex]>arr[rightIndex+1]){
            length++;
            rightIndex++;
        }
        return length;
    }

    private static boolean isPeak(int[] arr, int currentIndex) {
        if((currentIndex-1>=0 && arr[currentIndex]>arr[currentIndex-1]) &&
                (currentIndex+1<arr.length && arr[currentIndex]>arr[currentIndex+1]))
            return true;
        return false;
    }


    public static boolean singleCycleCheck(int[] arr,int i,boolean[] visited,int n){
        if(n==0)
            return true;
        if(visited[i])
            return  false;
        visited[i] = true;

        return singleCycleCheck(arr,(i+arr[i]+ arr.length)%arr.length,visited,n-1);
    }

    //four sum
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> output = new ArrayList<>();
        Set<List<Integer>> temp = new HashSet<>();
        Map<Long,Set<List<Integer>>> map = new HashMap<>();
        for(int i=1;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                Long sum =Long.valueOf( target-nums[i]-nums[j]);
                if(map.containsKey(sum)){

                    for(List<Integer> list:map.get(sum)){
                        List<Integer> quad = new ArrayList<>();
                        quad.addAll(list);
                        quad.add(nums[i]);
                        quad.add(nums[j]);
                        //  Collections.sort(quad);
                        temp.add(quad);
                    }
                }
            }
            int k=0;
            while(k<i){
                Long sum = Long.valueOf(nums[i]+nums[k]);
                if(!map.containsKey(sum)){
                    Set<List<Integer>> temp1 = new HashSet<>();
                    temp1.add(Arrays.asList(nums[k],nums[i]));
                    map.put(sum,temp1);
                }else{
                    map.get(sum).add(Arrays.asList(nums[k],nums[i]));
                }
                k++;
            }
        }
        output.addAll(temp);
        return output;
    }

    //longest range
    public static int longestRange(int[] arr){
        Set<Integer> set = new HashSet<>();
       for(int i:arr)
           set.add(i);
       int i=0;
       int longestRange=Integer.MIN_VALUE;
       while (true){
           if(!set.contains(i))
               break;
           longestRange=i;
           i++;
       }
       return longestRange;
    }

    //min number of jump
    public static int solve14(int[] arr,int start,int end){
        if(start >= end)
            return 0;

        int minJumps = Integer.MAX_VALUE;
        for (int i=1;i<=arr[start];i++){
            int subJumps = solve14(arr,start+i,end);
            minJumps = Math.min(minJumps,subJumps);

        }
        return minJumps!=Integer.MAX_VALUE?minJumps+1:minJumps;
    }

    public static int solve14V1(int[] nums){
        if(nums.length==1){
            return 0;
        }
        if(nums[0]>=nums.length-1){
            return 1;
        }
        if(nums[0]==0){
            return -1;
        }

        int maxReach = nums[0];
        int steps = nums[0];
        int jumps = 1;
        int end = nums.length-1;
        for(int i=1;i<nums.length;i++){
            if(i == end){
                return jumps;
            }

            if(nums[i]>=end-i){
                return jumps+1;
            }
            maxReach = Math.min(maxReach,i+nums[i]);
            steps--;
            if(steps==0){
                jumps++;
                if(i>=maxReach){
                    return -1;
                }

                steps = maxReach-i;
            }
        }
        return -1;
    }
    public static int solve15V1(int[][] cuboids){
        Arrays.sort(cuboids,Comparator.comparingInt(i->i[2]));
        int[] heights = new int[cuboids.length];
        for (int i = 0; i < cuboids.length ; i++) {
            heights[i] = cuboids[i][2];
        }
        int maxHeight=Integer.MIN_VALUE;
        for (int i = 1; i < cuboids.length ; i++) {
            for (int j = 0; j <i ; j++) {
                if(isValidDimension(cuboids,i,j)){
                    heights[i] = Math.max(heights[i],cuboids[i][2]+cuboids[j][2]);

                }
                maxHeight = Math.max(maxHeight,heights[i]);
            }
        }
        return maxHeight;

    }
    public static boolean isValidDimension(int[][] cuboids,int current,int prev){
        return cuboids[prev][0]<=cuboids[current][0]
                && cuboids[prev][1]<=cuboids[current][1];
    }

    public static int loopTest(int n){
        int sum =0;
        for (int i=1;i<=n;i++){
            sum+=2;
        }
        return sum;
    }

    //maximum product of 3 numbers
    public static int solve16(int[] arr){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(3,Comparator.reverseOrder());
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(2);

        for (int num:arr){
            maxHeap.add(num);
            minHeap.add(num);
            if(maxHeap.size()>2){
                maxHeap.remove();
            }
            if(minHeap.size()>3){
                minHeap.remove();
            }
        }
        int firstProduct=1;
        int secondProduct=1;
        while (!maxHeap.isEmpty()){
            firstProduct=firstProduct*maxHeap.poll();
        }

        while (!minHeap.isEmpty()){
            int index = minHeap.poll();
            secondProduct=secondProduct* index;
            if(minHeap.size()==0)
                firstProduct*=index;

        }
        return Math.max(firstProduct,secondProduct);
    }
}
