package com.gyan.datastructure.tree.v2.bst;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Problem {
    public static int count=0;
    private static int ans;

    //create binary search tree using sorted array
    public static Node makeBST(int[] arr,int start,int end){
        if(start>end)
            return null;

        int mid = (start+end)/2;
        Node root = new Node(arr[mid]);
        root.left = makeBST(arr,start,mid-1);
        root.right = makeBST(arr,mid+1,end);
        return root;
    }

    public static void solve1(Node root, List<Integer> elements){
        if(root == null)
            return;
        solve1(root.left,elements);
        elements.add(root.data);
        solve1(root.right,elements);
    }
    public static int kthSmallest(Node root,int k){
        List<Integer> elements = new ArrayList<>();
                solve1(root,elements);
                return elements.get(k-1);
    }


    public static int kthSmallestV2(Node root, int k) {
        if(root == null){
            return -1;
        }
        int temp = kthSmallestV2(root.left,k);
        if(temp != -1)
            return temp;

        k--;
        if(k == 0)
            return root.data;
        return  kthSmallestV2(root.right,k);
    }

    //find kth largest element in bst
    public static int solve3(Node root,int k,int[] count){
        if(root == null)
            return -1;
       int ans =  solve3(root.right,k,count);
       if(ans != -1){
           return ans;
       }
        count[0]++;
        if(count[0] == k)
            return root.data;
       return solve3(root.left,k,count);

    }


    //find closet value in bst
    public static Node solve2(Node root,int key){
        if(root == null )
            return null;
        Node leftChild = null;
        Node rightChild = null;
        if(root.data == key)
            return root;
        if(root.data< key){
            rightChild = solve2(root.right,key);
        }else {
            leftChild = solve2(root.left,key);
        }
        Node child=null;
        if(leftChild != null && rightChild != null) {
            child = Math.abs(rightChild.data - key) < Math.abs(leftChild.data - key) ? root.right : root.left;
        }
        if(leftChild != null){
            child = leftChild;
        }else if(rightChild != null)
            child = rightChild;

         if(child == null)
             return root;
        return Math.abs(root.data-key)<Math.abs(child.data-key)?root:child;

    }

    public static int[] solve2V1(Node root,int key,int[] closetValue){
        if(root == null)
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE};
        if(root.data == key) {
             closetValue[0] = 0;
             closetValue[1] = root.data;
        }

        if(Math.abs(root.data-key)<closetValue[0]){
            closetValue[0]= Math.abs(root.data-key);
            closetValue[1]= root.data;
        }
        if(root.data<key){
             solve2V1(root.right,key,closetValue);
        }else
             solve2V1(root.left,key,closetValue);
        return closetValue;
    }

    public static int solve2V2(Node root,int key,int closetValue){
        if(root == null)
            return closetValue;

        if(Math.abs(key-closetValue)>Math.abs(key- root.data)){
            closetValue = root.data;
        }

        if(root.data<key){
          return   solve2V2(root.right,key,closetValue);
        }else {
            return  solve2V2(root.left,key,closetValue);

        }

    }

    public  static boolean sameBst(int[] root1,int[] root2){
        if(root1.length != root2.length)
            return false;
        if(root1.length == 0 && root2.length ==0)
            return true;
        if(root1[0] == root2[0]){
            int[] root1LeftChild = getSmallerElement(root1);
            int[] root2LeftChild = getSmallerElement(root2);
            int[] root1RightChild = getBiggerElement(root1);
            int[] root2RightChild = getBiggerElement(root2);

            if(sameBst(root1LeftChild,root2LeftChild) && sameBst(root1RightChild,root2RightChild))
                return true;
        }
        return false;
    }

    private static int[] getSmallerElement(int[] root) {
    List<Integer> leftChild = new ArrayList<>();
        for (int i=1;i< root.length;i++){
            if(root[i]<root[0])
                leftChild.add(root[i]);
        }
        return leftChild.stream().mapToInt(i->i).toArray();
    }

    private static int[] getBiggerElement(int[] root) {
        List<Integer> rightChild = new ArrayList<>();
        for (int i=1;i< root.length;i++){
            if(root[i]>root[0])
                rightChild.add(root[i]);
        }
        return rightChild.stream().mapToInt(i->i).toArray();
    }
}
