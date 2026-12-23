package com.gyan.algorithm.searching.v1;

import com.gyan.algorithm.searching.v1.Node;

public class BinarySearch {

    //implement binary search recursively
    public static boolean solve1(Node root, int key){
        if(root == null)
            return false;
        if(root.data == key)
            return true;
        else if(root.data < key)
            return solve1(root.right,key);
        else
            return solve1(root.left,key);
    }

    //implement binary search iterative
    public static boolean solve2(Node root,int key){
       Node current = root;
        while (current != null){
            if(current.data == key)
                return true;
            else if(current.data < key){
                current = current.right;
            }else{
                current = current.left;
            }
        }
        return false;
    }

    //implement binary search recursively
    public static boolean solve3(int[] arr,int start,int end,int key){
       if(start>end)
           return false;

       int mid = start + (end-start)/2;
       if(arr[mid] == key)
           return true;
       else if(arr[mid] < key){
           return solve3(arr,mid+1,end,key);
       }else{
           return solve3(arr,start,mid-1,key);
       }
    }

    public static boolean solve4(int[] arr,int start,int end,int key){
        while (start <= end){
            int mid = start + (end-start)/2;
            if(arr[mid] == key)
                return true;
            else if(arr[mid] < key){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return false;
    }
}
