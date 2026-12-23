package com.neetcode;

import com.gyan.datastructure.tree.v2.bst.Node;

public class Solution6 {
    static int closet = Integer.MAX_VALUE;
    public static void solve(Node root,int target){
        if(root == null){
            return;
        }

        if(Math.abs(root.data-target)<Math.abs(closet-target)){
            closet=root.data;
        }

        if(target> root.data)
            solve(root.right,target);
        solve(root.left,target);
    }

    //iterative way
    public static int solve1(Node root,int target){
        Node current = root;
        int closet = Integer.MAX_VALUE;
        while (current != null){
            if(Math.abs(current.data-target)<Math.abs(closet-target)){
                closet = current.data;
            }
            if(target>current.data){
                current = current.right;
            }else {
                current = current.left;
            }
        }
        return closet;
    }
}
