package com.gyan.datastructure.array.v1;

import java.util.*;

public class Problem {



    //peak element an element which is not smaller than its neighbour
    public static int solve12(int[] arr,int start,int end){
        for (int i = start; i <=end ; i++) {
            if(i==0 && arr[i] > arr[i+1])
                return arr[i];
            if(i == end && arr[i]>arr[i-1])
                return arr[i];
            if(arr[i]> arr[i-1] && arr[i]>arr[i+1])
                return arr[i];
        }
        return -1;
    }


    public static List<Integer> mergeSortedArray(int[][] arr,int k){

        Comparator<Node> comparator = Comparator.comparingInt(node -> node.val);
        PriorityQueue<Node> queue = new PriorityQueue<>(comparator);

        for (int i=0;i<k;i++){
            queue.add(new Node(i,0,arr[i][0]));
        }
        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()){
            Node node = queue.poll();
            result.add(node.val);
            if(node.col+1<arr[node.row].length){
                queue.add(new Node(node.row, node.col+1,arr[node.row][node.col+1] ));
            }
        }
        return  result;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    static class Node{
        int row;
        int col;
        int val;

        public Node(int row, int col, int val) {
            this.row = row;
            this.col = col;
            this.val = val;
        }
    }
    public static int[] removeEven(int[] arr) {

        List<Integer> result = new ArrayList<>();
        for(int num:arr){
            if((num&1) != 0){
                result.add(num);
            }
        }
        int[] resultArray = new int[result.size()];
       for(int i=0;i<resultArray.length;i++){
           resultArray[i] = result.get(i);
       }
           return  resultArray;


    }

   // Product of Array Except Self
   public static int[] findProduct(int arr[]) {

       int n = arr.length;
       int[] result =  new int[n];
       Arrays.fill(result,1);
       int temp = arr[0];
       for(int i=1;i<n;i++){
           result[i] = temp*result[i];
           temp = temp*arr[i];
       }
       temp = arr[n-1];
       for(int i=n-2;i>0;i--){
           result[i] = temp*result[i];
           temp = temp*arr[i];
       }
       return result;
   }

    public static int findFirstUnique(int[] nums) {

        Map<Integer,Integer> countMap = new HashMap<>();

        for(int num:nums){
            countMap.put(num,countMap.getOrDefault(num,0)+1);
        }
        for(int num:nums){
           if(countMap.get(num)==1){
               return countMap.get(num);
           }
        }

        // Replace this placeholder return statement with your code
        return 0;
    }
    //Rearrange Sorted Array in Max/Min Form
    public static int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int minIndex = 0;
        int maxIndex = n-1;
        int maxElement = nums[n-1]+1;
        for(int i=0;i<n;i++){
            if(i%2==0){
                nums[i] = nums[i] + (nums[maxIndex]%maxElement)*maxElement;
                maxIndex--;
            }else {
                nums[i] = nums[i] + (nums[minIndex]%maxElement)*maxElement;
                minIndex++;
            }
        }
        for (int i=0;i<n;i++){
            nums[i]=nums[i]/maxElement;
        }
        return nums;
    }

    //wap to remove duplicates from a sorted array
    //time complexity O(n)
    //space complexity O(n)
    public static int solve1V1(int[] arr,int n){
        int[] temp = new int[n];
        temp[0] = arr[0];
        int res =1;
        for (int i = 1; i <n ; i++) {
            if(temp[res-1] != arr[i]){
                temp[res] = arr[i];
                res++;
            }
        }

        for (int i = 0; i <res ; i++) {
            arr[i] = temp[i];
        }
        return res;
    }




    public static int solve1V2(int[] nums) {
        int i=0;
        int j=1;
        while(j<nums.length){
            if(nums[i] != nums[j]){
                nums[++i]=nums[j];
            }
            j++;
        }
        return i;
    }

    //maximum difference
    public static int solve10V1(int[] arr){
        int n = arr.length;
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                    ans=Math.max(ans,arr[j]-arr[i]);

            }
        }
        return ans;
    }

    public static int solve10V2(int[] arr){
        int n =arr.length;
        int ans = Integer.MIN_VALUE;
        int currMax = arr[n-1];
        for(int j=n-2;j>=0;j--){
            ans = Math.max(ans,currMax-arr[j]);
            currMax = Math.max(currMax,arr[j]);
        }
        return ans;
    }

    //frequency in sorted Array
    public static List<List<Integer>> solve11V1(int[] arr){
        List<List<Integer>> result = new ArrayList<>();
        int n =arr.length;
        int element = arr[0];
        int count = 1;
        for(int j=1;j<n;j++){
            if(element == arr[j]){
                count++;
            }else {
                result.add(Arrays.asList(element,count));
                element = arr[j];
                count=1;
            }
        }
        result.add(Arrays.asList(element,count));
        return result;
    }

    //maximum consecutive 1's in binary array
    public static int solve12V1(int[] arr){
        int ans = 0;
        int count = 0;
        for (int a = 0; a <arr.length ; a++) {
            if(arr[a] == 1){
                count++;
                ans = Math.max(ans,count);
            }else {
                count = 0;
            }
        }
        return ans;
    }

}
