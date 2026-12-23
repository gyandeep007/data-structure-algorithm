package com.neetcode;

public class MinHeightBST {

    public static Node solve(int[] arr,int start,int end){
        if(start>end){
            return null;
        }

        int mid = start+(end-start)/2;
        Node root = new Node(arr[mid]);
        if(start == end)
            return root;
        root.left = solve(arr,start,mid-1);
        root.right = solve(arr,mid+1,end);
        return root;
    }



    public static class Node{
        int data;
        Node left,right;

        public Node(int data){
            this.data=data;
        }
    }
}
