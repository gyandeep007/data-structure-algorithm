package com.grokking.topk;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;

public class Problem {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Replace this placeholder return statement with your code
        if(nums1.length>nums2.length){
            return  findMedianSortedArrays(nums2,nums1);
        }
        int n=nums1.length+nums2.length;
        int left = (n+1)/2;
        int low=0;
        int high=nums1.length;
        while(low<=high){
            int mid1 = (low+high)/2;
            int mid2 = left-mid1;
            int l1 = mid1>0?nums1[mid1-1]:Integer.MIN_VALUE;
            int r1 = mid1< nums1.length?nums1[mid1]:Integer.MAX_VALUE;
            int l2 = mid2>0?nums2[mid2-1]:Integer.MIN_VALUE;
            int r2 = mid2< nums2.length?nums2[mid2]:Integer.MAX_VALUE;
            if(l1<=r2 && l2<=r1){
                if(n%2==0){
                    return (Math.max(l1,l2)+Math.min(r1,r2))/2;
                }else{
                    return Math.max(l1,l2);
                }
            }
            if(l1>r2){
                high=mid1-1;
            }else{
                low=mid1+1;
            }
        }
        return 0;
    }

    public static int largestRectangle(int[] heights) {
        int n = heights.length;
        int LEFT_MAX=-1;
        int RIGHT_MAX=n;
        int maxArea = Integer.MIN_VALUE;
        Deque<int[]> stack = new ArrayDeque<>();
        for(int i=0;i<heights.length;i++){
            if(stack.isEmpty() || heights[i]>stack.peek()[0]){
                stack.push(new int[]{heights[i],i});
            }else{
                while(!stack.isEmpty() && heights[i]<stack.peek()[0]){
                    int currentRightMin = i;
                    int[] currentBuilding = stack.pop();
                    int currentLeftMin =!stack.isEmpty()? stack.peek()[1]:-1;
                    int currentArea = currentBuilding[0]*(currentRightMin-currentLeftMin-1);
                    maxArea = Math.max(maxArea,currentArea);

                }
                stack.push(new int[]{heights[i],i});
            }
        }
        while(!stack.isEmpty()){
            int[] currentBuilding = stack.pop();
            int currentLeftMin = !stack.isEmpty()?stack.peek()[1]:-1;
            int currentArea = currentBuilding[0]*(RIGHT_MAX-currentLeftMin-1);
            maxArea = Math.max(maxArea,currentArea);
        }
        // Replace this placeholder return statement with your code
        return maxArea;
    }
}
