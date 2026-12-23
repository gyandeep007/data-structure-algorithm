package com.gyan.algorithm.searching.v1;

public class Problem {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] nums = merge(nums1, nums2);
        int n = nums.length;
        int index = n - 1;
//            if( n%2!=0) {
//              double ans =  nums[index / 2];
//                System.out.println(ans);
//                return ans;
//            } else {
//               double first = nums[index / 2] ;
//               double second = nums[(index / 2) + 1];
//               double ans = (first+second)/2;
//                System.out.println(ans);
//                return ans;
//            }

        return n % 2 != 0 ? (nums[index / 2]) : ((double) (nums[index / 2]) + nums[(index / 2) + 1]) / 2;
    }

    public static int[] merge(int[] nums1, int[] nums2) {
        int nums = nums1.length + nums2.length;
        int[] result = new int[nums];
        int i = 0;
        int j = 0;
        int index = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] <= nums2[j]) {
                result[index++] = nums1[i++];
            } else {
                result[index++] = nums2[j++];
            }
        }
        while (i < nums1.length) {
            result[index++] = nums1[i++];
        }
        while (j < nums2.length) {
            result[index++] = nums2[j++];
        }
        return result;
    }

    //find peak element in array
    public static int solve3(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        if (nums.length == 1) {
            return 0;
        }
        if (nums.length == 2) {
            return nums[0] > nums[1] ? 0 : 1;
        }
        while (start < end) {
            int mid = (start + end) / 2;
            if (mid > 0 && mid < nums.length - 1 && nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (mid == 0 && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (mid == nums.length - 1 && nums[mid] > nums[mid - 1]) {
                return mid;
            } else if (mid > 0 && mid < nums.length - 1 && nums[mid] > nums[mid - 1]) {
                start = mid + 1;
            } else {
                //if(mid>0 && mid < nums.length-1 && nums[mid]> nums[mid+1] ){
                end = mid;

            }
        }
        return -1;
    }

    public static int solve3V1(int[] nums, int start, int end) {
        if (start == end) {
            return start;
        } else if (start + 1 == end) {
            return nums[start] > nums[end] ? start : end;
        } else {
            int mid = start + (end - start) / 2;
            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (nums[mid] < nums[mid - 1]) {
                return solve3V1(nums, start, mid - 1);
            } else {
                return solve3V1(nums, mid + 1, end);
            }
        }
    }

    public static int solve(int[] arr){
        return solve(arr,0, arr.length-1);
    }

    public static int solve(int[] arr,int start,int end){
        if(start == end){
            return arr[start];
        }

        int mid  = start +(end-start)/2;
        if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]){
            return arr[mid];
        }
        if(end-start+1 == 3){
            if(arr[mid] == arr[mid+1]){
                return arr[mid-1];
            }else {
                return arr[mid+1];
            }
        }
        if(arr[mid] == arr[mid+1]){
            int left = mid-start;

            if(left %2 != 0){
                return solve(arr,start,mid-1);
            }else {
                return solve(arr,mid+2,end);
            }
        }else {
            int left = mid-start-1;

            if(left %2 != 0){
                return solve(arr,start,mid-2);
            }else {
                return solve(arr,mid+1,end);
            }
        }


    }
}
